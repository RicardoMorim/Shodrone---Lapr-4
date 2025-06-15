#ifndef SIMULATION_DEFS_H
#define SIMULATION_DEFS_H

#include <stdbool.h>
#include <signal.h>

#define MAX_LINE_LENGTH 256
#define HARD_COLLISION_THRESHOLD 0.0    
#define COLLISION_THRESHOLD 1.0         
#define MAX_COLLISIONS_BEFORE_ABORT 3   
#define MAX_FILENAME_LEN 1024
#define INITIAL_EVENTS_CAPACITY 5

typedef struct
{
    double x, y, z;
} Point3D;

// To store the drone data read from the CSV file
typedef struct
{
    int time;
    int drone_id;
    Point3D pos;
    int is_valid;
} DroneData;

// to store the drone's simulated position and status
typedef struct
{
    int drone_id;
    Point3D pos;
    int is_active;
} DroneReport;

extern volatile sig_atomic_t terminate_child_flag;

typedef struct
{
    int time;
    int d1, d2;
    Point3D pos1, pos2;
    bool is_hard;
} EventRecord;

void sigusr1_handler(int sig);

#endif
