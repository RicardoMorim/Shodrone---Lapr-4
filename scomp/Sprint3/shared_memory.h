#ifndef SHARED_MEMORY_H
#define SHARED_MEMORY_H

#include "simulation_defs.h"
#include <pthread.h>
#include <semaphore.h>
#include <time.h>

#define MAX_DRONES 100
#define SHM_SIZE sizeof(SharedSimulationData)

typedef struct {
    // Drone position data
    DroneData drone_positions[MAX_DRONES];
    bool drone_reported[MAX_DRONES];
    
    // Synchronization primitives
    pthread_mutex_t simulation_mutex;
    pthread_mutex_t position_mutex;
    pthread_mutex_t collision_mutex;
    pthread_mutex_t report_mutex;
    
    pthread_cond_t time_step_cond;
    pthread_cond_t collision_event_cond;
    pthread_cond_t collision_check_done_cond;
    pthread_cond_t report_update_cond;
    
    // Semaphores
    sem_t time_step_sem;
    sem_t report_sem;
    sem_t collision_check_sem;
    
    // Simulation state
    int current_time;
    int drones_reported_count;
    bool simulation_active;
    bool abort_simulation;
    
    // Thread coordination flags
    bool collision_thread_ready;
    bool report_thread_ready;
    bool sync_thread_ready;
    
    // Timing and performance metrics
    struct timespec last_time_step;
    int time_step_duration_ms;
    
    // True lockstep barrier synchronization
    sem_t step_start_sem;            
    sem_t step_barrier_sem;          
    sem_t barrier_release_sem;       
    
    // Barrier coordination state
    int drones_at_barrier;          
    int expected_active_drones;      
    bool barrier_released;          
    int barrier_sequence;            
    
    // Step phase tracking
    int current_step_phase;          
} SharedSimulationData;

// Function declarations with correct signatures
SharedSimulationData* create_shared_memory();
SharedSimulationData* attach_shared_memory(int shmid);
int get_shared_memory_id(SharedSimulationData* shared_data);
int destroy_shared_memory(SharedSimulationData* shared_data);
int detach_shared_memory(SharedSimulationData* shared_data);
int initialize_shared_memory(SharedSimulationData* shared_data, int max_time, int num_drones);
void cleanup_shared_memory(SharedSimulationData* shared_data);

#endif