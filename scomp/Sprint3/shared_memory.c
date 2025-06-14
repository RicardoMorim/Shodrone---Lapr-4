#include "shared_memory.h"
#include <sys/ipc.h>
#include <sys/shm.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>

int create_shared_memory(size_t size) {
    key_t key = ftok(".", 'S');
    if (key == -1) {
        perror("ftok failed");
        return -1;
    }
    
    int shmid = shmget(key, size, IPC_CREAT | 0666);
    if (shmid == -1) {
        perror("shmget failed");
        return -1;
    }
    
    return shmid;
}

SharedSimulationData* attach_shared_memory(int shmid) {
    SharedSimulationData* shared_data = (SharedSimulationData*)shmat(shmid, NULL, 0);
    if (shared_data == (SharedSimulationData*)-1) {
        perror("shmat failed");
        return NULL;
    }
    return shared_data;
}

void initialize_shared_memory(SharedSimulationData* shared_data, int max_time, int num_drones) {
    shared_data->simulation_active = 1;
    shared_data->current_time = 0;
    shared_data->max_time = max_time;
    shared_data->num_drones = num_drones;
    shared_data->abort_simulation = 0;
    shared_data->abort_time = -1;
    shared_data->collision_count = 0;
    shared_data->drones_reported_count = 0;
    
    // Initialize arrays
    memset(shared_data->drone_reported, false, sizeof(shared_data->drone_reported));
    memset(shared_data->pos_history_coords, 0, sizeof(shared_data->pos_history_coords));
    memset(shared_data->pos_history_active, false, sizeof(shared_data->pos_history_active));
    memset(shared_data->hard_collision_flags, false, sizeof(shared_data->hard_collision_flags));
    memset(shared_data->warning_flags, false, sizeof(shared_data->warning_flags));
    
    // Allocate drone positions array within shared memory
    // Calculate offset for drone positions array
    char* base_ptr = (char*)shared_data;
    char* drone_pos_ptr = base_ptr + sizeof(SharedSimulationData);
    shared_data->drone_positions = (DroneData*)drone_pos_ptr;
    memset(shared_data->drone_positions, 0, num_drones * sizeof(DroneData));
    
    // Allocate collision flags array within shared memory
    char* collision_flags_ptr = drone_pos_ptr + (num_drones * sizeof(DroneData));
    shared_data->collision_flags = (int*)collision_flags_ptr;
    memset(shared_data->collision_flags, 0, num_drones * sizeof(int));
    
    // Allocate events array within shared memory
    char* events_ptr = collision_flags_ptr + (num_drones * sizeof(int));
    shared_data->events = (EventRecord*)events_ptr;
    shared_data->event_capacity = INITIAL_EVENTS_CAPACITY;
    shared_data->event_count = 0;
    memset(shared_data->events, 0, INITIAL_EVENTS_CAPACITY * sizeof(EventRecord));
    
    // Initialize mutexes with shared process attributes
    pthread_mutexattr_t mutex_attr;
    pthread_mutexattr_init(&mutex_attr);
    pthread_mutexattr_setpshared(&mutex_attr, PTHREAD_PROCESS_SHARED);
    
    pthread_mutex_init(&shared_data->simulation_mutex, &mutex_attr);
    pthread_mutex_init(&shared_data->position_mutex, &mutex_attr);
    pthread_mutex_init(&shared_data->collision_mutex, &mutex_attr);
    pthread_mutex_init(&shared_data->report_mutex, &mutex_attr);
    pthread_mutex_init(&shared_data->event_mutex, &mutex_attr);
    
    pthread_mutexattr_destroy(&mutex_attr);
    
    // Initialize condition variables with shared process attributes
    pthread_condattr_t cond_attr;
    pthread_condattr_init(&cond_attr);
    pthread_condattr_setpshared(&cond_attr, PTHREAD_PROCESS_SHARED);
    
    pthread_cond_init(&shared_data->time_condition, &cond_attr);
    pthread_cond_init(&shared_data->time_step_ready_cond, &cond_attr);
    pthread_cond_init(&shared_data->all_drones_reported_cond, &cond_attr);
    pthread_cond_init(&shared_data->collision_check_done_cond, &cond_attr);
    
    pthread_condattr_destroy(&cond_attr);
    
    // Initialize semaphores (process-shared)
    sem_init(&shared_data->time_step_sem, 1, 0);
    sem_init(&shared_data->collision_check_sem, 1, 0);
    sem_init(&shared_data->report_sem, 1, 0);
    sem_init(&shared_data->drone_ready_sem, 1, 0);
    
    printf("Shared memory initialized successfully.\n");
}

void cleanup_shared_memory(SharedSimulationData* shared_data) {
    // Don't free the arrays since they're allocated within shared memory segment
    // The shared memory segment will be destroyed as a whole
    
    // Destroy mutexes
    pthread_mutex_destroy(&shared_data->simulation_mutex);
    pthread_mutex_destroy(&shared_data->position_mutex);
    pthread_mutex_destroy(&shared_data->collision_mutex);
    pthread_mutex_destroy(&shared_data->report_mutex);
    pthread_mutex_destroy(&shared_data->event_mutex);
    
    // Destroy condition variables
    pthread_cond_destroy(&shared_data->time_condition);
    pthread_cond_destroy(&shared_data->time_step_ready_cond);
    pthread_cond_destroy(&shared_data->all_drones_reported_cond);
    pthread_cond_destroy(&shared_data->collision_check_done_cond);
    
    // Destroy semaphores
    sem_destroy(&shared_data->time_step_sem);
    sem_destroy(&shared_data->collision_check_sem);
    sem_destroy(&shared_data->report_sem);
    sem_destroy(&shared_data->drone_ready_sem);
}

void detach_shared_memory(SharedSimulationData* shared_data) {
    if (shmdt(shared_data) == -1) {
        perror("shmdt failed");
    }
}

void destroy_shared_memory(int shmid) {
    if (shmctl(shmid, IPC_RMID, NULL) == -1) {
        perror("shmctl IPC_RMID failed");
    }
}