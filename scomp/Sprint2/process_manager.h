#ifndef PROCESS_MANAGER_H
#define PROCESS_MANAGER_H

#include "simulation_defs.h"
#include <sys/types.h> 

void create_all_pipes(int num_drones, int parent_to_child_pipes[][2], int child_to_parent_pipes[][2]);

void fork_all_drones(int num_drones,
                     int parent_to_child_pipes[][2],
                     int child_to_parent_pipes[][2],
                     pid_t child_pids[]);

void cleanup_pipes_and_wait_for_children(int num_drones, pid_t child_pids[], int parent_to_child_pipes[][2]);

#endif 