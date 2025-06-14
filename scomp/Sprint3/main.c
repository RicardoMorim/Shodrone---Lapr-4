#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <sys/wait.h>
#include <stdbool.h>
#include <signal.h>
#include <pthread.h>

#include "simulation_defs.h"
#include "csv_parser.h"
#include "utils.h"
#include "reporting.h"
#include "shared_memory.h"
#include "hybrid_simulation.h"

int main(int argc, char *argv[])
{
    char csv_filename[MAX_FILENAME_LEN] = "drones.csv";

    if (argc > 1)
    {
        strncpy(csv_filename, argv[1], MAX_FILENAME_LEN - 1);
        csv_filename[MAX_FILENAME_LEN - 1] = '\0';
    }
    printf("Using data file: %s\n", csv_filename);
    printf("Starting Hybrid Simulation with Shared Memory and Multi-threading...\n");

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
    
    printf("Simulation parameters: Max Drone ID = %d, Max Time = %d, Num Drones = %d\n",
           max_drone_id, max_time, num_drones);

    // Allocate drone schedule 
    DroneData **drone_schedule = (DroneData **)malloc((max_time + 1) * sizeof(DroneData *));
    if (!drone_schedule)
    {
        perror("Failed to allocate drone_schedule (time dimension)");
        exit(EXIT_FAILURE);
    }
    for (int t = 0; t <= max_time; ++t)
    {
        drone_schedule[t] = (DroneData *)calloc(num_drones, sizeof(DroneData));
        if (!drone_schedule[t])
        {
            perror("Failed to allocate drone_schedule (drone dimension)");
            // Cleanup on error
            for (int prev_t = 0; prev_t < t; ++prev_t) {
                free(drone_schedule[prev_t]);
            }
            free(drone_schedule);
            exit(EXIT_FAILURE);
        }
    }

    if (!parse_csv_to_schedule(csv_filename, drone_schedule, max_drone_id, max_time))
    {
        fprintf(stderr, "Failed to parse CSV data. Exiting.\n");
        // Cleanup on error
        for (int t = 0; t <= max_time; ++t) {
            free(drone_schedule[t]);
        }
        free(drone_schedule);
        return 1;
    }

    printf("CSV data parsed successfully.\n");

    // Initialize hybrid simulation environment
    HybridSimulationEnv* env = initialize_hybrid_environment(num_drones, max_time);
    if (!env) {
        fprintf(stderr, "Failed to initialize hybrid simulation environment. Exiting.\n");
        // Cleanup on error
        for (int t = 0; t <= max_time; ++t) {
            free(drone_schedule[t]);
        }
        free(drone_schedule);
        return 1;
    }

    // Initialize simulation state 
    bool *warning_flags = calloc(num_drones, sizeof(bool));
    bool *hard_collision_flags = calloc(num_drones, sizeof(bool));
    if (!warning_flags || !hard_collision_flags) {
        perror("Failed to allocate memory for flags");
        cleanup_hybrid_environment(env);
        // Cleanup on error
        for (int t = 0; t <= max_time; ++t) {
            free(drone_schedule[t]);
        }
        free(drone_schedule);
        exit(EXIT_FAILURE);
    }

    // Run hybrid simulation 
    EventRecord *events = NULL;
    int events_count = 0;
    int events_capacity = 0;
    bool abort_simulation = false;
    int abort_time = -1;
    int collision_count = 0;

    run_hybrid_time_steps(env, max_time, num_drones, drone_schedule,
                         warning_flags, hard_collision_flags,
                         &events, &events_count, &events_capacity,
                         &collision_count, &abort_simulation, &abort_time);

    // Generate reports 
    print_console_summary(num_drones, abort_simulation, abort_time, warning_flags, hard_collision_flags);
    generate_report_file("simulation_report.txt", num_drones, collision_count, warning_flags, hard_collision_flags, events, events_count);

    // Cleanup hybrid environment
    cleanup_hybrid_environment(env);

    printf("Hybrid simulation completed successfully.\n");

    // Free allocated memory 
    for (int t = 0; t <= max_time; ++t) {
        free(drone_schedule[t]);
    }
    free(drone_schedule);
    free(warning_flags);
    free(hard_collision_flags);
    free(events);

    return EXIT_SUCCESS;
}