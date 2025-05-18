#include "reporting.h"
#include <stdio.h>

void print_console_summary(
    int num_drones,
    bool abort_simulation,
    int abort_time,
    bool *warning_flags,
    bool *hard_collision_flags)
{
    if (abort_simulation)
    {
        printf("\n--- Simulation Aborted Early at time %d ---\n", abort_time);
    }
    else
    {
        printf("\n--- Simulation Summary ---\n");
    }

    for (int i = 0; i < num_drones; ++i)
    {
        if (hard_collision_flags[i])
        {
            printf("Drone %d collided during the simulation.\n", i);
        }
        else if (warning_flags[i])
        {
            printf("Drone %d had a proximity warning during the simulation.\n", i);
        }
        else
        {
            printf("Drone %d completed without warnings or collisions.\n", i);
        }
    }
}

void generate_report_file(
    const char *report_filename,
    int num_drones,
    int hard_collision_event_count,
    bool *warning_flags,
    bool *hard_collision_flags, // Not directly used for count here, using events
    EventRecord *events,
    int events_count)
{
    FILE *report_file = fopen(report_filename, "w");
    if (!report_file)
    {
        perror("Failed to open report file");
        return;
    }

    fprintf(report_file, "Simulation Report\n");
    fprintf(report_file, "Total Drones: %d\n", num_drones);

    int actual_hard_collisions = 0;
    int actual_warnings = 0;
    for (int e = 0; e < events_count; ++e)
    {
        if (events[e].is_hard)
            actual_hard_collisions++;
        else
            actual_warnings++;
    }
    // The collision_count from main counts unique hard collision *events* that increment the abort counter.
    fprintf(report_file, "Hard Collision Events: %d\n", hard_collision_event_count);
    fprintf(report_file, "Proximity Warning Events: %d\n\n", actual_warnings);

    fprintf(report_file, "Event Details:\n");
    for (int e = 0; e < events_count; ++e)
    {
        EventRecord *ev = &events[e];
        if (ev->is_hard)
        {
            fprintf(report_file,
                    "TIME %d: HARD COLLISION between Drone %d and %d at (%.2f, %.2f, %.2f) & (%.2f, %.2f, %.2f)\n",
                    ev->time, ev->d1, ev->d2,
                    ev->pos1.x, ev->pos1.y, ev->pos1.z,
                    ev->pos2.x, ev->pos2.y, ev->pos2.z);
        }
        else
        {
            fprintf(report_file,
                    "TIME %d: WARNING between Drone %d and %d at positions (%.2f, %.2f, %.2f) & (%.2f, %.2f, %.2f)\n",
                    ev->time, ev->d1, ev->d2,
                    ev->pos1.x, ev->pos1.y, ev->pos1.z,
                    ev->pos2.x, ev->pos2.y, ev->pos2.z);
        }
    }
    fprintf(report_file, "\nSimulation %s\n", hard_collision_event_count > 0 ? "FAIL" : "PASS");
    fclose(report_file);
}