#ifndef HYBRID_SIMULATION_H
#define HYBRID_SIMULATION_H

#include <pthread.h>
#include <semaphore.h>
#include <sys/types.h>
#include "simulation_defs.h"
#include "shared_memory.h"

// Forward declarations
typedef struct HybridSimulationEnv HybridSimulationEnv;

// Thread data structure for passing parameters to threads
typedef struct {
    HybridSimulationEnv* env;
    DroneData** drone_schedule;
    int max_time;
    int num_drones;
    bool* warning_flags;
    bool* hard_collision_flags;
    EventRecord** events;
    int* events_count;
    int* events_capacity;
    int* collision_count;
    bool* abort_simulation;
    int* abort_time;
} ThreadData;

// Main hybrid simulation environment
typedef struct HybridSimulationEnv {
    // Shared memory management
    int shmid;
    SharedSimulationData* shared_data;
    
    // Child process management
    pid_t* child_pids;
    int num_drones;
    int max_time;
    
    // Parent threads
    pthread_t collision_detection_thread;
    pthread_t synchronization_thread;
    pthread_t report_coordination_thread;
    
    // Thread synchronization
    ThreadData thread_data;
    bool threads_active;
    
    // Simulation state
    volatile bool simulation_running;
    
} HybridSimulationEnv;

// Function declarations
HybridSimulationEnv* initialize_hybrid_environment(int num_drones, int max_time);
void cleanup_hybrid_environment(HybridSimulationEnv* env);

void run_hybrid_time_steps(HybridSimulationEnv* env, int max_time, int num_drones, 
                          DroneData** drone_schedule, bool* warning_flags, 
                          bool* hard_collision_flags, EventRecord** events, 
                          int* events_count, int* events_capacity, 
                          int* collision_count, bool* abort_simulation, int* abort_time);

// Thread functions
void* collision_detection_thread_func(void* arg);
void* synchronization_thread_func(void* arg);
void* report_coordination_thread_func(void* arg);

// Child process function
void hybrid_child_process_routine(int drone_id, SharedSimulationData* shared_data);

// Signal handlers
void setup_hybrid_signal_handlers(void);

#endif 