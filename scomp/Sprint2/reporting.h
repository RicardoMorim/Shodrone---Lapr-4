#ifndef REPORTING_H
#define REPORTING_H

#include "simulation_defs.h"
#include <stdbool.h>
#include <stdio.h> // For FILE type

void print_console_summary(
    int num_drones,
    bool abort_simulation,
    int abort_time,
    bool *warning_flags,
    bool *hard_collision_flags
);

void generate_report_file(
    const char *report_filename,
    int num_drones,
    int hard_collision_event_count, // Number of hard collision *events* recorded
    bool *warning_flags,      // To count drones with warnings
    bool *hard_collision_flags, // To count drones with hard collisions
    EventRecord *events,
    int events_count
);

#endif // REPORTING_H