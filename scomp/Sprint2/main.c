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
        perror("Failed to allocate collision flag arrays");
        // Free any already allocated memory if necessary before returning
        return 1;
    }
    printf("Simulation parameters: Max Drone ID = %d, Max Time = %d, Num Drones = %d\n",
           max_drone_id, max_time, num_drones);

    DroneData **drone_schedule = (DroneData **)malloc((max_time + 1) * sizeof(DroneData *));
    if (!drone_schedule)
    {
        perror("Failed to allocate memory for schedule rows");
        free(warning_flags);
        free(hard_collision_flags);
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
            free(warning_flags);
            free(hard_collision_flags);
            return 1;
        }
    }

    if (!parse_csv_to_schedule(csv_filename, drone_schedule, max_drone_id, max_time))
    {
        fprintf(stderr, "Failed to parse CSV into schedule. Exiting.\n");
        for (int t = 0; t <= max_time; ++t)
            free(drone_schedule[t]);
        free(drone_schedule);
        free(warning_flags);
        free(hard_collision_flags);
        return 1;
    }
    printf("CSV file parsed successfully.\n");

    int parent_to_child_pipes[num_drones][2];
    int child_to_parent_pipes[num_drones][2];

    create_all_pipes(num_drones, parent_to_child_pipes, child_to_parent_pipes);
    fork_all_drones(num_drones, parent_to_child_pipes, child_to_parent_pipes, child_pids);

    printf("%d drone processes created. Starting simulation…\n", num_drones);

    int hard_collision_event_count = 0; // Renamed from collision_count to be specific
    bool abort_simulation = false;
    int abort_time = -1;

    DroneReport **pos_history = malloc((max_time + 1) * sizeof(DroneReport *));
    if (!pos_history)
    {
        perror("Failed to allocate memory for position history");
        for (int t = 0; t <= max_time; ++t)
            free(drone_schedule[t]);
        free(drone_schedule);
        free(warning_flags);
        free(hard_collision_flags);
        free(parent_to_child_pipes);
        free(child_to_parent_pipes);
        free(pos_history);

        exit(1);
    }
    for (int t = 0; t <= max_time; ++t)
    {
        pos_history[t] = calloc(num_drones, sizeof(DroneReport));
        if (!pos_history[t])
        {
            perror("Failed to allocate memory for position history");
            
            for (int prev_t = 0; prev_t < t; ++prev_t)
                free(pos_history[prev_t]);

            free(pos_history);
            for (int prev_t = 0; prev_t <= max_time; ++prev_t)
                free(drone_schedule[prev_t]);

            free(drone_schedule);
            free(warning_flags);
            free(hard_collision_flags);
            exit(1);
        }
    }

    int events_capacity = 100;
    int events_count = 0;
    EventRecord *events = malloc(events_capacity * sizeof(EventRecord));
    if (!events)
    {
        perror("Failed to allocate events array"); 
        exit(1);
    }

    run_time_steps(max_time, num_drones, drone_schedule,
                   parent_to_child_pipes, child_to_parent_pipes, child_pids,
                   pos_history, warning_flags, hard_collision_flags,
                   &events, &events_count, &events_capacity,
                   &hard_collision_event_count, &abort_simulation, &abort_time);

    cleanup_pipes_and_wait_for_children(num_drones, child_pids, parent_to_child_pipes);

    print_console_summary(num_drones, abort_simulation, abort_time, warning_flags, hard_collision_flags);
    generate_report_file("simulation_report.txt", num_drones, hard_collision_event_count, warning_flags, hard_collision_flags, events, events_count);

    // Cleanup
    free(events);
    free(warning_flags);
    free(hard_collision_flags);
    for (int t = 0; t <= max_time; ++t)
    {
        free(drone_schedule[t]);
    }
    free(drone_schedule);
    for (int t = 0; t <= max_time; ++t)
    {
        free(pos_history[t]);
    }
    free(pos_history);

    printf("Simulation complete. Exiting.\n");
    return 0;
}