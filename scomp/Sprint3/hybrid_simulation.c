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
        perror("Failed to allocate child PIDs array");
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
    
    // Initialize shared memory structures
    if (initialize_shared_memory(env->shared_data, max_time, num_drones) != 0) {
        destroy_shared_memory(env->shared_data);
        free(env->child_pids);
        free(env->thread_data);
        free(env);
        return NULL;
    }
    
    // Fork child processes for each drone
    for (int i = 0; i < num_drones; i++) {
        pid_t child_pid = fork();
        if (child_pid == 0) {
            // Child process: attach to shared memory and run drone routine
            SharedSimulationData* shared_data = attach_shared_memory(env->shmid);
            if (!shared_data) {
                perror("Child failed to attach shared memory");
                exit(1);
            }
            
            hybrid_child_process_routine(i, shared_data);
            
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
    
    env->simulation_running = true;
    return env;
}

// US362.2: Enhanced Report Generation Thread - Fixed version
void* report_generation_thread_func(void* arg) {
    ThreadData* data = (ThreadData*)arg;
    
    // Initialize report state
    int last_processed_event = 0;
    int report_interval_counter = 0;
    
    printf("[REPORT THREAD] Report generation thread started\n");
    
    // Signal readiness to synchronization thread
    pthread_mutex_lock(&data->env->shared_data->report_mutex);
    data->env->shared_data->report_thread_ready = true;
    pthread_mutex_unlock(&data->env->shared_data->report_mutex);
    
    while (data->env->threads_active) {
        pthread_mutex_lock(&data->env->shared_data->report_mutex);
        
        // Wait for collision events or periodic updates with timeout
        struct timespec timeout;
        clock_gettime(CLOCK_REALTIME, &timeout);
        timeout.tv_sec += 1; // 1 second timeout for periodic updates
        
        int wait_result = pthread_cond_timedwait(&data->env->shared_data->collision_event_cond, 
                                               &data->env->shared_data->report_mutex, &timeout);
        
        if (!data->env->threads_active) {
            pthread_mutex_unlock(&data->env->shared_data->report_mutex);
            break;
        }
        
        // Process new collision events (when wait_result == 0, meaning condition was signaled)
        if (wait_result == 0 && *data->events_count > last_processed_event) {
            printf("[REPORT THREAD] Processing %d new collision events\n", 
                   *data->events_count - last_processed_event);
            
            // Process each new event
            for (int i = last_processed_event; i < *data->events_count; i++) {
                EventRecord* event = &(*data->events)[i];
                
                // Log collision event details
                if (event->is_hard) {
                    printf("[REPORT THREAD] HARD COLLISION logged: Drones %d & %d at time %d\n", 
                           event->d1, event->d2, event->time);
                } else {
                    printf("[REPORT THREAD] PROXIMITY WARNING logged: Drones %d & %d (%.2f) at time %d\n", 
                           event->d1, event->d2, 
                           calculate_distance(event->pos1, event->pos2), event->time);
                }
                
                // Update real-time statistics
                if (event->is_hard) {
                    printf("[REPORT THREAD] Total hard collisions: %d\n", *data->collision_count);
                    
                    // Check if approaching abort threshold
                    if (*data->collision_count >= MAX_COLLISIONS_BEFORE_ABORT - 1) {
                        printf("[REPORT THREAD] WARNING: Approaching collision abort threshold!\n");
                    }
                }
            }
            
            last_processed_event = *data->events_count;
        }
        // Handle timeout case for periodic updates
        else if (wait_result == ETIMEDOUT) {
            // Periodic report updates (every 5 timeout cycles)
            report_interval_counter++;
            if (report_interval_counter >= 5) {
                printf("[REPORT THREAD] Periodic status: Time %d, Events %d, Hard Collisions %d\n", 
                       data->env->shared_data->current_time, *data->events_count, *data->collision_count);
                report_interval_counter = 0;
            }
        }
        
        pthread_mutex_unlock(&data->env->shared_data->report_mutex);
        
        // Brief sleep to prevent excessive CPU usage
        usleep(10000); // 10ms
    }
    
    printf("[REPORT THREAD] Generating final comprehensive report\n");
    
    // Generate final comprehensive report
    generate_comprehensive_report(data);
    
    printf("[REPORT THREAD] Report generation thread terminated\n");
    return NULL;
}

// Helper function for comprehensive report generation 
void generate_comprehensive_report(ThreadData* data) {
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
    
    // Generate report file - ALWAYS use simulation_report.txt
    generate_report_file("simulation_report.txt", data->num_drones, *data->collision_count,
                        data->warning_flags, data->hard_collision_flags,
                        *data->events, *data->events_count);
    
    printf("=== END REPORT ===\n\n");
}

// US362.3: Enhanced Synchronization Thread - Time step coordination and thread management
void* synchronization_thread_func(void* arg) {
    ThreadData* data = (ThreadData*)arg;
    
    int last_synchronized_time = -1;
    int synchronization_cycle = 0;
    
    printf("[SYNC THREAD] Synchronization thread started\n");
    
    // Signal readiness
    pthread_mutex_lock(&data->env->shared_data->simulation_mutex);
    data->env->shared_data->sync_thread_ready = true;
    pthread_mutex_unlock(&data->env->shared_data->simulation_mutex);
    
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
            printf("[SYNC THREAD] Synchronizing time step %d (cycle %d)\n", 
                   current_time, ++synchronization_cycle);
            
            // Coordinate with collision detection thread
            pthread_mutex_lock(&data->env->shared_data->collision_mutex);
            printf("[SYNC THREAD] Coordinating collision detection for time %d\n", current_time);
            pthread_cond_signal(&data->env->shared_data->collision_check_done_cond);
            pthread_mutex_unlock(&data->env->shared_data->collision_mutex);
            
            // Coordinate with report generation thread
            pthread_mutex_lock(&data->env->shared_data->report_mutex);
            printf("[SYNC THREAD] Coordinating report generation for time %d\n", current_time);
            pthread_cond_signal(&data->env->shared_data->report_update_cond);
            pthread_mutex_unlock(&data->env->shared_data->report_mutex);
            
            // Verify all drones have reported for this time step
            pthread_mutex_lock(&data->env->shared_data->position_mutex);
            
            int active_drones = 0;
            int reported_drones = 0;
            for (int i = 0; i < data->num_drones; i++) {
                if (data->env->shared_data->drone_positions[i].is_valid) {
                    active_drones++;
                }
                if (data->env->shared_data->drone_reported[i]) {
                    reported_drones++;
                }
            }
            
            printf("[SYNC THREAD] Time %d: %d/%d drones reported\n", 
                   current_time, reported_drones, active_drones);
            
            pthread_mutex_unlock(&data->env->shared_data->position_mutex);
            
            // Check for synchronization issues
            if (synchronization_cycle % 10 == 0) {
                printf("[SYNC THREAD] Synchronization health check at cycle %d\n", synchronization_cycle);
                
                // Verify thread states
                if (*data->collision_count > 0) {
                    printf("[SYNC THREAD] Collision detection active - %d collisions detected\n", 
                           *data->collision_count);
                }
                
                if (*data->events_count > 0) {
                    printf("[SYNC THREAD] Event logging active - %d events recorded\n", 
                           *data->events_count);
                }
                
                // Check for abort conditions
                if (*data->abort_simulation) {
                    printf("[SYNC THREAD] Abort condition detected - coordinating shutdown\n");
                    
                    // Signal all threads about abort
                    pthread_mutex_lock(&data->env->shared_data->collision_mutex);
                    pthread_cond_broadcast(&data->env->shared_data->collision_check_done_cond);
                    pthread_mutex_unlock(&data->env->shared_data->collision_mutex);
                    
                    pthread_mutex_lock(&data->env->shared_data->report_mutex);
                    pthread_cond_signal(&data->env->shared_data->collision_event_cond);
                    pthread_mutex_unlock(&data->env->shared_data->report_mutex);
                }
            }
            
            last_synchronized_time = current_time;
        }
        
        // Brief sleep to prevent excessive CPU usage
        usleep(5000); // 5ms
    }
    
    printf("[SYNC THREAD] Final synchronization - coordinating thread shutdown\n");
    
    // Final coordination for clean shutdown
    pthread_mutex_lock(&data->env->shared_data->collision_mutex);
    pthread_cond_broadcast(&data->env->shared_data->collision_check_done_cond);
    pthread_mutex_unlock(&data->env->shared_data->collision_mutex);
    
    pthread_mutex_lock(&data->env->shared_data->report_mutex);
    pthread_cond_signal(&data->env->shared_data->collision_event_cond);
    pthread_mutex_unlock(&data->env->shared_data->report_mutex);
    
    printf("[SYNC THREAD] Synchronization thread terminated\n");
    return NULL;
}

// US362.1: Collision Detection Thread with drone removal after hard collision
void* collision_detection_thread_func(void* arg) {
    ThreadData* data = (ThreadData*)arg;
    
    printf("[COLLISION THREAD] Collision detection thread started\n");
    
    // Signal readiness to synchronization thread
    pthread_mutex_lock(&data->env->shared_data->collision_mutex);
    data->env->shared_data->collision_thread_ready = true;
    pthread_mutex_unlock(&data->env->shared_data->collision_mutex);
    
    while (data->env->threads_active) {
        sem_wait(&data->env->shared_data->collision_check_sem);
        
        if (!data->env->threads_active) break;
        
        int current_time = data->env->shared_data->current_time;
        printf("[COLLISION THREAD] Scanning for collisions at time %d\n", current_time);
        
        pthread_mutex_lock(&data->env->shared_data->collision_mutex);
        
        // Track which drones collided this time step
        bool drones_to_remove[data->num_drones];
        for (int i = 0; i < data->num_drones; i++) {
            drones_to_remove[i] = false;
        }
        
        bool new_events_detected = false;
        int events_this_step = 0;
        
        // Check all pairs of drones for collisions and proximity warnings
        for (int i = 0; i < data->num_drones; i++) {
            for (int j = i + 1; j < data->num_drones; j++) {
                DroneData* drone1 = &data->env->shared_data->drone_positions[i];
                DroneData* drone2 = &data->env->shared_data->drone_positions[j];
                
                if (drone1->is_valid && drone2->is_valid) {
                    double distance = calculate_distance(drone1->pos, drone2->pos);
                    
                    // Check for hard collision ONLY when distance is exactly 0.0 (same position)
                    if (distance == 0.0) {
                        printf("HARD COLLISION: Drone %d & %d at time %d!\n", i, j, current_time);
                        
                        data->hard_collision_flags[i] = true;
                        data->hard_collision_flags[j] = true;
                        drones_to_remove[i] = true;
                        drones_to_remove[j] = true;
                        
                        // Add hard collision event record
                        if (*data->events_count < *data->events_capacity || *data->events_capacity == 0) {
                            if (*data->events_capacity == 0) {
                                *data->events_capacity = 10;
                                *data->events = malloc(*data->events_capacity * sizeof(EventRecord));
                            }
                            
                            EventRecord* event = &(*data->events)[*data->events_count];
                            event->time = current_time;
                            event->d1 = i;
                            event->d2 = j;
                            event->pos1 = drone1->pos;
                            event->pos2 = drone2->pos;
                            event->is_hard = true;
                            (*data->events_count)++;
                            
                            new_events_detected = true;
                            events_this_step++;
                        }
                        
                        (*data->collision_count)++;
                        
                        // Check for early abort after each hard collision
                        if (*data->collision_count >= MAX_COLLISIONS_BEFORE_ABORT) {
                            data->env->shared_data->abort_simulation = true;
                            *data->abort_simulation = true;
                            *data->abort_time = current_time;
                            printf("[COLLISION THREAD] Abort threshold reached - signaling shutdown\n");
                        }
                    }
                    // Check for proximity warning (distance > 0 but < 1.0)
                    else if (distance > 0.0 && distance < COLLISION_THRESHOLD) {
                        printf("COLLISION WARNING: Drone %d & %d too close (%.2f) at time %d\n", 
                               i, j, distance, current_time);
                        
                        data->warning_flags[i] = true;
                        data->warning_flags[j] = true;
                        
                        // Add proximity warning event record
                        if (*data->events_count < *data->events_capacity || *data->events_capacity == 0) {
                            if (*data->events_capacity == 0) {
                                *data->events_capacity = 10;
                                *data->events = malloc(*data->events_capacity * sizeof(EventRecord));
                            }
                            
                            EventRecord* event = &(*data->events)[*data->events_count];
                            event->time = current_time;
                            event->d1 = i;
                            event->d2 = j;
                            event->pos1 = drone1->pos;
                            event->pos2 = drone2->pos;
                            event->is_hard = false;
                            (*data->events_count)++;
                            
                            new_events_detected = true;
                            events_this_step++;
                        }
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
        
        // Notify report generation thread about new events
        if (new_events_detected) {
            printf("[COLLISION THREAD] Detected %d new events - notifying report thread\n", events_this_step);
            pthread_mutex_lock(&data->env->shared_data->report_mutex);
            pthread_cond_signal(&data->env->shared_data->collision_event_cond);
            pthread_mutex_unlock(&data->env->shared_data->report_mutex);
        }
        
        // Signal collision detection complete
        pthread_mutex_lock(&data->env->shared_data->simulation_mutex);
        pthread_cond_signal(&data->env->shared_data->collision_check_done_cond);
        pthread_mutex_unlock(&data->env->shared_data->simulation_mutex);
    }
    
    printf("[COLLISION THREAD] Collision detection thread terminated\n");
    return NULL;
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

void run_hybrid_time_steps(HybridSimulationEnv* env, int max_time, int num_drones, 
                          DroneData** drone_schedule, bool* warning_flags, 
                          bool* hard_collision_flags, EventRecord** events, 
                          int* events_count, int* events_capacity, 
                          int* collision_count, bool* abort_simulation, int* abort_time) {
    
    // Initialize thread data using pointer access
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
    
    // Create dedicated threads for US362 (silently)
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
    
    // Main simulation loop
    for (int t = 0; t <= max_time; t++) {
        printf("\n--- Time Step: %d ---\n", t);
        
        // Update current time in shared memory
        pthread_mutex_lock(&env->shared_data->simulation_mutex);
        env->shared_data->current_time = t;
        env->shared_data->drones_reported_count = 0;
        memset(env->shared_data->drone_reported, false, sizeof(env->shared_data->drone_reported));
        pthread_cond_signal(&env->shared_data->time_step_cond);
        pthread_mutex_unlock(&env->shared_data->simulation_mutex);
        
        // Load drone data for this time step
        pthread_mutex_lock(&env->shared_data->position_mutex);
        int active_drones_count = 0;
        for (int drone_id = 0; drone_id < num_drones; drone_id++) {
            DroneData* schedule_data = &drone_schedule[t][drone_id];
            if (schedule_data->is_valid) {
                env->shared_data->drone_positions[drone_id] = *schedule_data;
                env->shared_data->drone_positions[drone_id].time = t;
                active_drones_count++;
            } else {
                memset(&env->shared_data->drone_positions[drone_id], 0, sizeof(DroneData));
                env->shared_data->drone_positions[drone_id].drone_id = drone_id;
                env->shared_data->drone_positions[drone_id].time = t;
                env->shared_data->drone_positions[drone_id].is_valid = 0;
            }
        }
        pthread_mutex_unlock(&env->shared_data->position_mutex);
        
        // Signal ALL drones to proceed
        for (int i = 0; i < num_drones; i++) {
            sem_post(&env->shared_data->time_step_sem);
        }
        
        // Wait for ALL drones to report
        for (int i = 0; i < num_drones; i++) {
            sem_wait(&env->shared_data->report_sem);
        }
        
        // Print drone positions for ALL drones that have valid data
        for (int drone_id = 0; drone_id < num_drones; drone_id++) {
            DroneData* drone_data = &env->shared_data->drone_positions[drone_id];
            if (drone_data->is_valid) {
                printf("Drone %d at (%.2f, %.2f, %.2f)\n", 
                       drone_id, drone_data->pos.x, drone_data->pos.y, drone_data->pos.z);
            }
        }
        
        // Only do collision detection if there are active drones
        if (active_drones_count > 1) {
            // Trigger collision detection (which will print collision messages immediately)
            sem_post(&env->shared_data->collision_check_sem);
            
            // Wait for collision detection to complete
            pthread_mutex_lock(&env->shared_data->simulation_mutex);
            pthread_cond_wait(&env->shared_data->collision_check_done_cond, &env->shared_data->simulation_mutex);
            pthread_mutex_unlock(&env->shared_data->simulation_mutex);
        }
        
        // Check for simulation abort AFTER collision detection
        if (env->shared_data->abort_simulation || *abort_simulation) {
            printf("Maximum collisions reached (%d). Aborting early.\n", MAX_COLLISIONS_BEFORE_ABORT);
            *abort_simulation = true;
            if (*abort_time == -1) {
                *abort_time = t;
            }
            break; // Exit the loop early
        }
    }
    
    // Print appropriate ending message only if we completed normally
    if (!*abort_simulation) {
        printf("\n--- Simulation Summary ---\n");
    } else {
        printf("\n--- Simulation Aborted Early at time %d ---\n", *abort_time);
    }
    
    // Signal threads to terminate (silently)
    env->threads_active = false;
    env->simulation_running = false;
    
    pthread_mutex_lock(&env->shared_data->simulation_mutex);
    env->shared_data->simulation_active = 0;
    pthread_cond_broadcast(&env->shared_data->time_step_cond);
    pthread_mutex_unlock(&env->shared_data->simulation_mutex);
    
    pthread_mutex_lock(&env->shared_data->report_mutex);
    pthread_cond_signal(&env->shared_data->collision_event_cond);
    pthread_mutex_unlock(&env->shared_data->report_mutex);
    
    sem_post(&env->shared_data->collision_check_sem);
    pthread_cond_broadcast(&env->shared_data->collision_check_done_cond);
    
    // Wait for threads to complete (silently)
    pthread_join(env->collision_detection_thread, NULL);
    pthread_join(env->synchronization_thread, NULL);
    pthread_join(env->report_coordination_thread, NULL);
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