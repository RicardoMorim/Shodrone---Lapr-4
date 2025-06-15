#include "simulation_defs.h"
#include "csv_parser.h"
#include "hybrid_simulation.h"
#include "reporting.h"
#include "utils.h"
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdbool.h>

int main(int argc, char *argv[]) {
    if (argc != 2) {
        fprintf(stderr, "Usage: %s <csv_file>\n", argv[1]);
        return 1;
    }

    char *filename = argv[1];
    printf("Using data file: %s\n", filename);

    // Use the existing CSV parser functions
    int max_drone_id, max_time, num_data_entries;
    
    // First, get simulation parameters
    if (!get_simulation_parameters(filename, &max_drone_id, &max_time, &num_data_entries)) {
        fprintf(stderr, "Failed to parse CSV file\n");
        return 1;
    }

    int num_drones = max_drone_id + 1;
    printf("Simulation parameters: Max Drone ID = %d, Max Time = %d, Num Drones = %d\n", 
           max_drone_id, max_time, num_drones);
    printf("CSV file parsed successfully.\n");

    // Allocate 2D schedule array
    DroneData **drone_schedule = malloc((max_time + 1) * sizeof(DroneData*));
    if (!drone_schedule) {
        fprintf(stderr, "Failed to allocate drone schedule\n");
        return 1;
    }
    
    for (int t = 0; t <= max_time; t++) {
        drone_schedule[t] = malloc(num_drones * sizeof(DroneData));
        if (!drone_schedule[t]) {
            fprintf(stderr, "Failed to allocate drone schedule for time %d\n", t);
            // Cleanup previously allocated memory
            for (int i = 0; i < t; i++) {
                free(drone_schedule[i]);
            }
            free(drone_schedule);
            return 1;
        }
    }

    // Parse CSV data into the schedule using existing function
    if (!parse_csv_to_schedule(filename, drone_schedule, max_drone_id, max_time)) {
        fprintf(stderr, "Failed to populate drone schedule\n");
        // Cleanup
        for (int t = 0; t <= max_time; t++) {
            free(drone_schedule[t]);
        }
        free(drone_schedule);
        return 1;
    }

    // Initialize simulation state
    bool *warning_flags = calloc(num_drones, sizeof(bool));
    bool *hard_collision_flags = calloc(num_drones, sizeof(bool));
    EventRecord *events = NULL;
    int events_count = 0;
    int events_capacity = 0;
    int collision_count = 0;
    bool abort_simulation = false;
    int abort_time = -1;

    if (!warning_flags || !hard_collision_flags) {
        fprintf(stderr, "Failed to allocate memory for simulation state\n");
        // Cleanup
        for (int t = 0; t <= max_time; t++) {
            free(drone_schedule[t]);
        }
        free(drone_schedule);
        return 1;
    }

    // Initialize and run hybrid simulation
    HybridSimulationEnv *env = initialize_hybrid_environment(num_drones, max_time);
    if (!env) {
        fprintf(stderr, "Failed to initialize hybrid simulation environment\n");
        free(warning_flags);
        free(hard_collision_flags);
        for (int t = 0; t <= max_time; t++) {
            free(drone_schedule[t]);
        }
        free(drone_schedule);
        return 1;
    }

    // Run the simulation
    run_hybrid_time_steps_lockstep(env, max_time, num_drones, drone_schedule, 
                                  warning_flags, hard_collision_flags, &events, 
                                  &events_count, &events_capacity, &collision_count, 
                                  &abort_simulation, &abort_time);

    // Print final summary 
    for (int i = 0; i < num_drones; i++) {
        if (hard_collision_flags[i]) {
            printf("Drone %d collided during the simulation.\n", i);
        } else if (warning_flags[i]) {
            printf("Drone %d had a proximity warning during the simulation.\n", i);
        } else {
            printf("Drone %d completed without warnings or collisions.\n", i);
        }
        fflush(stdout); // Ensure each line is printed completely
    }

    printf("Simulation finished.\n");

    // Cleanup
    cleanup_hybrid_environment(env);
    if (events) free(events);
    free(warning_flags);
    free(hard_collision_flags);
    for (int t = 0; t <= max_time; t++) {
        free(drone_schedule[t]);
    }
    free(drone_schedule);

    return 0;
}