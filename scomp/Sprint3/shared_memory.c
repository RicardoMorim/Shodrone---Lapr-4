#include "shared_memory.h"
#include <sys/shm.h>
#include <sys/ipc.h>
#include <stdlib.h>
#include <stdio.h>
#include <string.h>
#include <unistd.h>

static int global_shmid = -1;  // Track shared memory ID

SharedSimulationData* create_shared_memory() {
    // Create shared memory segment
    global_shmid = shmget(IPC_PRIVATE, sizeof(SharedSimulationData), IPC_CREAT | 0666);
    if (global_shmid == -1) {
        perror("shmget failed");
        return NULL;
    }
    
    // Attach to shared memory
    SharedSimulationData* shared_data = (SharedSimulationData*)shmat(global_shmid, NULL, 0);
    if (shared_data == (SharedSimulationData*)-1) {
        perror("shmat failed");
        shmctl(global_shmid, IPC_RMID, NULL);
        return NULL;
    }
    
    // Initialize the shared memory structure
    memset(shared_data, 0, sizeof(SharedSimulationData));
    
    return shared_data;
}

SharedSimulationData* attach_shared_memory(int shmid) {
    SharedSimulationData* shared_data = (SharedSimulationData*)shmat(shmid, NULL, 0);
    if (shared_data == (SharedSimulationData*)-1) {
        perror("shmat failed in attach");
        return NULL;
    }
    return shared_data;
}

int get_shared_memory_id(SharedSimulationData* shared_data) {
    (void)shared_data;  // Suppress unused parameter warning
    return global_shmid;
}

int detach_shared_memory(SharedSimulationData* shared_data) {
    if (shared_data) {
        return shmdt(shared_data);
    }
    return -1;
}

int destroy_shared_memory(SharedSimulationData* shared_data) {
    if (global_shmid != -1) {
        int result = shmctl(global_shmid, IPC_RMID, NULL);
        global_shmid = -1;
        return result;
    }
    return -1;
}

int initialize_shared_memory(SharedSimulationData* shared_data, int max_time, int max_drones) {
    if (!shared_data) return -1;
    
    // Initialize mutexes
    pthread_mutexattr_t mutex_attr;
    pthread_mutexattr_init(&mutex_attr);
    pthread_mutexattr_setpshared(&mutex_attr, PTHREAD_PROCESS_SHARED);
    
    pthread_mutex_init(&shared_data->simulation_mutex, &mutex_attr);
    pthread_mutex_init(&shared_data->position_mutex, &mutex_attr);
    pthread_mutex_init(&shared_data->collision_mutex, &mutex_attr);
    pthread_mutex_init(&shared_data->report_mutex, &mutex_attr);
    
    // Initialize condition variables
    pthread_condattr_t cond_attr;
    pthread_condattr_init(&cond_attr);
    pthread_condattr_setpshared(&cond_attr, PTHREAD_PROCESS_SHARED);
    
    pthread_cond_init(&shared_data->time_step_cond, &cond_attr);
    pthread_cond_init(&shared_data->collision_event_cond, &cond_attr);
    pthread_cond_init(&shared_data->collision_check_done_cond, &cond_attr);
    pthread_cond_init(&shared_data->report_update_cond, &cond_attr);
    
    // Initialize semaphores
    sem_init(&shared_data->time_step_sem, 1, 0);
    sem_init(&shared_data->report_sem, 1, 0);
    sem_init(&shared_data->collision_check_sem, 1, 0);
    
    // Initialize lockstep barrier semaphores
    if (sem_init(&shared_data->step_start_sem, 1, 0) == -1) {
        perror("Failed to initialize step_start_sem");
        return -1;
    }
    
    if (sem_init(&shared_data->step_barrier_sem, 1, 0) == -1) {
        perror("Failed to initialize step_barrier_sem");
        return -1;
    }
    
    if (sem_init(&shared_data->barrier_release_sem, 1, 0) == -1) {
        perror("Failed to initialize barrier_release_sem");
        return -1;
    }
    
    // Initialize barrier coordination state
    shared_data->drones_at_barrier = 0;
    shared_data->expected_active_drones = max_drones;
    shared_data->barrier_released = false;
    shared_data->barrier_sequence = 0;
    shared_data->current_step_phase = 0;
    
    // Set simulation as active BEFORE children check it
    shared_data->simulation_active = 1;
    shared_data->abort_simulation = false;
    
    pthread_mutexattr_destroy(&mutex_attr);
    pthread_condattr_destroy(&cond_attr);
    
    return 0;
}

void cleanup_shared_memory(SharedSimulationData* shared_data) {
    if (!shared_data) return;
    
    // Destroy mutexes
    pthread_mutex_destroy(&shared_data->simulation_mutex);
    pthread_mutex_destroy(&shared_data->position_mutex);
    pthread_mutex_destroy(&shared_data->collision_mutex);
    pthread_mutex_destroy(&shared_data->report_mutex);
    
    // Destroy condition variables
    pthread_cond_destroy(&shared_data->time_step_cond);
    pthread_cond_destroy(&shared_data->collision_event_cond);
    pthread_cond_destroy(&shared_data->collision_check_done_cond);
    pthread_cond_destroy(&shared_data->report_update_cond);
    
    // Destroy semaphores
    sem_destroy(&shared_data->time_step_sem);
    sem_destroy(&shared_data->report_sem);
    sem_destroy(&shared_data->collision_check_sem);
    
    // Cleanup barrier semaphores
    sem_destroy(&shared_data->step_start_sem);
    sem_destroy(&shared_data->step_barrier_sem);
    sem_destroy(&shared_data->barrier_release_sem);
}