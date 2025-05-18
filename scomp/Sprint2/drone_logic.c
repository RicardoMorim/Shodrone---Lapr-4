#include "drone_logic.h"
#include "simulation_defs.h"
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <errno.h>
#include <signal.h>
#include <string.h>

volatile sig_atomic_t terminate_child_flag = 0;
static int this_drone_id_for_handler; 

void sigusr1_handler(int sig) {
    terminate_child_flag = 1;
}

void sigterm_handler(int sig) {
    printf("Drone %d: Terminating due to simulation abort.\n", this_drone_id_for_handler); 
    terminate_child_flag = 1;
}

void child_process_routine(int drone_id, int pipe_to_child_read_fd, int pipe_to_parent_write_fd) {
    this_drone_id_for_handler = drone_id;

    struct sigaction sa_usr1;
    memset(&sa_usr1, 0, sizeof(sa_usr1));
    sa_usr1.sa_handler = sigusr1_handler;
    sigfillset(&sa_usr1.sa_mask);
    sa_usr1.sa_flags = 0;
    if (sigaction(SIGUSR1, &sa_usr1, NULL) == -1) {
        perror("Child: sigaction failed for SIGUSR1");
        exit(EXIT_FAILURE);
    }

    // Setup SIGTERM handler
    struct sigaction sa_term;
    memset(&sa_term, 0, sizeof(sa_term));
    sa_term.sa_handler = sigterm_handler;
    sigfillset(&sa_term.sa_mask);
    sa_term.sa_flags = 0; // Important: ensure syscalls are interrupted
    if (sigaction(SIGTERM, &sa_term, NULL) == -1) {
        perror("Child: sigaction failed for SIGTERM");
        exit(EXIT_FAILURE);
    }

    Point3D current_pos;
    DroneReport report;
    report.drone_id = drone_id;

    while (!terminate_child_flag) {
        ssize_t bytes_read = read(pipe_to_child_read_fd, &current_pos, sizeof(Point3D));

        if (bytes_read < 0) {
            if (errno == EINTR) {
                // Interrupted by a signal, re-check termination flag
                continue;
            }
            perror("Child: Error reading from pipe");
            break;
        }

        if (bytes_read == 0) {
            // EOF: Parent closed the pipe
            break;
        }

        report.pos = current_pos;
        report.is_active = 1;

        if (write(pipe_to_parent_write_fd, &report, sizeof(DroneReport)) < 0) {
            if (errno == EPIPE) {
                // Parent closed its read end, expected during shutdown or collision
            } else if (errno == EINTR && terminate_child_flag) {
                // Interrupted by our own termination signal
            } else {
                perror("Child: Error writing to pipe");
            }
            break;
        }
    }

    if (terminate_child_flag) {
        // If terminated by SIGUSR1, the message was already printed.
        // If by SIGTERM, a generic message might have been printed or none.
        // Send a final report if possible, but is_active should be 0.
        DroneReport final_report;
        final_report.drone_id = drone_id;
        final_report.pos = current_pos; // Last known position
        final_report.is_active = 0;
        // Attempt to send a final status update. Ignore errors as pipe might be closed.
        write(pipe_to_parent_write_fd, &final_report, sizeof(DroneReport));
    }

    close(pipe_to_child_read_fd);
    close(pipe_to_parent_write_fd);
    exit(EXIT_SUCCESS);
}