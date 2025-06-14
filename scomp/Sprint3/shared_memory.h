#ifndef SHARED_MEMORY_H
#define SHARED_MEMORY_H

#include <pthread.h>
#include <semaphore.h>
#include <stdbool.h>
#include "simulation_defs.h"

#define MAX_DRONES 100
#define MAX_TIME_STEPS 1000

typedef struct {
    int simulation_active;
    int current_time;
    int max_time;
    int num_drones;
    int abort_simulation;
    int abort_time;
    int collision_count;
    
    // Drone reporting tracking
    int drones_reported_count;
    bool drone_reported[MAX_DRONES];
    
    // Position history for collision detection
    double pos_history_coords[MAX_DRONES][3]; 
    bool pos_history_active[MAX_DRONES];
    
    // Drone position data
    DroneData* drone_positions;  // Array of drone positions
    
    // Collision detection data
    int* collision_flags;        // Array of collision flags per drone
    bool hard_collision_flags[MAX_DRONES];
    bool warning_flags[MAX_DRONES];
    
    // Synchronization primitives
    pthread_mutex_t simulation_mutex;
    pthread_mutex_t position_mutex;
    pthread_mutex_t collision_mutex;
    pthread_mutex_t report_mutex;
    pthread_mutex_t event_mutex;
    
    pthread_cond_t time_condition;
    pthread_cond_t time_step_ready_cond;
    pthread_cond_t all_drones_reported_cond;
    pthread_cond_t collision_check_done_cond;
    
    // Semaphores for process coordination
    sem_t time_step_sem;
    sem_t collision_check_sem;
    sem_t report_sem;
    sem_t drone_ready_sem;
    
    // Event storage for reporting
    EventRecord* events;
    int event_count;
    int event_capacity;
} SharedSimulationData;

// Function declarations
int create_shared_memory(size_t size);
SharedSimulationData* attach_shared_memory(int shmid);
void initialize_shared_memory(SharedSimulationData* shared_data, int max_time, int num_drones);
void cleanup_shared_memory(SharedSimulationData* shared_data);
void detach_shared_memory(SharedSimulationData* shared_data);
void destroy_shared_memory(int shmid);

#endif 