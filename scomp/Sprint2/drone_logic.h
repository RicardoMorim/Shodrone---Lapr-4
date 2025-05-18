#ifndef DRONE_LOGIC_H
#define DRONE_LOGIC_H

#include "simulation_defs.h"
#include <unistd.h> 


// Child process routine
void child_process_routine(int drone_id, int pipe_to_child_read_fd, int pipe_to_parent_write_fd);

#endif // DRONE_LOGIC_H
