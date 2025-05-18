#include "simulation_loop.h"
#include "utils.h"
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <errno.h>
#include <signal.h>

void run_time_steps(
    int max_time,
    int num_drones,
    DroneData **drone_schedule,
    int parent_to_child_pipes[][2],
    int child_to_parent_pipes[][2],
    pid_t child_pids[],
    double ***pos_history_coords,
    bool **pos_history_active,
    bool *warning_flags,
    bool *hard_collision_flags,
    EventRecord **events_ptr,
    int *events_count_ptr,
    int *events_capacity_ptr,
    int *collision_count_ptr,
    bool *abort_simulation_ptr,
    int *abort_time_ptr)
{
    EventRecord *events = *events_ptr;

    for (int t = 0; t <= max_time; ++t)
    {
        if (*abort_simulation_ptr)
            break;
        printf("\n--- Time Step: %d ---\n", t);

        // parent → write positions
        for (int id = 0; id < num_drones; ++id)
        {
            if (drone_schedule[t][id].is_valid && !hard_collision_flags[id])
            {
                if (write(parent_to_child_pipes[id][1], &drone_schedule[t][id].pos, sizeof(Point3D)) < 0)
                {
                    if (errno != EPIPE)
                        perror("Parent: Error writing to pipe");
                }
            }
        }

        // Read reports from children and store directly into history
        for (int id = 0; id < num_drones; ++id) {
            DroneReport report_from_child;
            report_from_child.drone_id = id;
            report_from_child.is_active = 0; // Default to inactive

            // Attempt to read from child if it's supposed to be active and not already hard-collided
            if (drone_schedule[t][id].is_valid && !hard_collision_flags[id]) {
                ssize_t n = read(child_to_parent_pipes[id][0], &report_from_child, sizeof(DroneReport));
                if (n < 0 && errno != EAGAIN && errno != EINTR) {
                    // perror("Parent: read from child pipe"); // Error reading
                    report_from_child.is_active = 0; // Ensure inactive
                } else if (n == 0) { // EOF
                    report_from_child.is_active = 0;
                }
                // If n > 0, report_from_child is filled by the read.
                // report_from_child.is_active will be what the child sent.
            }
            // Note: if hard_collision_flags[id] is true, report_from_child.is_active remains 0.
            // If !drone_schedule[t][id].is_valid, report_from_child.is_active remains 0.

            // Store into history based on the outcome
            if (hard_collision_flags[id]) {
                pos_history_active[t][id] = false;
                if (t > 0) {
                    pos_history_coords[t][id][0] = pos_history_coords[t - 1][id][0];
                    pos_history_coords[t][id][1] = pos_history_coords[t - 1][id][1];
                    pos_history_coords[t][id][2] = pos_history_coords[t - 1][id][2];
                } else { // t == 0, hard collision
                    pos_history_coords[t][id][0] = 0.0;
                    pos_history_coords[t][id][1] = 0.0;
                    pos_history_coords[t][id][2] = 0.0;
                }
            } else if (report_from_child.is_active) { // Drone is active and reported its position
                pos_history_active[t][id] = true;
                pos_history_coords[t][id][0] = report_from_child.pos.x;
                pos_history_coords[t][id][1] = report_from_child.pos.y;
                pos_history_coords[t][id][2] = report_from_child.pos.z;
            } else { // Drone is not active (and not a hard collision case)
                pos_history_active[t][id] = false;
                if (t > 0) {
                    pos_history_coords[t][id][0] = pos_history_coords[t - 1][id][0];
                    pos_history_coords[t][id][1] = pos_history_coords[t - 1][id][1];
                    pos_history_coords[t][id][2] = pos_history_coords[t - 1][id][2];
                } else { // t == 0 and inactive
                    pos_history_coords[t][id][0] = 0.0;
                    pos_history_coords[t][id][1] = 0.0;
                    pos_history_coords[t][id][2] = 0.0;
                }
            }
        }

        int active_drones_this_step = 0;
        for (int id = 0; id < num_drones; ++id)
        {
            if (pos_history_active[t][id]) // Check history
            { 
                printf("Drone %d at (%.2f, %.2f, %.2f)\n",
                       id,
                       pos_history_coords[t][id][0], // Read from history
                       pos_history_coords[t][id][1], // Read from history
                       pos_history_coords[t][id][2]);// Read from history
                active_drones_this_step++;
            }
        }
        if (active_drones_this_step == 0 && t < max_time && !(*abort_simulation_ptr))
        {
            printf("No drones reported active at time step %d.\n", t);
        }

        // collision checks…
        for (int i = 0; i < num_drones; ++i)
        {
            if (!pos_history_active[t][i]) // Check history
                continue;
            for (int j = i + 1; j < num_drones; ++j)
            {
                if (!pos_history_active[t][j]) // Check history
                    continue;

                // Construct Point3D for drone i and j from history
                Point3D pos_i = {pos_history_coords[t][i][0], pos_history_coords[t][i][1], pos_history_coords[t][i][2]};
                Point3D pos_j = {pos_history_coords[t][j][0], pos_history_coords[t][j][1], pos_history_coords[t][j][2]};

                double dist = calculate_distance(pos_i, pos_j);
                if (dist < COLLISION_THRESHOLD)
                {
                    bool is_hard = (pos_i.x == pos_j.x &&
                                    pos_i.y == pos_j.y &&
                                    pos_i.z == pos_j.z);

                    if (is_hard)
                    {
                        printf("HARD COLLISION: Drone %d & %d at time %d!\n", i, j, t);
                        hard_collision_flags[i] = hard_collision_flags[j] = true;
                        kill(child_pids[i], SIGUSR1);
                        kill(child_pids[j], SIGUSR1);

                        (*collision_count_ptr)++;
                        if (*collision_count_ptr >= MAX_COLLISIONS_BEFORE_ABORT)
                        {
                            printf("Maximum collisions reached (%d). Aborting early.\n", *collision_count_ptr);
                            *abort_time_ptr = t;
                            for (int k = 0; k < num_drones; ++k)
                            {
                                if (!hard_collision_flags[k])
                                    kill(child_pids[k], SIGUSR1); // Should be SIGTERM for graceful shutdown
                            }
                            *abort_simulation_ptr = true;
                        }
                        // Close pipes for hard-collided drones earlier might be problematic if other logic still expects to use them.
                        // Consider if this is the best place, or if it should be handled by the main loop's write logic.
                        // close(parent_to_child_pipes[i][1]);
                        // close(parent_to_child_pipes[j][1]);

                        if (*events_count_ptr >= *events_capacity_ptr)
                        {
                            int new_capacity;
                            if (*events_capacity_ptr == 0)
                            {
                                new_capacity = INITIAL_EVENTS_CAPACITY;
                            }
                            else
                            {
                                new_capacity = *events_capacity_ptr * 2;
                            }
                            EventRecord *new_events = realloc(events, new_capacity * sizeof(EventRecord));
                            if (!new_events)
                            {
                                perror("Failed to realloc events array for hard collision");
                                exit(EXIT_FAILURE); // Or handle more gracefully
                            }
                            events = new_events;
                            *events_ptr = events;
                            *events_capacity_ptr = new_capacity;
                        }
                        events[*events_count_ptr] = (EventRecord){t, i, j, pos_i, pos_j, true};
                        (*events_count_ptr)++;
                    }
                    else
                    {
                        printf("COLLISION WARNING: Drone %d & %d too close (%.2f) at time %d\n", i, j, dist, t);
                        warning_flags[i] = warning_flags[j] = true;

                        if (*events_count_ptr >= *events_capacity_ptr)
                        {
                            int new_capacity;
                            if (*events_capacity_ptr == 0)
                            {
                                new_capacity = INITIAL_EVENTS_CAPACITY;
                            }
                            else
                            {
                                new_capacity = *events_capacity_ptr * 2;
                            }
                            EventRecord *new_events = realloc(events, new_capacity * sizeof(EventRecord));
                            if (!new_events)
                            {
                                perror("Failed to realloc events array for warning");
                                exit(EXIT_FAILURE); // Or handle more gracefully
                            }
                            events = new_events;
                            *events_ptr = events;
                            *events_capacity_ptr = new_capacity;
                        }
                        events[*events_count_ptr] = (EventRecord){t, i, j, pos_i, pos_j, false};
                        (*events_count_ptr)++;
                    }
                    if (*abort_simulation_ptr)
                        break;
                }
            }
            if (*abort_simulation_ptr)
                break;
        }
    }
}