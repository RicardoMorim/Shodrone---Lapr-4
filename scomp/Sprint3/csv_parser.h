#ifndef CSV_PARSER_H
#define CSV_PARSER_H

#include "simulation_defs.h"
#include <stdio.h>

int get_simulation_parameters(const char* filename, int* max_drone_id, int* max_time, int* num_data_entries);

int parse_csv_to_schedule(const char* filename, DroneData** schedule, int max_drone_id, int max_time_val);

#endif
