#include "process_manager.h"
#include "drone_logic.h" // For child_process_routine
#include <unistd.h>      // For pipe, fork, close
#include <stdio.h>       // For perror
#include <stdlib.h>      // For exit
#include <sys/wait.h>    // For waitpid

void create_all_pipes(int num_drones, int parent_to_child_pipes[][2], int child_to_parent_pipes[][2]) {
    for (int i = 0; i < num_drones; ++i) {
        if (pipe(parent_to_child_pipes[i]) < 0 ||
            pipe(child_to_parent_pipes[i]) < 0) {
            perror("pipe");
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
            perror("fork");
            exit(EXIT_FAILURE);
        }
        if (pid == 0) { // Child process
            // Close all pipe ends not used by this specific child
            for (int j = 0; j < num_drones; ++j) {
                if (j == i) {
                    // This child uses read end of parent_to_child and write end of child_to_parent
                    close(parent_to_child_pipes[j][1]); // Close write end of parent_to_child
                    close(child_to_parent_pipes[j][0]); // Close read end of child_to_parent
                } else {
                    // Close all ends of pipes for other drones
                    close(parent_to_child_pipes[j][0]);
                    close(parent_to_child_pipes[j][1]);
                    close(child_to_parent_pipes[j][0]);
                    close(child_to_parent_pipes[j][1]);
                }
            }
            child_process_routine(i, parent_to_child_pipes[i][0], child_to_parent_pipes[i][1]);
            exit(EXIT_SUCCESS); // Should not be reached if child_process_routine exits
        } else { // Parent process
            // Close pipe ends not used by parent for this specific child's pipes
            close(parent_to_child_pipes[i][0]); // Parent uses write end
            close(child_to_parent_pipes[i][1]); // Parent uses read end
            child_pids[i] = pid;
        }
    }
}

void cleanup_pipes_and_wait_for_children(int num_drones, pid_t child_pids[], int parent_to_child_pipes[][2]) {
    // Signal EOF to any remaining children by closing the write ends of parent-to-child pipes
    for (int id = 0; id < num_drones; ++id) {
        // Check if the pipe is still open (might have been closed for hard collision)
        // A more robust way would be to track open FDs, but for now, close might return EBADF, which is fine.
        close(parent_to_child_pipes[id][1]);
    }

    // Wait for all child processes to terminate
    for (int i = 0; i < num_drones; ++i) {
        int status;
        waitpid(child_pids[i], &status, 0);
    }
}