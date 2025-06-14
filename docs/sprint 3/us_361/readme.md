# US361 - Implement a hybrid simulation system with shared memory and multi-threading

## 1. Context

This user story establishes the foundation for a comprehensive drone simulation system that combines shared memory for inter-process communication with multi-threading for concurrent operations. The system validates drone flight safety by modeling drone behavior in a 3D environment, tracking positions, detecting collisions, and generating comprehensive reports.

The hybrid approach leverages both process-based parallelism (separate drone processes) and thread-based concurrency (within the parent process) to create a scalable and efficient simulation architecture.

### 1.1 List of issues

- **Analysis:** Define the hybrid architecture combining shared memory IPC with multi-threading, establishing the simulation data structures and synchronization primitives.
- **Design:** Specify the shared memory layout, thread responsibilities, process communication protocols, and event handling mechanisms.
- **Implement:** Create the hybrid simulation environment, shared memory management, multi-threaded parent process, and child drone processes.
- **Test:** Validate the system with various collision scenarios, ensuring proper synchronization and data consistency across processes and threads.

## 2. Requirements

**US361** As a Drone Tech, I want to start the simulation with a multi-threaded parent process and multiple child drone processes communicating through a shared memory area, so that the system efficiently coordinates simulation data across processes.

**Acceptance Criteria:**

- US361.1: The parent process spawns dedicated threads for its functionalities.
- US361.2: Each drone is launched as an independent process.
- US361.3: A shared memory segment is allocated and properly initialized for inter-process communication.
- US361.4: Drone processes are configured to use semaphores for synchronization.
- US361.5: This component must be implemented in C and must utilize threads, mutexes, condition variables, and signals.

**Dependencies/References:**

- Builds upon the CSV parsing and basic simulation logic from previous iterations.
- Serves as the foundation for US362 (dedicated threads) and US363 (real-time notifications).
- Integrates with US365 for comprehensive simulation reporting.

## 3. Analysis

This US requires a sophisticated architecture that combines:

- Shared Memory IPC: For efficient data sharing between parent and child processes.
- Multi-threading: For concurrent operations within the parent process.
- Process Management: For individual drone simulation processes.
- Synchronization: Using various primitives to coordinate between processes and threads.

The system must handle:

- Real-time position updates from multiple drone processes.
- Concurrent collision detection across all active drones.
- Event-driven simulation control (abort conditions, early termination).
- Thread-safe access to shared simulation data.

## 4. Design

### 4.1 Realization

*Shared Memory Architecture:*

- Central `SharedSimulationData` structure containing simulation state, drone positions, collision flags, and event records.
- Managed through `shared_memory.c` with functions for creation, initialization, and cleanup.
- Supports dynamic arrays for drone data and event storage within shared memory.

*Parent Process (Main Controller):*

- Initializes hybrid environment via `initialize_hybrid_environment`.
- Creates multiple dedicated threads:
- `collision_detection_thread_func`: Monitors drone positions for conflicts.
- `synchronization_thread_func`: Coordinates simulation timing.
- `report_coordination_thread_func`: Manages event logging and reporting.
- Orchestrates simulation through `run_hybrid_time_steps`.

*Child Processes (Drone Simulation):*

- Individual processes created for each drone via `fork_all_drones`.
- Execute `hybrid_child_process_routine` for drone-specific behavior.
- Communicate through shared memory and respond to semaphore signals.

*Synchronization Mechanisms:*

- Mutexes: Thread-safe access to shared data structures.
- Semaphores: Process coordination and signaling.
- Condition Variables: Event-driven thread communication.

### 4.3 Applied Patterns

- N/A
### 4.4 Acceptance Tests

- N/A

## 5. Implementation

- **Language:** C
- **Mechanisms used:**
  - `shmget()`/`shmat()` for shared memory management.
  - `pthread_create()`, `pthread_mutex_t`, `pthread_cond_t` for threading.
  - `sem_init()`, `sem_wait()`, `sem_post()` for process synchronization.
  - `fork()`, `waitpid()` for process management.

**Artifacts:**

- `hybrid_simulation.c/.h`: Core hybrid simulation implementation.
- `shared_memory.c/.h`: Shared memory management utilities.
- `process_manager.c/.h`: Child process creation and management.
- `drone_logic.c/.h`: Individual drone process behavior.
- `simulation_loop.c/.h`: Time step coordination and collision detection.
- `main.c`: Entry point and simulation orchestration.

## 6. Integration/Demonstration

- Integrates with CSV parsing from `csv_parser.c` for drone schedule data.
- Uses utility functions from `utils.c` for distance calculations.
- Generates reports via `reporting.c`.

**Demonstration Plan:**

- Compile the system using the provided `Makefile`.
- Run simulation with test data: `./simulation <file.csv>`.
- Observe real-time collision detection and warnings in console output.
- Review generated `simulation_report.txt` for comprehensive results.
- Execute test suite: `test_simulation` for validation.

## 7. Observations

- N/A