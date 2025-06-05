# US362 - Implement function-specific threads in the parent process

## 1. Context

This user story is part of the simulation system designed to validate drone figure safety by modeling drone behavior in a 3D environment. Building upon the simulation architecture introduced in US361, this story introduces concurrency within the parent simulation controller by segregating core responsibilities into dedicated threads.

It ensures that simulation functionalities such as collision detection and report generation are handled concurrently, enhancing scalability and responsiveness for large-scale drone shows.

### 1.1 List of issues

Analysis: Define what responsibilities must run concurrently and how they share access to simulation data.

Design: Specify threading architecture, responsibilities of each thread, and synchronization mechanisms (mutexes, condition variables).

Implement: Create separate threads in the parent process for collision detection, report generation, and potentially other roles.

Test: Simulate multiple drones with interactions to test concurrency behavior, shared memory access, and responsiveness of report updates.

## 2. Requirements

**US 362** As a simulation controller, I want the parent process to have at least two dedicated threads (one for collision detection, one for report generation, …), so that each functionality operates concurrently and independently.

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

## 4. Design

### 4.1. Realization

*Main Process:*

- Initializes shared memory and semaphores.

- Launches drone child processes.

- Creates multiple threads, each handling a specific task:
 
  - Collision Detection Thread: Continuously scans shared memory for overlapping drone positions.
  - Report Generation Thread: Collects simulation data, responds to collision notifications, and generates reports.
  - (Optional) Additional threads may be added for step synchronization or logging.

*Thread Communication & Synchronization:*

- Mutexes ensure safe concurrent access to shared memory.
- Condition Variables are used to signal events between threads, such as collision detection triggering report updates.

*Data Struture:*

- A 3D matrix indexed by time

- Sends structured position updates at each timestep.

### 4.3. Applied Patterns

- N/A

### 4.4. Acceptance Tests

- N/A

## 5. Implementation

- Language: C
- Mechanisms used: pthread_create(), pthread_mutex_t, pthread_cond_t, shared memory via shmget()/shmat(), synchronization via semaphores.

Artifacts:

- sim_controller.c: Initializes parent process and threads.

- collision_detector.c: Implements collision detection logic.

- report_thread.c: Handles report compilation and event logging.


## 6. Integration/Demonstration

- Integrates with shared memory setup.

- Demonstration plan:

  - Simulate drones with collision-prone paths.

  - Run 'run_hybrid_simulation.sh' to start simulation.
  
  - Observe real-time logging by report thread.
  
  - Check final report file for collision records.

## 7. Observations

- N/A




