#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <sys/wait.h>
#include <errno.h>
#include <stdbool.h>
#include <signal.h>
#include "simulation_defs.h"
#include "csv_parser.h"
#include "drone_logic.h"
#include "utils.h"

int main(int argc, char *argv[])
{
    char csv_filename[MAX_FILENAME_LEN] = "drones.csv";
    signal(SIGPIPE, SIG_IGN);

    if (argc > 1)
    {
        strncpy(csv_filename, argv[1], MAX_FILENAME_LEN - 1);
        csv_filename[MAX_FILENAME_LEN - 1] = '\0';
    }
    printf("Using data file: %s\n", csv_filename);

    int max_drone_id, max_time, num_data_entries;
    if (!get_simulation_parameters(csv_filename, &max_drone_id, &max_time, &num_data_entries))
    {
        fprintf(stderr, "Failed to get simulation parameters. Exiting.\n");
        return 1;
    }
    if (max_drone_id < 0 || max_time < 0)
    {
        fprintf(stderr, "No drone data found or invalid CSV. Exiting.\n");
        return 1;
    }

    int num_drones = max_drone_id + 1;
    pid_t child_pids[num_drones];
    bool *warning_flags      = calloc(num_drones, sizeof(bool));
    bool *hard_collision_flags = calloc(num_drones, sizeof(bool));
    if (!warning_flags || !hard_collision_flags) {
        perror("Failed to allocate collision flag arrays");
        return 1;
    }
    printf("Simulation parameters: Max Drone ID = %d, Max Time = %d, Num Drones = %d\n",
           max_drone_id, max_time, num_drones);

    DroneData **drone_schedule = (DroneData **)malloc((max_time + 1) * sizeof(DroneData *));
    if (!drone_schedule)
    {
        perror("Failed to allocate memory for schedule rows");
        return 1;
    }
    for (int t = 0; t <= max_time; ++t)
    {
        drone_schedule[t] = (DroneData *)malloc(num_drones * sizeof(DroneData));
        if (!drone_schedule[t])
        {
            perror("Failed to allocate memory for schedule columns");
            for (int prev_t = 0; prev_t < t; ++prev_t)
                free(drone_schedule[prev_t]);
            free(drone_schedule);
            return 1;
        }
    }

    if (!parse_csv_to_schedule(csv_filename, drone_schedule, max_drone_id, max_time))
    {
        fprintf(stderr, "Failed to parse CSV into schedule. Exiting.\n");
        for (int t = 0; t <= max_time; ++t)
            free(drone_schedule[t]);
        free(drone_schedule);
        return 1;
    }
    printf("CSV file parsed successfully.\n");

    int parent_to_child_pipes[num_drones][2];
    int child_to_parent_pipes[num_drones][2];

    // 1) create **all** pipes up front
    for (int i = 0; i < num_drones; ++i)
    {
        if (pipe(parent_to_child_pipes[i]) < 0 ||
            pipe(child_to_parent_pipes[i]) < 0)
        {
            perror("pipe");
            exit(1);
        }
    }

    // 2) now fork each child
    for (int i = 0; i < num_drones; ++i)
    {
        pid_t pid = fork();
        if (pid < 0)
        {
            perror("fork");
            exit(1);
        }
        if (pid == 0)
        {
            // — child closes unused FDs —
            // Close everything except:
            //    parent_to_child_pipes[i][0] (read)
            //    child_to_parent_pipes[i][1] (write)
            for (int j = 0; j < num_drones; ++j)
            {
                if (j == i)
                {
                    close(parent_to_child_pipes[j][1]);
                    close(child_to_parent_pipes[j][0]);
                }
                else
                {
                    close(parent_to_child_pipes[j][0]);
                    close(parent_to_child_pipes[j][1]);
                    close(child_to_parent_pipes[j][0]);
                    close(child_to_parent_pipes[j][1]);
                }
            }
            child_process_routine(
                i,
                parent_to_child_pipes[i][0],
                child_to_parent_pipes[i][1]);
            // NOTREACHED
        }
        // only the parent reaches here: record PID
        // PARENT: close the two fds it doesn't use
        close(parent_to_child_pipes[i][0]); // parent never reads on P→C
        close(child_to_parent_pipes[i][1]); // parent never writes on C→P
        child_pids[i] = pid;
    }

    printf("%d drone processes created. Starting simulation…\n", num_drones);
    int collision_count = 0;
    bool abort_simulation = false;
    int abort_time = -1;

    // 3) Allocate a time‐indexed history of DroneReport
    DroneReport **pos_history =
        malloc((max_time + 1) * sizeof(DroneReport *));
    for (int t = 0; t <= max_time; ++t)
    {
        pos_history[t] =
            calloc(num_drones, sizeof(DroneReport));
    }

    DroneReport current_drone_reports[num_drones];

    for (int t = 0; t <= max_time; ++t)
    {
        if (abort_simulation)
            break;
        printf("\n--- Time Step: %d ---\n", t);

        // 3.1) parent → write positions
        for (int id = 0; id < num_drones; ++id)
        {
            if (drone_schedule[t][id].is_valid)
            {
                if (write(parent_to_child_pipes[id][1], &drone_schedule[t][id].pos, sizeof(Point3D)) < 0)
                {
                    if (errno != EPIPE)
                    { // EPIPE means child closed read end, which is expected at termination
                        perror("Parent: Error writing to pipe");
                    }
                }
            }
        }

        // 3.2) first and only read of each child’s reply
        for (int id = 0; id < num_drones; ++id)
        {
            current_drone_reports[id].is_active = 0;
            if (drone_schedule[t][id].is_valid)
            {
                ssize_t n = read(child_to_parent_pipes[id][0],
                                 &current_drone_reports[id],
                                 sizeof(DroneReport));
                if (n < 0 && errno != EAGAIN && errno != EINTR)
                    perror("Parent: read");
            }
        }

        // store into history
        for (int id = 0; id < num_drones; ++id)
        {
            pos_history[t][id] = current_drone_reports[id];
        }

        int active_drones_this_step = 0;
        for (int id = 0; id < num_drones; ++id)
        {
            if (drone_schedule[t][id].is_valid &&
                current_drone_reports[id].is_active)
            {
                printf("Drone %d at (%.2f, %.2f, %.2f)\n",
                       id,
                       current_drone_reports[id].pos.x,
                       current_drone_reports[id].pos.y,
                       current_drone_reports[id].pos.z);
                active_drones_this_step++;
            }
        }
        if (active_drones_this_step == 0 && t < max_time)
        {
            // This might be normal if no drones are scheduled for this time step
            printf("No drones reported active at time step %d.\n", t);
        }

        // collision checks…
        for (int i = 0; i < num_drones; ++i)
        {
            if (!current_drone_reports[i].is_active)
                continue;
            for (int j = i + 1; j < num_drones; ++j)
            {
                if (!current_drone_reports[j].is_active)
                    continue;

                double dist = calculate_distance(
                    current_drone_reports[i].pos,
                    current_drone_reports[j].pos);
                if (dist < COLLISION_THRESHOLD)
                {
                    // detect exact‐match vs warning
                    bool is_hard = (current_drone_reports[i].pos.x == current_drone_reports[j].pos.x &&
                                    current_drone_reports[i].pos.y == current_drone_reports[j].pos.y &&
                                    current_drone_reports[i].pos.z == current_drone_reports[j].pos.z);
                    if (is_hard)
                    {
                        printf(
                            "HARD COLLISION: Drone %d and Drone %d collided exactly at time %d!\n",
                            i, j, t);
                        kill(child_pids[i], SIGUSR1);
                        kill(child_pids[j], SIGUSR1);
                         hard_collision_flags[i] = hard_collision_flags[j] = true;
                    }
                    else
                    {
                        printf(
                            "COLLISION WARNING: Drone %d and Drone %d are too close (distance: %.2f) at time %d!\n",
                            i, j, dist, t);
                            warning_flags[i] = warning_flags[j] = true;
                    }

                    // increment and maybe abort entire simulation
                    collision_count++;
                    if (collision_count >= MAX_COLLISIONS_BEFORE_ABORT)
                    {
                        printf("Maximum collisions reached (%d). Aborting simulation early.\n", collision_count);
                        abort_time = t;
                        for (int k = 0; k < num_drones; ++k)
                            kill(child_pids[k], SIGUSR1);
                        abort_simulation = true;
                        break;
                    }

                    // on hard collision, stop those two drones now
                    if (is_hard)
                    {
                        // close write‐end to signal EOF in child
                        close(parent_to_child_pipes[i][1]);
                        close(parent_to_child_pipes[j][1]);
                    }
                }
                if (abort_simulation)
                    break;
            }
            if (abort_simulation)
                break;
        }
    }

    // 4) Tear down: signal EOF to children, then wait for them
    for (int id = 0; id < num_drones; ++id)
    {
        close(parent_to_child_pipes[id][1]);
    }
    for (int i = 0; i < num_drones; ++i)
    {
        int status;
        waitpid(child_pids[i], &status, 0);
    }

    if (abort_simulation)
        printf("\n--- Simulation Aborted Early at time %d ---\n", abort_time);
    else
        printf("\n--- Simulation Summary ---\n");

    for (int i = 0; i < num_drones; ++i) {
        if (hard_collision_flags[i]) {
            printf("Drone %d collided during the simulation.\n", i);
        }
        else if (warning_flags[i]) {
            printf("Drone %d had a proximity warning during the simulation.\n", i);
        }
        else {
            printf("Drone %d completed without warnings or collisions.\n", i);
        }
    }
    free(warning_flags);
    free(hard_collision_flags);
    for (int t = 0; t <= max_time; ++t)
    {
        free(drone_schedule[t]);
    }
    free(drone_schedule);
    for (int t = 0; t <= max_time; ++t)
        free(pos_history[t]);
    free(pos_history);
    printf("Simulation complete. Exiting.\n");
    return 0;
}
