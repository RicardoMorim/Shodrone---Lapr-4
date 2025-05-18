#ifndef SIMULATION_DEFS_H
#define SIMULATION_DEFS_H

#include <stdbool.h> // For bool type
#include <signal.h> // For sig_atomic_t

#define MAX_LINE_LENGTH 256
#define COLLISION_THRESHOLD 1.0 // Threshold for collision detection
#define MAX_COLLISIONS_BEFORE_ABORT 3 // Maximum collisions before aborting simulation
#define MAX_FILENAME_LEN 1024

// Structure to hold 3D coordinates
typedef struct {
    double x, y, z;
} Point3D;

// Structure to hold data for a drone at a specific time
typedef struct {
    int time;
    int drone_id;
    Point3D pos;
    int is_valid; // 1 if data is valid, 0 otherwise
} DroneData;

// Structure for child-to-parent communication
typedef struct {
    int drone_id;
    Point3D pos;
    int is_active; // 1 if active and reporting, 0 otherwise
} DroneReport;

// Global variable for child process signal handling
extern volatile sig_atomic_t terminate_child_flag;

typedef struct {
    int time;
    int d1, d2;
    Point3D pos1, pos2;
    bool is_hard;
} EventRecord;


// Signal handler function declaration
void sigusr1_handler(int sig);

#endif // SIMULATION_DEFS_H
