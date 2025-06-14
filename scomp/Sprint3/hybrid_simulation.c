#include "hybrid_simulation.h"
#include "utils.h"
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <sys/wait.h>
#include <signal.h>
#include <errno.h>
#include <math.h>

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
    // Reduced logging - only essential messages
    
    HybridSimulationEnv* env = malloc(sizeof(HybridSimulationEnv));
    if (!env) {
        perror("Failed to allocate hybrid environment");
        return NULL;
    }
    
    memset(env, 0, sizeof(HybridSimulationEnv));
    env->num_drones = num_drones;
    env->max_time = max_time;
    env->simulation_running = true;
    env->threads_active = false;
    
    // Allocate child process tracking
    env->child_pids = calloc(num_drones, sizeof(pid_t));
    if (!env->child_pids) {
        perror("Failed to allocate child_pids array");
        free(env);
        return NULL;
    }
    
    // Create shared memory segment
    size_t shared_mem_size = sizeof(SharedSimulationData) + 
                            (num_drones * sizeof(DroneData)) +
                            (num_drones * sizeof(int)) +
                            (INITIAL_EVENTS_CAPACITY * sizeof(EventRecord));
    
    env->shmid = create_shared_memory(shared_mem_size);
    if (env->shmid == -1) {
        fprintf(stderr, "Failed to create shared memory\n");
        free(env->child_pids);
        free(env);
        return NULL;
    }
    
    // Attach shared memory
    env->shared_data = attach_shared_memory(env->shmid);
    if (!env->shared_data) {
        fprintf(stderr, "Failed to attach shared memory\n");
        destroy_shared_memory(env->shmid);
        free(env->child_pids);
        free(env);
        return NULL;
    }
    
    // Initialize shared memory
    initialize_shared_memory(env->shared_data, max_time, num_drones);
    
    // Setup signal handlers
    setup_hybrid_signal_handlers();
    
    // Fork drone processes (silently)
    for (int i = 0; i < num_drones; i++) {
        pid_t pid = fork();
        if (pid == -1) {
            perror("Fork failed");
            // Cleanup existing children
            for (int j = 0; j < i; j++) {
                kill(env->child_pids[j], SIGTERM);
            }
            cleanup_hybrid_environment(env);
            return NULL;
        } else if (pid == 0) {
            // Child process (silent)
            hybrid_child_process_routine(i, env->shared_data);
            exit(0);
        } else {
            // Parent process (no logging per child)
            env->child_pids[i] = pid;
        }
    }
    
    return env;
}

void run_hybrid_time_steps(HybridSimulationEnv* env, int max_time, int num_drones, 
                          DroneData** drone_schedule, bool* warning_flags, 
                          bool* hard_collision_flags, EventRecord** events, 
                          int* events_count, int* events_capacity, 
                          int* collision_count, bool* abort_simulation, int* abort_time) {
    
    // Initialize thread data
    env->thread_data.env = env;
    env->thread_data.drone_schedule = drone_schedule;
    env->thread_data.max_time = max_time;
    env->thread_data.num_drones = num_drones;
    env->thread_data.warning_flags = warning_flags;
    env->thread_data.hard_collision_flags = hard_collision_flags;
    env->thread_data.events = events;
    env->thread_data.events_count = events_count;
    env->thread_data.events_capacity = events_capacity;
    env->thread_data.collision_count = collision_count;
    env->thread_data.abort_simulation = abort_simulation;
    env->thread_data.abort_time = abort_time;
    
    // Create dedicated threads (silently)
    env->threads_active = true;
    
    if (pthread_create(&env->collision_detection_thread, NULL, collision_detection_thread_func, &env->thread_data) != 0) {
        perror("Failed to create collision detection thread");
        return;
    }
    
    if (pthread_create(&env->synchronization_thread, NULL, synchronization_thread_func, &env->thread_data) != 0) {
        perror("Failed to create synchronization thread");
        return;
    }
    
    if (pthread_create(&env->report_coordination_thread, NULL, report_coordination_thread_func, &env->thread_data) != 0) {
        perror("Failed to create report coordination thread");
        return;
    }
    
    // Main simulation loop (coordinated by threads)
    for (int t = 0; t <= max_time; t++) {
        if (*abort_simulation) {
            printf("Simulation aborted at time %d due to excessive collisions\n", t);
            break;
        }
        
        printf("\n--- Time Step: %d ---\n", t);
        
        // Update current time in shared memory
        pthread_mutex_lock(&env->shared_data->simulation_mutex);
        env->shared_data->current_time = t;
        env->shared_data->drones_reported_count = 0;
        memset(env->shared_data->drone_reported, false, sizeof(env->shared_data->drone_reported));
        pthread_mutex_unlock(&env->shared_data->simulation_mutex);
        
        // Load drone data for this time step
        pthread_mutex_lock(&env->shared_data->position_mutex);
        int active_drones = 0;
        for (int drone_id = 0; drone_id < num_drones; drone_id++) {
            DroneData* schedule_data = &drone_schedule[t][drone_id];
            if (schedule_data->is_valid) {
                // Copy to shared memory
                env->shared_data->drone_positions[drone_id] = *schedule_data;
                env->shared_data->drone_positions[drone_id].time = t;
                active_drones++;
            } else {
                // Mark as inactive
                memset(&env->shared_data->drone_positions[drone_id], 0, sizeof(DroneData));
                env->shared_data->drone_positions[drone_id].drone_id = drone_id;
                env->shared_data->drone_positions[drone_id].time = t;
                env->shared_data->drone_positions[drone_id].is_valid = 0;
            }
        }
        pthread_mutex_unlock(&env->shared_data->position_mutex);
        
        // Signal drones to proceed (only once per drone)
        for (int i = 0; i < num_drones; i++) {
            sem_post(&env->shared_data->time_step_sem);
        }
        
        // Wait for all active drones to report
        for (int i = 0; i < active_drones; i++) {
            sem_wait(&env->shared_data->report_sem);
        }
        
        // Trigger collision detection
        sem_post(&env->shared_data->collision_check_sem);
        
        // Wait for collision detection to complete
        pthread_mutex_lock(&env->shared_data->simulation_mutex);
        pthread_cond_wait(&env->shared_data->collision_check_done_cond, &env->shared_data->simulation_mutex);
        pthread_mutex_unlock(&env->shared_data->simulation_mutex);
        
        // Print ordered output (drone positions only, no "Time X:" prefix)
        for (int drone_id = 0; drone_id < num_drones; drone_id++) {
            DroneData* drone_data = &env->shared_data->drone_positions[drone_id];
            if (drone_data->is_valid) {
                printf("Drone %d at (%.2f, %.2f, %.2f)\n", 
                       drone_id, drone_data->pos.x, drone_data->pos.y, drone_data->pos.z);
            }
        }
        
        // Check for simulation abort
        if (env->shared_data->abort_simulation) {
            *abort_simulation = true;
            *abort_time = t;
            break;
        }
    }
    
    // Signal threads to terminate (silently)
    env->threads_active = false;
    env->simulation_running = false;
    
    pthread_mutex_lock(&env->shared_data->simulation_mutex);
    env->shared_data->simulation_active = 0;
    pthread_mutex_unlock(&env->shared_data->simulation_mutex);
    
    // Wake up all waiting threads
    sem_post(&env->shared_data->collision_check_sem);
    pthread_cond_broadcast(&env->shared_data->collision_check_done_cond);
    
    // Wait for threads to complete
    pthread_join(env->collision_detection_thread, NULL);
    pthread_join(env->synchronization_thread, NULL);
    pthread_join(env->report_coordination_thread, NULL);
}

// Thread implementations (reduced logging)
void* collision_detection_thread_func(void* arg) {
    ThreadData* data = (ThreadData*)arg;
    
    while (data->env->threads_active) {
        sem_wait(&data->env->shared_data->collision_check_sem);
        
        if (!data->env->threads_active) break;
        
        int current_time = data->env->shared_data->current_time;
        
        // Collision detection logic with proper differentiation
        pthread_mutex_lock(&data->env->shared_data->collision_mutex);
        
        // Check all pairs of drones for collisions and proximity warnings
        for (int i = 0; i < data->num_drones; i++) {
            for (int j = i + 1; j < data->num_drones; j++) {
                DroneData* drone1 = &data->env->shared_data->drone_positions[i];
                DroneData* drone2 = &data->env->shared_data->drone_positions[j];
                
                if (drone1->is_valid && drone2->is_valid) {
                    // Use existing calculate_distance function from utils.h
                    double distance = calculate_distance(drone1->pos, drone2->pos);
                    
                    // Check for hard collision first (most severe)
                    if (distance < HARD_COLLISION_THRESHOLD) {
                        printf("HARD COLLISION: Drone %d & %d collided (%.2f) at time %d\n", 
                               i, j, distance, current_time);
                        
                        // Mark drones as having hard collisions
                        data->hard_collision_flags[i] = true;
                        data->hard_collision_flags[j] = true;
                        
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
                            event->is_hard = true; // Hard collision
                            (*data->events_count)++;
                        }
                        
                        // Increment collision count for hard collisions
                        (*data->collision_count)++;
                        
                        // Hard collisions always trigger abort check
                        if (*data->collision_count >= MAX_COLLISIONS_BEFORE_ABORT) {
                            data->env->shared_data->abort_simulation = true;
                            *data->abort_simulation = true;
                            *data->abort_time = current_time;
                        }
                    }
                    // Check for proximity warning (less severe than collision)
                    else if (distance < COLLISION_THRESHOLD) {
                        printf("COLLISION WARNING: Drone %d & %d too close (%.2f) at time %d\n", 
                               i, j, distance, current_time);
                        
                        // Mark drones as having proximity warnings (not hard collisions)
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
                            event->is_hard = false; // Proximity warning, not hard collision
                            (*data->events_count)++;
                        }
                        
                        // Don't increment collision_count for warnings - only for hard collisions
                        // Check abort condition only if we have actual hard collisions
                        // (This logic may need adjustment based on requirements)
                    }
                }
            }
        }
        
        pthread_mutex_unlock(&data->env->shared_data->collision_mutex);
        
        // Signal collision detection complete
        pthread_mutex_lock(&data->env->shared_data->simulation_mutex);
        pthread_cond_signal(&data->env->shared_data->collision_check_done_cond);
        pthread_mutex_unlock(&data->env->shared_data->simulation_mutex);
    }
    
    return NULL;
}

void* synchronization_thread_func(void* arg) {
    ThreadData* data = (ThreadData*)arg;
    
    while (data->env->threads_active) {
        // Monitor and coordinate synchronization
        usleep(1000); // Small delay to prevent busy waiting
        
        if (!data->env->simulation_running) break;
    }
    
    return NULL;
}

void* report_coordination_thread_func(void* arg) {
    ThreadData* data = (ThreadData*)arg;
    
    while (data->env->threads_active) {
        // Monitor and coordinate reporting
        usleep(1000); // Small delay to prevent busy waiting
        
        if (!data->env->simulation_running) break;
    }
    
    return NULL;
}

void hybrid_child_process_routine(int drone_id, SharedSimulationData* shared_data) {
    // Silent child process operation
    
    while (shared_data->simulation_active && !shared_data->abort_simulation) {
        // Wait for time step signal
        sem_wait(&shared_data->time_step_sem);
        
        if (!shared_data->simulation_active || shared_data->abort_simulation) {
            break;
        }
        
        // Check if this drone has data for this time step
        pthread_mutex_lock(&shared_data->position_mutex);
        DroneData* my_data = &shared_data->drone_positions[drone_id];
        bool has_data = my_data->is_valid;
        
        // Mark this drone as reported to prevent duplicate processing
        if (has_data && !shared_data->drone_reported[drone_id]) {
            shared_data->drone_reported[drone_id] = true;
            shared_data->drones_reported_count++;
        }
        pthread_mutex_unlock(&shared_data->position_mutex);
        
        if (has_data && shared_data->drone_reported[drone_id]) {
            // Report that this drone has processed its data (only once)
            sem_post(&shared_data->report_sem);
        }
    }
}

void cleanup_hybrid_environment(HybridSimulationEnv* env) {
    if (!env) return;
    
    // Signal all children to terminate (silently)
    for (int i = 0; i < env->num_drones; i++) {
        if (env->child_pids[i] > 0) {
            kill(env->child_pids[i], SIGTERM);
        }
    }
    
    // Wait for all children
    for (int i = 0; i < env->num_drones; i++) {
        if (env->child_pids[i] > 0) {
            int status;
            waitpid(env->child_pids[i], &status, 0);
        }
    }
    
    // Cleanup shared memory
    if (env->shared_data) {
        cleanup_shared_memory(env->shared_data);
        detach_shared_memory(env->shared_data);
    }
    
    if (env->shmid != -1) {
        destroy_shared_memory(env->shmid);
    }
    
    // Free resources
    free(env->child_pids);
    free(env);
}