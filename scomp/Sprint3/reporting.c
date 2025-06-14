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
    bool *hard_collision_flags, 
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
    
    // Count hard collisions and warnings separately
    int hard_collision_events = 0;
    int warning_events = 0;
    
    for (int i = 0; i < events_count; i++) {
        if (events[i].is_hard) {
            hard_collision_events++;
        } else {
            warning_events++;
        }
    }
    
    fprintf(report_file, "Hard Collision Events: %d\n", hard_collision_events);
    fprintf(report_file, "Proximity Warning Events: %d\n", warning_events);
    fprintf(report_file, "\n");

    if (events_count > 0) {
        fprintf(report_file, "Event Details:\n");
        for (int i = 0; i < events_count; i++) {
            EventRecord* event = &events[i];
            if (event->is_hard) {
                fprintf(report_file, "TIME %d: HARD COLLISION between Drone %d and %d at positions (%.2f, %.2f, %.2f) & (%.2f, %.2f, %.2f)\n",
                        event->time, event->d1, event->d2,
                        event->pos1.x, event->pos1.y, event->pos1.z,
                        event->pos2.x, event->pos2.y, event->pos2.z);
            } else {
                fprintf(report_file, "TIME %d: WARNING between Drone %d and %d at positions (%.2f, %.2f, %.2f) & (%.2f, %.2f, %.2f)\n",
                        event->time, event->d1, event->d2,
                        event->pos1.x, event->pos1.y, event->pos1.z,
                        event->pos2.x, event->pos2.y, event->pos2.z);
            }
        }
        fprintf(report_file, "\n");
    }

    // Determine simulation result
    bool simulation_failed = false;
    for (int i = 0; i < num_drones; i++) {
        if (hard_collision_flags[i]) {
            simulation_failed = true;
            break;
        }
    }
    
    if (simulation_failed) {
        fprintf(report_file, "Simulation FAIL\n");
    } else {
        fprintf(report_file, "Simulation PASS\n");
    }

    fclose(report_file);
}