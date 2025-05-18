#include "process_manager.h"
#include "drone_logic.h" 
#include <unistd.h>      
#include <stdio.h>       
#include <stdlib.h>      
#include <sys/wait.h>    

void create_all_pipes(int num_drones, int parent_to_child_pipes[][2], int child_to_parent_pipes[][2]) {
    for (int i = 0; i < num_drones; ++i) {
        if (pipe(parent_to_child_pipes[i]) < 0 || pipe(child_to_parent_pipes[i]) < 0) {
            perror("Failed to create pipes");
            exit(EXIT_FAILURE);
        }
    }
}

void fork_all_drones(int num_drones,
                     int parent_to_child_pipes[][2],
                     int child_to_parent_pipes[][2],
                     pid_t child_pids[]) {
    for (int i = 0; i < num_drones; ++i) {
        pid_t pid = fork();
        if (pid < 0) {
            perror("Failed to fork process");
            exit(EXIT_FAILURE);
        }

        if (pid == 0) { // Child process
            // Close all pipe ends not used by this specific child
            for (int j = 0; j < num_drones; ++j) {
                if (j == i) {
                    // This child uses read end of its parent_to_child pipe
                    close(parent_to_child_pipes[j][1]); 
                    // This child uses write end of its child_to_parent pipe
                    close(child_to_parent_pipes[j][0]); 
                } else {
                    // Close all ends of pipes belonging to other drones
                    close(parent_to_child_pipes[j][0]);
                    close(parent_to_child_pipes[j][1]);
                    close(child_to_parent_pipes[j][0]);
                    close(child_to_parent_pipes[j][1]);
                }
            }
            // Execute the drone's logic. The child will exit from this routine.
            child_process_routine(i, parent_to_child_pipes[i][0], child_to_parent_pipes[i][1]);
            // Should not be reached if child_process_routine calls exit()
            exit(EXIT_SUCCESS); 
        } else { // Parent process
            // Close pipe ends not used by the parent for this child's pipes
            close(parent_to_child_pipes[i][0]); // Parent uses the write end
            close(child_to_parent_pipes[i][1]); // Parent uses the read end
            child_pids[i] = pid;
        }
    }
}

void cleanup_pipes_and_wait_for_children(int num_drones, pid_t child_pids[], int parent_to_child_pipes[][2]) {
    // Signal EOF to any remaining children by closing the write ends of parent-to-child pipes.
    // This helps ensure children terminate if they are waiting on a read.
    for (int id = 0; id < num_drones; ++id) {
        // Close the write end of the parent-to-child pipe for this drone
        close(parent_to_child_pipes[id][1]);
    }

    // Wait for all child processes to terminate to prevent zombies
    for (int i = 0; i < num_drones; ++i) {
        int status;
        if (waitpid(child_pids[i], &status, 0) < 0) {
            perror("waitpid failed");
        }
    }
}