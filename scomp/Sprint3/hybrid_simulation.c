#include "hybrid_simulation.h"
#include "utils.h"
#include "reporting.h"
#include <unistd.h>
#include <sys/wait.h>
#include <signal.h>
#include <time.h>
#include <errno.h>
#include <stdlib.h>
#include <string.h>

// Signal handlers for collision management
static void hybrid_collision_handler(int sig) {
    // Handle collision signals in hybrid environment (silent)
}

void setup_hybrid_signal_handlers(void) {
    struct sigaction sa;
    sa.sa_handler = hybrid_collision_handler;
    sigemptyset(&sa.sa_mask);
    sa.sa_flags = 0;
    
    sigaction(SIGUSR1, &sa, NULL);
    signal(SIGTERM, SIG_DFL);
    signal(SIGPIPE, SIG_IGN);
}

// US361: Hybrid Simulation Environment Initialization
HybridSimulationEnv* initialize_hybrid_environment(int num_drones, int max_time) {
    HybridSimulationEnv* env = malloc(sizeof(HybridSimulationEnv));
    if (!env) {
        perror("Failed to allocate simulation environment");
        return NULL;
    }
    
    memset(env, 0, sizeof(HybridSimulationEnv));
    
    env->num_drones = num_drones;
    env->max_time = max_time;
    
    // Allocate memory for ThreadData
    env->thread_data = malloc(sizeof(ThreadData));
    if (!env->thread_data) {
        perror("Failed to allocate thread data");
        free(env);
        return NULL;
    }
    memset(env->thread_data, 0, sizeof(ThreadData));
    
    // Allocate memory for child process IDs
    env->child_pids = calloc(num_drones, sizeof(pid_t));
    if (!env->child_pids) {
        perror("Failed to allocate childs array");
        free(env->thread_data);
        free(env);
        return NULL;
    }
    
    // Create shared memory segment
    env->shared_data = create_shared_memory();
    if (!env->shared_data) {
        perror("Failed to create shared memory");
        free(env->child_pids);
        free(env->thread_data);
        free(env);
        return NULL;
    }
    
    // Get shared memory ID for cleanup
    env->shmid = get_shared_memory_id(env->shared_data);
    if (env->shmid == -1) {
        destroy_shared_memory(env->shared_data);
        free(env->child_pids);
        free(env->thread_data);
        free(env);
        return NULL;
    }
    
    // Initialize shared memory structures FIRST
    if (initialize_shared_memory(env->shared_data, max_time, num_drones) != 0) {
        destroy_shared_memory(env->shared_data);
        free(env->child_pids);
        free(env->thread_data);
        free(env);
        return NULL;
    }
    
    // Ensure simulation is active BEFORE forking
    env->shared_data->simulation_active = 1;
    env->shared_data->abort_simulation = false;
    
    printf("[PARENT] Simulation marked as active, starting child processes\n");
    
    // Fork child processes for each drone
    printf("[PARENT] Creating %d child processes...\n", num_drones);
    
    for (int i = 0; i < num_drones; i++) {
        pid_t child_pid = fork();
        if (child_pid == 0) {
            // Child process: attach to shared memory and run drone routine
            SharedSimulationData* shared_data = attach_shared_memory(env->shmid);
            if (!shared_data) {
                perror("Child failed to attach shared memory");
                exit(1);
            }
            
            // IMPORTANT: Use lockstep routine
            hybrid_child_lockstep_routine(i, shared_data);
            
            detach_shared_memory(shared_data);
            exit(0);
        } else if (child_pid > 0) {
            env->child_pids[i] = child_pid;
        } else {
            perror("Fork failed");
            cleanup_hybrid_environment(env);
            return NULL;
        }
    }
    
    printf("[PARENT] All %d child processes created and ready\n", num_drones);
    
    // Give children time to initialize and attach to shared memory
    usleep(200000); 
    
    env->simulation_running = true;
    return env;
}

// US362.2: Report Generation Thread 
void* report_generation_thread_func(void* arg) {
    ThreadData* data = (ThreadData*)arg;
    
    int last_processed_event = 0;
    
    printf("[REPORT THREAD] Starting collision event monitoring\n");
    
    while (data->env->threads_active) {
        // US363.3: Wait on condition variable for collision notifications
        pthread_mutex_lock(&data->env->shared_data->report_mutex);
        
        // Wait for collision events with timeout for periodic updates
        struct timespec timeout;
        clock_gettime(CLOCK_REALTIME, &timeout);
        timeout.tv_sec += 2; // 2 second timeout
        
        int wait_result = pthread_cond_timedwait(&data->env->shared_data->collision_event_cond, 
                                               &data->env->shared_data->report_mutex, &timeout);
        
        if (!data->env->threads_active) {
            pthread_mutex_unlock(&data->env->shared_data->report_mutex);
            break;
        }
        
        // US363.3: Process collision events when notified
        if (wait_result == 0) { // Condition was signaled
            if (*data->events_count > last_processed_event) {
                int new_events = *data->events_count - last_processed_event;
                printf("[REPORT THREAD] Processing %d new collision event(s)\n", new_events);
                last_processed_event = *data->events_count;
            }
        }
        
        pthread_mutex_unlock(&data->env->shared_data->report_mutex);
        
        // Brief sleep to prevent excessive CPU usage
        usleep(1000); 
    }
    
    printf("[REPORT THREAD] Generating final report\n");
    generate_comprehensive_report(data);
    
    return NULL;
}

// US362.3: Synchronization Thread 
void* synchronization_thread_func(void* arg) {
    ThreadData* data = (ThreadData*)arg;
    
    int last_synchronized_time = -1;
    
    printf("[SYNC THREAD] Starting synchronization\n");
    
    while (data->env->threads_active) {
        pthread_mutex_lock(&data->env->shared_data->simulation_mutex);
        
        // Wait for time step changes
        while (data->env->shared_data->current_time == last_synchronized_time && 
               data->env->threads_active) {
            pthread_cond_wait(&data->env->shared_data->time_step_cond, 
                            &data->env->shared_data->simulation_mutex);
        }
        
        if (!data->env->threads_active) {
            pthread_mutex_unlock(&data->env->shared_data->simulation_mutex);
            break;
        }
        
        int current_time = data->env->shared_data->current_time;
        pthread_mutex_unlock(&data->env->shared_data->simulation_mutex);
        
        if (current_time != last_synchronized_time) {
            // Only log every few time steps to reduce noise
            if (current_time % 5 == 0 || current_time <= 3) {
                printf("[SYNC THREAD] Coordinating time step %d\n", current_time);
            }
            
            // Coordinate with collision detection thread
            pthread_mutex_lock(&data->env->shared_data->collision_mutex);
            pthread_cond_signal(&data->env->shared_data->collision_check_done_cond);
            pthread_mutex_unlock(&data->env->shared_data->collision_mutex);
            
            // Coordinate with report generation thread
            pthread_mutex_lock(&data->env->shared_data->report_mutex);
            pthread_cond_signal(&data->env->shared_data->report_update_cond);
            pthread_mutex_unlock(&data->env->shared_data->report_mutex);
            
            last_synchronized_time = current_time;
        }
        
        // Brief sleep to prevent excessive CPU usage
        usleep(5000); 
    }
    
    printf("[SYNC THREAD] Final synchronization complete\n");
    
    // Final coordination for clean shutdown
    pthread_mutex_lock(&data->env->shared_data->collision_mutex);
    pthread_cond_broadcast(&data->env->shared_data->collision_check_done_cond);
    pthread_mutex_unlock(&data->env->shared_data->collision_mutex);
    
    pthread_mutex_lock(&data->env->shared_data->report_mutex);
    pthread_cond_signal(&data->env->shared_data->collision_event_cond);
    pthread_mutex_unlock(&data->env->shared_data->report_mutex);
    
    return NULL;
}

// US362.1:Collision Detection Thread 
void* collision_detection_thread_func(void* arg) {
    ThreadData* data = (ThreadData*)arg;
    
    printf("[COLLISION THREAD] Starting collision detection\n");
    
    while (data->env->threads_active) {
        sem_wait(&data->env->shared_data->collision_check_sem);
        
        if (!data->env->threads_active) break;
        
        int current_time = data->env->shared_data->current_time;
        
        pthread_mutex_lock(&data->env->shared_data->collision_mutex);
        
        // Track which drones collided this time step
        bool drones_to_remove[data->num_drones];
        for (int i = 0; i < data->num_drones; i++) {
            drones_to_remove[i] = false;
        }
        
        printf("[COLLISION THREAD] Scanning for collisions at time %d\n", current_time);
        
        // Check all pairs of drones for collisions and proximity warnings
        for (int i = 0; i < data->num_drones; i++) {
            for (int j = i + 1; j < data->num_drones; j++) {
                DroneData* drone1 = &data->env->shared_data->drone_positions[i];
                DroneData* drone2 = &data->env->shared_data->drone_positions[j];
                
                if (drone1->is_valid && drone2->is_valid) {
                    double distance = calculate_distance(drone1->pos, drone2->pos);
                    
                    // Check for hard collision 
                    if (distance == 0.0) {
                        printf("HARD COLLISION: Drone %d & %d at time %d!\n", i, j, current_time);
                        
                        data->hard_collision_flags[i] = true;
                        data->hard_collision_flags[j] = true;
                        drones_to_remove[i] = true;
                        drones_to_remove[j] = true;
                        
                        // Record collision event
                        record_collision_event(data, i, j, drone1, drone2, current_time, true);
                        
                        (*data->collision_count)++;
                        
                        // US363.2: Notify report thread of hard collision
                        printf("[COLLISION THREAD] Notifying report thread of hard collision\n");
                        pthread_mutex_lock(&data->env->shared_data->report_mutex);
                        pthread_cond_signal(&data->env->shared_data->collision_event_cond);
                        pthread_mutex_unlock(&data->env->shared_data->report_mutex);
                        
                        // Check for early abort after each hard collision
                        if (*data->collision_count >= MAX_COLLISIONS_BEFORE_ABORT) {
                            printf("[COLLISION THREAD] Abort threshold reached!\n");
                            data->env->shared_data->abort_simulation = true;
                            *data->abort_simulation = true;
                            *data->abort_time = current_time;
                        }
                    }
                    // Check for proximity warning 
                    else if (distance > 0.0 && distance < COLLISION_THRESHOLD) {
                        printf("COLLISION WARNING: Drone %d & %d too close (%.2f) at time %d\n", 
                               i, j, distance, current_time);
                        
                        data->warning_flags[i] = true;
                        data->warning_flags[j] = true;
                        
                        // Record proximity warning event
                        record_collision_event(data, i, j, drone1, drone2, current_time, false);
                        
                        // US363.2: Notify report thread of proximity warning
                        pthread_mutex_lock(&data->env->shared_data->report_mutex);
                        pthread_cond_signal(&data->env->shared_data->collision_event_cond);
                        pthread_mutex_unlock(&data->env->shared_data->report_mutex);
                    }
                }
            }
        }
        
        // Remove drones that had hard collisions from future time steps
        for (int i = 0; i < data->num_drones; i++) {
            if (drones_to_remove[i]) {
                printf("[COLLISION THREAD] Removing drone %d from future time steps\n", i);
                // Mark drone as invalid for all future time steps
                for (int future_time = current_time + 1; future_time <= data->max_time; future_time++) {
                    data->drone_schedule[future_time][i].is_valid = 0;
                }
            }
        }
        
        pthread_mutex_unlock(&data->env->shared_data->collision_mutex);
        
        // Signal collision detection complete
        pthread_mutex_lock(&data->env->shared_data->simulation_mutex);
        pthread_cond_signal(&data->env->shared_data->collision_check_done_cond);
        pthread_mutex_unlock(&data->env->shared_data->simulation_mutex);
    }
    
    printf("[COLLISION THREAD] Collision detection terminated\n");
    return NULL;
}

// Helper function for recording collision events
bool record_collision_event(ThreadData* data, int drone1_id, int drone2_id, 
                           DroneData* drone1, DroneData* drone2, int time, bool is_hard) {
    // Ensure events array has capacity
    if (*data->events_count >= *data->events_capacity) {
        if (*data->events_capacity == 0) {
            *data->events_capacity = 10;
            *data->events = malloc(*data->events_capacity * sizeof(EventRecord));
        } else {
            *data->events_capacity *= 2;
            *data->events = realloc(*data->events, *data->events_capacity * sizeof(EventRecord));
        }
        
        if (!*data->events) {
            printf("[ERROR] Failed to allocate memory for collision events\n");
            return false;
        }
    }
    
    // Record the event
    EventRecord* event = &(*data->events)[*data->events_count];
    event->time = time;
    event->d1 = drone1_id;
    event->d2 = drone2_id;
    event->pos1 = drone1->pos;
    event->pos2 = drone2->pos;
    event->is_hard = is_hard;
    (*data->events_count)++;
    
    return true;
}

// Helper function for comprehensive report generation
void generate_comprehensive_report(ThreadData* data) {
    // Wait a brief moment to ensure all threads have finished their final messages
    usleep(50000); 
    
    // Use a mutex to ensure report is printed atomically
    pthread_mutex_lock(&data->env->shared_data->report_mutex);
    
    printf("\n=== COMPREHENSIVE SIMULATION REPORT ===\n");
    printf("Total Events Recorded: %d\n", *data->events_count);
    printf("Hard Collisions: %d\n", *data->collision_count);
    
    int proximity_warnings = 0;
    for (int i = 0; i < *data->events_count; i++) {
        if (!(*data->events)[i].is_hard) {
            proximity_warnings++;
        }
    }
    printf("Proximity Warnings: %d\n", proximity_warnings);
    
    printf("\nDrone Status Summary:\n");
    for (int i = 0; i < data->num_drones; i++) {
        if (data->hard_collision_flags[i]) {
            printf("- Drone %d: COLLIDED\n", i);
        } else if (data->warning_flags[i]) {
            printf("- Drone %d: PROXIMITY WARNINGS\n", i);
        } else {
            printf("- Drone %d: CLEAN\n", i);
        }
    }
    
    if (*data->abort_simulation) {
        printf("\nSimulation Status: ABORTED due to excessive collisions\n");
    } else {
        printf("\nSimulation Status: COMPLETED normally\n");
    }
    
    // Generate report file
    generate_report_file("simulation_report.txt", data->num_drones, *data->collision_count,
                        data->warning_flags, data->hard_collision_flags,
                        *data->events, *data->events_count);
    
    printf("=== END REPORT ===\n\n");
    
    pthread_mutex_unlock(&data->env->shared_data->report_mutex);
}

void hybrid_child_process_routine(int drone_id, SharedSimulationData* shared_data) {
    // Silent child process operation
    
    while (shared_data->simulation_active && !shared_data->abort_simulation) {
        sem_wait(&shared_data->time_step_sem);
        
        if (!shared_data->simulation_active || shared_data->abort_simulation) {
            break;
        }
        
        pthread_mutex_lock(&shared_data->position_mutex);
        DroneData* my_data = &shared_data->drone_positions[drone_id];
        bool has_data = my_data->is_valid;
        bool already_reported = shared_data->drone_reported[drone_id];
        
        if (has_data && !already_reported) {
            shared_data->drone_reported[drone_id] = true;
            shared_data->drones_reported_count++;
        }
        pthread_mutex_unlock(&shared_data->position_mutex);
        
        // Always signal completion
        sem_post(&shared_data->report_sem);
    }
}

// US364: Lockstep synchronization implementation
void run_hybrid_time_steps_lockstep(HybridSimulationEnv* env, int max_time, int num_drones, 
                                   DroneData** drone_schedule, bool* warning_flags, 
                                   bool* hard_collision_flags, EventRecord** events, 
                                   int* events_count, int* events_capacity, 
                                   int* collision_count, bool* abort_simulation, int* abort_time) {
    
    printf("[LOCKSTEP] Starting lockstep simulation\n");
    
    // Verify children are still running
    printf("[LOCKSTEP] Checking child process status...\n");
    for (int i = 0; i < num_drones; i++) {
        int status;
        pid_t result = waitpid(env->child_pids[i], &status, WNOHANG);
        if (result > 0) {
            printf("[ERROR] Child %d has already terminated!\n", i);
        }
    }
    
    // Initialize thread data
    env->thread_data->env = env;
    env->thread_data->drone_schedule = drone_schedule;
    env->thread_data->max_time = max_time;
    env->thread_data->num_drones = num_drones;
    env->thread_data->warning_flags = warning_flags;
    env->thread_data->hard_collision_flags = hard_collision_flags;
    env->thread_data->events = events;
    env->thread_data->events_count = events_count;
    env->thread_data->events_capacity = events_capacity;
    env->thread_data->collision_count = collision_count;
    env->thread_data->abort_simulation = abort_simulation;
    env->thread_data->abort_time = abort_time;
    
    // Start threads
    env->threads_active = true;
    
    if (pthread_create(&env->collision_detection_thread, NULL, collision_detection_thread_func, env->thread_data) != 0) {
        perror("Failed to create collision detection thread");
        return;
    }
    
    if (pthread_create(&env->report_coordination_thread, NULL, report_generation_thread_func, env->thread_data) != 0) {
        perror("Failed to create report generation thread");
        return;
    }
    
    if (pthread_create(&env->synchronization_thread, NULL, synchronization_thread_func, env->thread_data) != 0) {
        perror("Failed to create synchronization thread");
        return;
    }
    
    printf("[LOCKSTEP] Starting lockstep synchronized simulation\n");
    
    // Main lockstep simulation loop
    for (int t = 0; t <= max_time; t++) {
        printf("\n--- LOCKSTEP TIME STEP: %d ---\n", t);
        
        // Setup barrier for this time step
        pthread_mutex_lock(&env->shared_data->simulation_mutex);
        env->shared_data->current_time = t;
        env->shared_data->drones_at_barrier = 0;
        env->shared_data->barrier_released = false;
        env->shared_data->barrier_sequence++;
        env->shared_data->current_step_phase = 0;
        
        // Count active drones for this timestep
        int active_drones = count_active_drones_for_timestep(drone_schedule[t], num_drones);
        env->shared_data->expected_active_drones = active_drones;
        
        pthread_cond_signal(&env->shared_data->time_step_cond);
        pthread_mutex_unlock(&env->shared_data->simulation_mutex);
               
        // Load drone data for this timestep
        load_timestep_data_to_shared_memory(env, drone_schedule, t, num_drones);
        
        // Signal ALL drones to start processing this timestep
        printf("[LOCKSTEP] Processing %d drones for time step %d\n", active_drones, t);
        
        for (int i = 0; i < active_drones; i++) {
            sem_post(&env->shared_data->step_start_sem);
        }
        
        // Wait for ALL drones to reach the barrier
        wait_for_all_drones_at_barrier(env);
        
        // Release ALL drones from barrier
        printf("[LOCKSTEP] All drones synchronized\n");
        release_barrier_for_all_drones(env->shared_data);
        
        // Print synchronized positions
        for (int drone_id = 0; drone_id < num_drones; drone_id++) {
            DroneData* drone_data = &env->shared_data->drone_positions[drone_id];
            if (drone_data->is_valid) {
                printf("Drone %d at (%.2f, %.2f, %.2f)\n", 
                       drone_id, drone_data->pos.x, drone_data->pos.y, drone_data->pos.z);
            }
        }
        
        // Collision detection (after ALL drones are synchronized)
        if (active_drones > 1) {
            printf("[LOCKSTEP] Starting collision detection\n");
            sem_post(&env->shared_data->collision_check_sem);
            
            // Wait for collision detection completion
            pthread_mutex_lock(&env->shared_data->simulation_mutex);
            pthread_cond_wait(&env->shared_data->collision_check_done_cond, &env->shared_data->simulation_mutex);
            pthread_mutex_unlock(&env->shared_data->simulation_mutex);
        }
        
        // Check for early abort
        if (env->shared_data->abort_simulation || *abort_simulation) {
            printf("[LOCKSTEP] Early abort at time %d\n", t);
            *abort_simulation = true;
            if (*abort_time == -1) {
                *abort_time = t;
            }
            break;
        }
        
        printf("[LOCKSTEP] Time step %d completed\n", t);
    }
    
    // Cleanup and thread termination
    env->threads_active = false;
    env->simulation_running = false;
    
    printf("[LOCKSTEP] Terminating lockstep simulation\n");
    
    // Signal children to terminate
    env->shared_data->simulation_active = 0;
    for (int i = 0; i < num_drones; i++) {
        sem_post(&env->shared_data->step_start_sem);
        sem_post(&env->shared_data->barrier_release_sem);
    }
    
    // Clean thread shutdown
    pthread_mutex_lock(&env->shared_data->simulation_mutex);
    pthread_cond_broadcast(&env->shared_data->time_step_cond);
    pthread_mutex_unlock(&env->shared_data->simulation_mutex);
    
    pthread_mutex_lock(&env->shared_data->report_mutex);
    pthread_cond_signal(&env->shared_data->collision_event_cond);
    pthread_mutex_unlock(&env->shared_data->report_mutex);
    
    sem_post(&env->shared_data->collision_check_sem);
    pthread_cond_broadcast(&env->shared_data->collision_check_done_cond);
    
    // Wait for threads to complete
    pthread_join(env->collision_detection_thread, NULL);
    pthread_join(env->synchronization_thread, NULL);
    pthread_join(env->report_coordination_thread, NULL);
    
    if (!*abort_simulation) {
        printf("\n=== LOCKSTEP SIMULATION COMPLETED SUCCESSFULLY ===\n");
    } else {
        printf("\n=== LOCKSTEP SIMULATION ABORTED EARLY AT TIME %d ===\n", *abort_time);
    }
}

// US364: Child process routine for true lockstep coordination
void hybrid_child_lockstep_routine(int drone_id, SharedSimulationData* shared_data) {
    
    while (shared_data->simulation_active && !shared_data->abort_simulation) {
        
        // Wait for step start signal from parent
        sem_wait(&shared_data->step_start_sem);
        
        if (!shared_data->simulation_active || shared_data->abort_simulation) {
            break;
        }
        
        // Arrive at barrier
        arrive_at_lockstep_barrier(shared_data, drone_id);
        
        // Wait for barrier release
        sem_wait(&shared_data->barrier_release_sem);
    }
}

// US364: Lockstep barrier coordination
void arrive_at_lockstep_barrier(SharedSimulationData* shared_data, int drone_id) {
    pthread_mutex_lock(&shared_data->simulation_mutex);
    
    // Mark this drone as arrived at barrier
    shared_data->drones_at_barrier++;
    int arrived = shared_data->drones_at_barrier;
    int expected = shared_data->expected_active_drones;
    
    // Check if ALL expected drones have arrived at barrier
    if (arrived >= expected) {
        shared_data->barrier_released = true;
    }
    
    pthread_mutex_unlock(&shared_data->simulation_mutex);
}

void wait_for_all_drones_at_barrier(HybridSimulationEnv* env) { 
    // Wait until barrier is ready for release
    while (!env->shared_data->barrier_released) {
        usleep(10000); 
        
        // Check for abort condition
        if (env->shared_data->abort_simulation) {
            break;
        }
    }
}    

void release_barrier_for_all_drones(SharedSimulationData* shared_data) {
    pthread_mutex_lock(&shared_data->simulation_mutex);
    
    int expected = shared_data->expected_active_drones;
    
    // Release ALL drones from barrier
    for (int i = 0; i < expected; i++) {
        sem_post(&shared_data->barrier_release_sem);
    }
    
    // Reset barrier state for next time step
    shared_data->drones_at_barrier = 0;
    shared_data->barrier_released = false;
    
    pthread_mutex_unlock(&shared_data->simulation_mutex);
}

int count_active_drones_for_timestep(DroneData* timestep_data, int num_drones) {
    int active_count = 0;
    for (int i = 0; i < num_drones; i++) {
        if (timestep_data[i].is_valid) {
            active_count++;
        }
    }
    return active_count;
}

void load_timestep_data_to_shared_memory(HybridSimulationEnv* env, DroneData** drone_schedule, int time_step, int num_drones) {
    pthread_mutex_lock(&env->shared_data->position_mutex);
    
    printf("[LOCKSTEP] Loading timestep %d data to shared memory\n", time_step);
    
    for (int drone_id = 0; drone_id < num_drones; drone_id++) {
        DroneData* schedule_data = &drone_schedule[time_step][drone_id];
        if (schedule_data->is_valid) {
            env->shared_data->drone_positions[drone_id] = *schedule_data;
            env->shared_data->drone_positions[drone_id].time = time_step;
        } else {
            memset(&env->shared_data->drone_positions[drone_id], 0, sizeof(DroneData));
            env->shared_data->drone_positions[drone_id].drone_id = drone_id;
            env->shared_data->drone_positions[drone_id].time = time_step;
            env->shared_data->drone_positions[drone_id].is_valid = 0;
        }
    }
    
    pthread_mutex_unlock(&env->shared_data->position_mutex);
}

void cleanup_hybrid_environment(HybridSimulationEnv* env) {
    if (!env) return;
    
    // Signal all child processes to terminate
    for (int i = 0; i < env->num_drones; i++) {
        if (env->child_pids[i] > 0) {
            kill(env->child_pids[i], SIGUSR1);
        }
    }
    
    // Wait for all children to terminate
    for (int i = 0; i < env->num_drones; i++) {
        if (env->child_pids[i] > 0) {
            waitpid(env->child_pids[i], NULL, 0);
        }
    }
    
    // Cleanup shared memory
    if (env->shared_data) {
        cleanup_shared_memory(env->shared_data);
        detach_shared_memory(env->shared_data);
        destroy_shared_memory(env->shared_data);
    }
    
    free(env->child_pids);
    free(env->thread_data);  // Free the allocated ThreadData
    free(env);
}