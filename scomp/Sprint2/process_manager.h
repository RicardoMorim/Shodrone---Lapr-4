#ifndef PROCESS_MANAGER_H
#define PROCESS_MANAGER_H

#include "simulation_defs.h"
#include <sys/types.h> // For pid_t

// Creates all necessary pipes for parent-child communication.
void create_all_pipes(int num_drones, int parent_to_child_pipes[][2], int child_to_parent_pipes[][2]);

// Forks a process for each drone.
// Manages closing of unused pipe ends in parent and child.
void fork_all_drones(int num_drones,
                     int parent_to_child_pipes[][2],
                     int child_to_parent_pipes[][2],
                     pid_t child_pids[]);

// Closes remaining parent pipe ends and waits for all child processes to terminate.
void cleanup_pipes_and_wait_for_children(int num_drones, pid_t child_pids[], int parent_to_child_pipes[][2]);

#endif // PROCESS_MANAGER_H