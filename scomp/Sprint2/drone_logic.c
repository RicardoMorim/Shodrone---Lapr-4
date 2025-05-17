#include "drone_logic.h"
#include <stdio.h>  
#include <stdlib.h> 
#include <signal.h> 
#include <string.h> // For memset
#include <errno.h>  

// Define the global flag and handler here as they are specific to drone_logic
volatile sig_atomic_t terminate_child_flag = 0;
// Current drone ID for signal handler
static int this_drone_id;

void sigusr1_handler(int sig) {
    (void)sig;
    // Notify collision detected in child
    printf("Drone %d: collision detected!\n", this_drone_id);
    terminate_child_flag = 1;
}

void child_process_routine(int drone_id, int pipe_to_child_read_fd, int pipe_to_parent_write_fd) {
    // Store drone_id for handler
    this_drone_id = drone_id;
    // Install SIGUSR1 handler and block other signals during handling
    struct sigaction sa;
    memset(&sa, 0, sizeof(sa));
    sa.sa_handler = sigusr1_handler;
    sigfillset(&sa.sa_mask);
    sa.sa_flags = 0;
    sigaction(SIGUSR1, &sa, NULL);

    Point3D current_pos;
    DroneReport report;
    report.drone_id = drone_id;

    while (!terminate_child_flag) {
        ssize_t bytes_read = read(pipe_to_child_read_fd, &current_pos, sizeof(Point3D));
        if (bytes_read <= 0) {
            if (bytes_read < 0 && errno != EAGAIN && errno != EINTR) { // EINTR can happen if signal interrupts read
                perror("Child: Error reading from pipe");
            }
            break; 
        }
        
        report.pos = current_pos;
        report.is_active = 1;

        if (write(pipe_to_parent_write_fd, &report, sizeof(DroneReport)) < 0) {
            if (errno != EAGAIN && errno != EINTR) {
                perror("Child: Error writing to pipe");
            }
            break;
        }
    }
    
    if (terminate_child_flag) {
        report.is_active = 0;
        // Best effort write, ignore error if pipe is already closed by parent
        write(pipe_to_parent_write_fd, &report, sizeof(DroneReport)); 
    }

    close(pipe_to_child_read_fd);
    close(pipe_to_parent_write_fd);
    exit(0);
}
