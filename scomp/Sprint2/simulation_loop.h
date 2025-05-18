#ifndef SIMULATION_LOOP_H
#define SIMULATION_LOOP_H

#include "simulation_defs.h"
#include <stdbool.h>
#include <sys/types.h> // For pid_t

void run_time_steps(
    int max_time,
    int num_drones,
    DroneData **drone_schedule,
    int parent_to_child_pipes[][2],
    int child_to_parent_pipes[][2],
    pid_t child_pids[],
    DroneReport **pos_history,
    bool *warning_flags,
    bool *hard_collision_flags,
    EventRecord **events_ptr, // Pointer to pointer for realloc
    int *events_count_ptr,
    int *events_capacity_ptr,
    int *collision_count_ptr, // Counts hard collisions for abort
    bool *abort_simulation_ptr,
    int *abort_time_ptr
);

#endif // SIMULATION_LOOP_H