#ifndef DRONE_LOGIC_H
#define DRONE_LOGIC_H

#include "simulation_defs.h"
#include <unistd.h> // For pipe read/write, close, exit

// Global variable for child process signal handling (declaration already in simulation_defs.h)
// extern volatile sig_atomic_t terminate_child_flag;

// Signal handler function declaration (already in simulation_defs.h)
// void sigusr1_handler(int sig);

// Child process routine
void child_process_routine(int drone_id, int pipe_to_child_read_fd, int pipe_to_parent_write_fd);

#endif // DRONE_LOGIC_H
