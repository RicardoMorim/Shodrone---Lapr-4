#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <sys/wait.h>
#include <stdbool.h>
#include <signal.h>

#include "simulation_defs.h"
#include "csv_parser.h"
#include "utils.h"
#include "process_manager.h"
#include "simulation_loop.h"
#include "reporting.h"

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
    pid_t child_pids[num_drones]; // VLA for PIDs
    bool *warning_flags = calloc(num_drones, sizeof(bool));
    bool *hard_collision_flags = calloc(num_drones, sizeof(bool));
    if (!warning_flags || !hard_collision_flags)
    {
        perror("Failed to allocate memory for flags");

        exit(EXIT_FAILURE);
    }
    printf("Simulation parameters: Max Drone ID = %d, Max Time = %d, Num Drones = %d\n",
           max_drone_id, max_time, num_drones);

    DroneData **drone_schedule = (DroneData **)malloc((max_time + 1) * sizeof(DroneData *));
    if (!drone_schedule)
    {
        perror("Failed to allocate drone_schedule (time dimension)");
        free(warning_flags);
        free(hard_collision_flags);
        exit(EXIT_FAILURE);
    }
    for (int t = 0; t <= max_time; ++t)
    {
        drone_schedule[t] = (DroneData *)calloc(num_drones, sizeof(DroneData));
        if (!drone_schedule[t])
        {
            perror("Failed to allocate drone_schedule (drone dimension)");

            for (int prev_t = 0; prev_t < t; ++prev_t)
            {
                free(drone_schedule[prev_t]);
            }
            free(drone_schedule);
            free(warning_flags);
            free(hard_collision_flags);
            exit(EXIT_FAILURE);
        }
    }

    if (!parse_csv_to_schedule(csv_filename, drone_schedule, max_drone_id, max_time))
    {
        fprintf(stderr, "Error parsing CSV into schedule.\n");

        for (int t = 0; t <= max_time; ++t)
        {
            free(drone_schedule[t]);
        }
        free(drone_schedule);
        free(warning_flags);
        free(hard_collision_flags);
        exit(EXIT_FAILURE);
    }
    printf("CSV file parsed successfully.\n");

    int parent_to_child_pipes[num_drones][2];
    int child_to_parent_pipes[num_drones][2];

    create_all_pipes(num_drones, parent_to_child_pipes, child_to_parent_pipes);
    fork_all_drones(num_drones, parent_to_child_pipes, child_to_parent_pipes, child_pids);

    // History data structures
    double ***pos_history_coords = NULL;
    bool **pos_history_active = NULL;

    pos_history_coords = (double ***)malloc((max_time + 1) * sizeof(double **));
    if (!pos_history_coords)
    {
        perror("Failed to allocate pos_history_coords (time dimension)");
        for (int t = 0; t <= max_time; ++t)
        {
            free(drone_schedule[t]);
        }
        free(drone_schedule);
        free(warning_flags);
        free(hard_collision_flags);
        exit(EXIT_FAILURE);
    }
    for (int t = 0; t <= max_time; ++t)
    {
        pos_history_coords[t] = (double **)malloc(num_drones * sizeof(double *));
        if (!pos_history_coords[t])
        {
            perror("Failed to allocate pos_history_coords (drone dimension)");

            exit(EXIT_FAILURE);
        }
        for (int d = 0; d < num_drones; ++d)
        {
            pos_history_coords[t][d] = (double *)calloc(3, sizeof(double)); // 3 for x,y,z
            if (!pos_history_coords[t][d])
            {
                perror("Failed to allocate pos_history_coords (coordinate dimension)");

                for (int t = 0; t <= max_time; ++t)
                {
                    free(drone_schedule[t]);
                }
                free(drone_schedule);
                free(warning_flags);
                free(hard_collision_flags);

                exit(EXIT_FAILURE);
            }
        }
    }

    // Allocate pos_history_active [max_time+1][num_drones]
    pos_history_active = (bool **)malloc((max_time + 1) * sizeof(bool *));
    if (!pos_history_active)
    {
        perror("Failed to allocate pos_history_active (time dimension)");

        exit(EXIT_FAILURE);
    }
    for (int t = 0; t <= max_time; ++t)
    {
        pos_history_active[t] = (bool *)calloc(num_drones, sizeof(bool));
        if (!pos_history_active[t])
        {
            perror("Failed to allocate pos_history_active (drone dimension)");

            exit(EXIT_FAILURE);
        }
    }

    // Simulation state variables
    EventRecord *events = NULL;    // Dynamically allocated array for events
    int events_count = 0;          // Number of events currently stored
    int events_capacity = 0;       // Current capacity of the events array
    bool abort_simulation = false; // Flag to signal early termination
    int abort_time = -1;
    int collision_count = 0; // Count of hard collision events

    run_time_steps(max_time, num_drones, drone_schedule,
                   parent_to_child_pipes, child_to_parent_pipes, child_pids,
                   pos_history_coords, pos_history_active, // Pass new history structures
                   warning_flags, hard_collision_flags,
                   &events, &events_count, &events_capacity,
                   &collision_count, &abort_simulation, &abort_time);

    print_console_summary(num_drones, abort_simulation, abort_time, warning_flags, hard_collision_flags);
    generate_report_file("simulation_report.txt", num_drones, collision_count, warning_flags, hard_collision_flags, events, events_count);

    // Cleanup
    cleanup_pipes_and_wait_for_children(num_drones, child_pids, parent_to_child_pipes);

    printf("Simulation finished.\n");

    // Free allocated memory
    for (int t = 0; t <= max_time; ++t)
    {
        free(drone_schedule[t]);
    }
    free(drone_schedule);

    // Free pos_history_coords
    if (pos_history_coords)
    {
        for (int t = 0; t <= max_time; ++t)
        {
            if (pos_history_coords[t])
            {
                for (int d = 0; d < num_drones; ++d)
                {
                    free(pos_history_coords[t][d]);
                }
                free(pos_history_coords[t]);
            }
        }
        free(pos_history_coords);
    }

    // Free pos_history_active
    if (pos_history_active)
    {
        for (int t = 0; t <= max_time; ++t)
        {
            free(pos_history_active[t]);
        }
        free(pos_history_active);
    }

    free(warning_flags);
    free(hard_collision_flags);
    free(events); // Free the event records

    return EXIT_SUCCESS;
}