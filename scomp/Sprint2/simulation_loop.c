#include "simulation_loop.h"
#include "utils.h"
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <signal.h>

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
    EventRecord **events_ptr,
    int *events_count_ptr,
    int *events_capacity_ptr,
    int *collision_count_ptr,
    bool *abort_simulation_ptr,
    int *abort_time_ptr)
{
    DroneReport current_drone_reports[num_drones];
    EventRecord *events = *events_ptr;

    for (int t = 0; t <= max_time; ++t)
    {
        if (*abort_simulation_ptr)
            break;
        printf("\n--- Time Step: %d ---\n", t);

        // 3.1) parent → write positions
        for (int id = 0; id < num_drones; ++id)
        {
            if (drone_schedule[t][id].is_valid && !hard_collision_flags[id])
            {
                if (write(parent_to_child_pipes[id][1], &drone_schedule[t][id].pos, sizeof(Point3D)) < 0)
                {
                    perror("Parent: Error writing to pipe");
                }
            }
        }

        // 3.2) first and only read of each child’s reply
        for (int id = 0; id < num_drones; ++id)
        {
            current_drone_reports[id].is_active = 0; // Default to inactive
            if (drone_schedule[t][id].is_valid && !hard_collision_flags[id])
            { // Don't read from hard-collided drones
                ssize_t n = read(child_to_parent_pipes[id][0], &current_drone_reports[id], sizeof(DroneReport));
                if (n < 0)
                {
                    perror("Parent: read from child pipe");
                }
                else if (n == 0)
                {
                    current_drone_reports[id].is_active = 0;
                }
                // If n > 0, current_drone_reports[id] is filled, is_active will be set by child
            }
            else if (hard_collision_flags[id])
            { // If hard-collided, mark inactive
                current_drone_reports[id].drone_id = id;
                // pos_history will retain its last known position from previous step if needed
                current_drone_reports[id].is_active = 0;
            }
        }

        // store into history
        for (int id = 0; id < num_drones; ++id)
        {
            // If drone was hard-collided and we didn't read, ensure its entry reflects inactivity
            // and retains its ID. Position will be from last valid report or zeroed by calloc.
            if (hard_collision_flags[id] && !current_drone_reports[id].is_active)
            {
                pos_history[t][id].drone_id = id;
                pos_history[t][id].is_active = 0;
                if (t > 0)
                    pos_history[t][id].pos = pos_history[t - 1][id].pos; // Carry over last pos
            }
            else
            {
                pos_history[t][id] = current_drone_reports[id];
            }
        }

        int active_drones_this_step = 0;
        for (int id = 0; id < num_drones; ++id)
        {
            if (current_drone_reports[id].is_active)
            { // Check based on report, not just schedule
                printf("Drone %d at (%.2f, %.2f, %.2f)\n",
                       id,
                       current_drone_reports[id].pos.x,
                       current_drone_reports[id].pos.y,
                       current_drone_reports[id].pos.z);
                active_drones_this_step++;
            }
        }
        if (active_drones_this_step == 0 && t < max_time && !(*abort_simulation_ptr))
        {
            printf("No drones reported active at time step %d.\n", t);
        }

        // collision checks
        for (int i = 0; i < num_drones; ++i)
        {
            if (!current_drone_reports[i].is_active)
                continue;
            for (int j = i + 1; j < num_drones; ++j)
            {
                if (!current_drone_reports[j].is_active)
                    continue;

                double dist = calculate_distance(current_drone_reports[i].pos, current_drone_reports[j].pos);
                if (dist < COLLISION_THRESHOLD)
                {
                    bool is_hard = (current_drone_reports[i].pos.x == current_drone_reports[j].pos.x &&
                                    current_drone_reports[i].pos.y == current_drone_reports[j].pos.y &&
                                    current_drone_reports[i].pos.z == current_drone_reports[j].pos.z);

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
                                // If a drone wasn't part of a hard collision itself,
                                // send SIGTERM to tell it to shut down cleanly.
                                // If it was part of a hard collision, it already got SIGUSR1.
                                if (current_drone_reports[k].is_active && !hard_collision_flags[k]) {
                                    kill(child_pids[k], SIGTERM);
                                }
                            }
                            *abort_simulation_ptr = true;
                        }
                        close(parent_to_child_pipes[i][1]); // Stop sending data to this child
                        close(parent_to_child_pipes[j][1]);

                        if (*events_count_ptr >= *events_capacity_ptr)
                        {
                            *events_capacity_ptr *= 2;
                            events = realloc(events, (*events_capacity_ptr) * sizeof(EventRecord));
                            if (!events)
                            {
                                perror("Failed to realloc events array");
                                exit(EXIT_FAILURE);
                            }
                            *events_ptr = events;
                        }
                        events[*events_count_ptr] = (EventRecord){t, i, j, current_drone_reports[i].pos, current_drone_reports[j].pos, true};
                        (*events_count_ptr)++;
                    }
                    else
                    {
                        printf("COLLISION WARNING: Drone %d & %d too close (%.2f) at time %d\n", i, j, dist, t);
                        warning_flags[i] = warning_flags[j] = true;
                        // if we ever need to signal for warnings, just add these lines
                        // kill(child_pids[i], SIGUSR1);
                        // kill(child_pids[j], SIGUSR1);

                        if (*events_count_ptr >= *events_capacity_ptr)
                        {
                            *events_capacity_ptr *= 2;
                            events = realloc(events, (*events_capacity_ptr) * sizeof(EventRecord));
                            if (!events)
                            {
                                perror("Failed to realloc events array");
                                exit(EXIT_FAILURE);
                            }
                            *events_ptr = events;
                        }
                        events[*events_count_ptr] = (EventRecord){t, i, j, current_drone_reports[i].pos, current_drone_reports[j].pos, false};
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