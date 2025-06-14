# US362 - Implement function-specific threads in the parent process

## 1. Context

This user story is part of the simulation system designed to validate drone figure safety by modeling drone behavior in a 3D environment. This user story represents the advanced implementation of dedicated threading functionality within the hybrid simulation system. Building upon the simulation architecture introduced in US361, this story introduces concurrency within the parent simulation controller by segregating core responsibilities into dedicated threads.

It ensures that simulation functionalities such as collision detection and report generation are handled concurrently, enhancing scalability and responsiveness, aintaining thread safety and data consistency across all simulation components for large-scale drone shows.

### 1.1 List of issues

Analysis: Define requirements for concurrent, function-specific threads and their safe coordination.

Design: Specify threading architecture, responsibilities of each thread, and synchronization mechanisms (mutexes, condition variables).

Implement: Develop thread functions for collision detection, report generation, and synchronization, ensuring thread safety and responsiveness.

Test: Validate concurrent thread operation, event detection, reporting, and clean shutdown under various simulation scenarios.

## 2. Requirements

**US 362**  As a Product Owner, I want the simulation controller parent process to have at least two dedicated threads (one for collision detection and one for report generation), so that each functionality operates concurrently and independently.

**Acceptance Criteria:**

- US362.1: The parent process creates a collision detection thread responsible for scanning the shared memory for drone position conflicts.

- US362.2: A report generation thread is created to compile simulation results and respond to collision events.

- US362.3: Any additional thread that you deem appropriate for any of the required functionalities.

- US362.4: Threads are managed using mutexes and condition variables for internal synchronization.

**Dependencies/References:**

- There is a dependency on US361 - relies on the simulation system initialization of simulation environment and shared memory. 

- There is a reference on US363 - the real-time notification of collisions via condition variables.

- There is a reference on US365 - for the simulation report.


## 3. Analysis

This US requires concurrent execution of tasks that are traditionally sequential. Proper thread design enables:

- Continuous background collision monitoring.

- Non-blocking report compilation during simulation execution.

- Responsive coordination with child drone processes and environment threads.

Ensure thread-safe access to shared memory using mutexes and manage inter-thread communication with condition variables.

The system must coordinate multiple specialized threads within the parent process:

- **Collision Detection Thread:** Monitors shared memory for drone positions, detects proximity warnings and hard collisions, removes collided drones, and triggers early aborts if needed.
- **Report Generation Thread:** Compiles real-time event logs, responds to collision events, and generates comprehensive reports.
- **Synchronization Thread:** Coordinates time step progression, ensures thread-safe data access, manages thread health, and handles clean shutdowns.
- **Thread Synchronization:** Uses mutexes and condition variables for safe, efficient inter-thread communication and data consistency.

## 4. Design

### 4.1. Realization

*Shared Memory Architecture:*

- Central `SharedSimulationData` structure holds simulation state, drone positions, event records, and thread coordination flags.
- Managed in `shared_memory.c` with functions for creation, initialization, and cleanup.
- Provides thread-safe, centralized access for all simulation components.

*Parent Process (Main Controller):*

- Initializes hybrid environment using `initialize_hybrid_environment`.
- Creates dedicated threads for core simulation tasks:
  - `collision_detection_thread_func`: Continuously scans for drone collisions and proximity warnings, records events, and signals other threads.
  - `synchronization_thread_func`: Coordinates time step progression, ensures thread health, and manages clean shutdown.
  - `report_coordination_thread_func`: Monitors collision events, compiles real-time statistics, and generates comprehensive reports.
- Orchestrates simulation execution through `run_hybrid_time_steps`.

*Child Processes (Drone Simulation):*

- Each drone is simulated as a separate process, created via `fork_all_drones`.
- Execute `hybrid_child_process_routine` for drone-specific behavior (updated positions and report status).
- Communicates with the parent process through shared memory and semaphores.

*Synchronization Mechanisms:*

- Mutexes: Thread-safe access to shared data structures, ensure thread-safe access to shared memory and critical data.
- Semaphores: Process coordination and signaling, Coordinate actions between parent and child processes, such as time step advancement and reporting.
- Condition Variables: Event-driven thread communication, enable efficient inter-thread signaling for events like collisions and time step changes.

### 4.2. Thread Architecture

```c
typedef struct {
    // Thread management
    pthread_t collision_detection_thread;
    pthread_t report_coordination_thread;
    pthread_t synchronization_thread;
    bool threads_active;
    
    // Shared memory coordination
    SharedSimulationData* shared_data;
    
    // Thread synchronization primitives
    pthread_mutex_t collision_mutex;
    pthread_mutex_t report_mutex;
    pthread_mutex_t simulation_mutex;
    pthread_cond_t collision_event_cond;
    pthread_cond_t time_step_cond;
} ThreadingEnvironment;
```

### 4.3. Applied Patterns

- N/A

### 4.4. Acceptance Tests

- N/A

## 5. Implementation

- Language: C
- Mechanisms used: pthread_create(), pthread_mutex_lock(), pthread_cond_wait(), pthread_cond_signal(), sem_wait(), sem_post(), shared memory operations.

**Source files:**

- hybrid_simulation.c: Core threading implementation with specialized thread functions.
- hybrid_simulation.h: Thread management structures and function declarations.
- shared_memory.c: Thread-safe shared memory operations and synchronization primitives.
- shared_memory.h: Data structures for inter-thread communication and shared state.
- main.c: Thread initialization, simulation control and coordination logic.

**Key Thread Functions:**

- `collision_detection_thread_func()`: Real-time collision monitoring with event recording
- `report_generation_thread_func()`: Comprehensive report compilation and event response
- `synchronization_thread_func()`: Time step and thread coordination
- `generate_comprehensive_report()`: Final report generation with detailed statistics

**Thread Synchronization Components:**

- `pthread_mutex_t collision_mutex`: Thread-safe collision detection operations
- `pthread_mutex_t report_mutex`: Thread-safe report generation operations
- `pthread_cond_t collision_event_cond`: Inter-thread collision event signaling
- `pthread_cond_t time_step_cond`: Time step coordination between threads


## 6. Integration/Demonstration

- Integrates with CSV parsing from `csv_parser.c` for drone schedule data.
- Uses utility functions from `utils.c` for distance calculations.
- Generates reports via `reporting.c`.
- Implements threaded simulation control in `hybrid_simulation.c` and `shared_memory.c`.

**Demonstration Plan:**

- Compile the enhanced system:
    - `make clean`
    - `make`
- Test collision detection threading:
    - Run: `./simulation big_colision.csv`
    - Observe `[COLLISION THREAD]` messages for real-time collision scanning, immediate event recording, drone removal, and thread coordination.
- Test report generation threading:
    - Run: `./simulation drones.csv`
    - Observe `[REPORT THREAD]` messages for real-time event processing, immediate collision response, periodic status, and final report in `simulation_report.txt`.
- Test synchronization threading:
    - Run: `./simulation warnings.csv`
    - Observe `[SYNC THREAD]` messages for time step coordination, thread health monitoring, and coordinated shutdown.
- Observe concurrent thread behavior:
    - Multiple threads operate simultaneously without blocking.
    - Thread-safe access to shared memory and data structures.
    - Proper inter-thread communication via condition variables.
    - Clean thread termination and resource cleanup.

## 7. Observations

- N/A
