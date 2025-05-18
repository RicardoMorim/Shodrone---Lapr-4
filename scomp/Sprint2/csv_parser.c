#include "csv_parser.h"
#include <string.h>
#include <stdlib.h>
#include <stdio.h> // For perror, fprintf, FILE ops

// Function to determine max_drone_id, max_time, and count data entries
int get_simulation_parameters(const char *filename, int *max_drone_id, int *max_time, int *num_data_entries)
{
    FILE *file = fopen(filename, "r");

    if (!file)
    {
        char filepath[MAX_LINE_LENGTH];
        snprintf(filepath, sizeof(filepath), "files/%s", filename);
        file = fopen(filepath, "r");
    }

    if (!file)
    {
        perror("Error opening CSV file");
        return 0;
    }

    char line[MAX_LINE_LENGTH];
    *max_drone_id = -1;
    *max_time = -1;
    *num_data_entries = 0;

    // Skip only the header line
    if (fgets(line, sizeof(line), file) == NULL)
    {
        fclose(file);
        fprintf(stderr, "Error reading or empty CSV file (header line).\n");
        return 0;
    }

    int current_time, current_id;
    while (fgets(line, sizeof(line), file))
    {
        // Basic parsing to get time and id
        if (sscanf(line, "%d,%d,", &current_time, &current_id) == 2)
        {
            if (current_id > *max_drone_id)
            {
                *max_drone_id = current_id;
            }
            if (current_time > *max_time)
            {
                *max_time = current_time;
            }
            (*num_data_entries)++;
        }
    }
    fclose(file);

    if (*max_drone_id == -1 || *max_time == -1)
    {
        fprintf(stderr, "No valid data found in CSV or CSV format error.\n");
        return 0;
    }
    return 1;
}

// Function to parse the CSV file and populate the schedule
int parse_csv_to_schedule(const char *filename, DroneData **schedule, int max_drone_id, int max_time_val)
{

    FILE *file = fopen(filename, "r");

    if (!file)
    {
        char filepath[MAX_LINE_LENGTH];
        snprintf(filepath, sizeof(filepath), "files/%s", filename);
        file = fopen(filepath, "r");
    }
    
    if (!file)
    {
        perror("Error opening CSV file for parsing");
        return 0;
    }

    // Initialize schedule
    for (int t = 0; t <= max_time_val; ++t)
    {
        for (int id = 0; id <= max_drone_id; ++id)
        {
            schedule[t][id].is_valid = 0;
            schedule[t][id].time = t;
            schedule[t][id].drone_id = id;
        }
    }

    char line[MAX_LINE_LENGTH];
    // Skip comment and header lines
    if (!fgets(line, sizeof(line), file))
    {
        fprintf(stderr, "Could not read header line from CSV.\n");
        fclose(file);
        return 0;
    }

    int time_val, id_val;
    double x_val, y_val, z_val;
    int line_num = 2; // Account for skipped comment and header

    while (fgets(line, sizeof(line), file))
    {
        line_num++;
        char *pos_str = strchr(line, '\"');
        if (pos_str)
        {
            char *first_comma = strchr(line, ',');
            if (!first_comma)
                continue;
            *first_comma = '\0';
            time_val = atoi(line);

            char *second_comma = strchr(first_comma + 1, ',');
            if (!second_comma)
                continue;
            *second_comma = '\0';
            id_val = atoi(first_comma + 1);

            *first_comma = ','; // Restore for safety, though not strictly needed here
            *second_comma = ',';
            if (sscanf(pos_str, "\"(%lf, %lf, %lf)\"", &x_val, &y_val, &z_val) == 3 ||
                sscanf(pos_str, "\"(%lf,%lf,%lf)\"", &x_val, &y_val, &z_val) == 3)
            {
                if (id_val >= 0 && id_val <= max_drone_id && time_val >= 0 && time_val <= max_time_val)
                {
                    schedule[time_val][id_val].pos.x = x_val;
                    schedule[time_val][id_val].pos.y = y_val;
                    schedule[time_val][id_val].pos.z = z_val;
                    schedule[time_val][id_val].is_valid = 1;
                }
            }
            else
            {
                // fprintf(stderr, "Warning: Could not parse position string on line %d: %s\n", line_num, pos_str);
            }
        }
    }
    fclose(file);
    return 1;
}
