#ifndef CSV_PARSER_H
#define CSV_PARSER_H

#include "simulation_defs.h"
#include <stdio.h>

// Function to determine max_drone_id, max_time, and count data entries
int get_simulation_parameters(const char* filename, int* max_drone_id, int* max_time, int* num_data_entries);

// Function to parse the CSV file and populate the schedule
int parse_csv_to_schedule(const char* filename, DroneData** schedule, int max_drone_id, int max_time_val);

#endif // CSV_PARSER_H
