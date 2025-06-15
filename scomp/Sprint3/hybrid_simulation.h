#ifndef HYBRID_SIMULATION_H
#define HYBRID_SIMULATION_H

#include "simulation_defs.h"
#include "shared_memory.h"
#include <pthread.h>
#include <sys/types.h>

// Forward declaration
struct ThreadData;

typedef struct {
    // Thread management
    pthread_t collision_detection_thread;
    pthread_t report_coordination_thread;
    pthread_t synchronization_thread;
    bool threads_active;
    
    // Process management
    pid_t* child_pids;
    int num_drones;
    int max_time;
    
    // Shared memory
    SharedSimulationData* shared_data;
    int shmid;
    
    // Thread data - use pointer instead of struct
    struct ThreadData* thread_data;
    
    // Simulation state
    bool simulation_running;
} HybridSimulationEnv;

// Now define ThreadData after HybridSimulationEnv
typedef struct ThreadData {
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

// Function declarations
HybridSimulationEnv* initialize_hybrid_environment(int num_drones, int max_time);
void cleanup_hybrid_environment(HybridSimulationEnv* env);
void hybrid_child_process_routine(int drone_id, SharedSimulationData* shared_data);

void run_hybrid_time_steps(HybridSimulationEnv* env, int max_time, int num_drones, 
                          DroneData** drone_schedule, bool* warning_flags, 
                          bool* hard_collision_flags, EventRecord** events, 
                          int* events_count, int* events_capacity, 
                          int* collision_count, bool* abort_simulation, int* abort_time);

// True lockstep synchronization functions
void run_hybrid_time_steps_lockstep(HybridSimulationEnv* env, int max_time, int num_drones, 
                                   DroneData** drone_schedule, bool* warning_flags, 
                                   bool* hard_collision_flags, EventRecord** events, 
                                   int* events_count, int* events_capacity, 
                                   int* collision_count, bool* abort_simulation, int* abort_time);

void hybrid_child_lockstep_routine(int drone_id, SharedSimulationData* shared_data);
void arrive_at_lockstep_barrier(SharedSimulationData* shared_data, int drone_id);
void wait_for_all_drones_at_barrier(HybridSimulationEnv* env);
void release_barrier_for_all_drones(SharedSimulationData* shared_data);
int count_active_drones_for_timestep(DroneData* timestep_data, int num_drones);
void load_timestep_data_to_shared_memory(HybridSimulationEnv* env, DroneData** drone_schedule, int time_step, int num_drones);

// Thread functions
void* collision_detection_thread_func(void* arg);
void* report_generation_thread_func(void* arg);
void* synchronization_thread_func(void* arg);

// Helper functions
void generate_comprehensive_report(ThreadData* data);
bool record_collision_event(ThreadData* data, int drone1_id, int drone2_id, 
                           DroneData* drone1, DroneData* drone2, int time, bool is_hard);

#endif 