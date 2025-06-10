# US363 - Notify Report Thread via Condition Variables Upon Collision

## 1. Context

This user story builds upon the threading architecture introduced in **US362**. It focuses on enabling real-time communication between the collision detection thread and the report generation thread using condition variables. This ensures that collision events are logged and processed immediately, maintaining the accuracy and responsiveness of the simulation system.

## 2. Requirements

**US363**: As a PO, I want the simulation system collision detection thread to notify the report generation thread through condition variables when a collision occurs, so that the report is updated in real-time with accurate collision information.

**Acceptance Criteria:**

- **US363.1**: The collision detection thread monitors the shared memory for overlapping drone positions.
- **US363.2**: Upon detecting a collision, the thread signals the report generation thread using condition variables.
- **US363.3**: The report generation thread, waiting on the condition variable, immediately processes the collision event and logs it.
- **US363.4**: Proper mutex locking is used to ensure thread-safe notification.

**Dependencies/References:**

- **US362 - Implement function-specific threads in the parent process**: Introduces the threading architecture and shared memory setup.
- **US365 - Generate simulation report**: The report generation thread integrates with the simulation report system.

## 3. Analysis

This user story requires inter-thread communication and synchronization to ensure real-time responsiveness. 
The collision detection thread acts as a notifier, while the report generation thread acts as a listener. 
Proper use of mutexes and condition variables ensures thread-safe access to shared memory and event signaling.

## 4. Design

### 4.1. Realization

*Main Process:*

- Initializes shared memory and synchronization primitives (mutexes and condition variables).
- Creates the collision detection thread and the report generation thread.

*Thread Communication & Synchronization:*

- **Collision Detection Thread**:
  - Continuously scans shared memory for overlapping drone positions.
  - Signals the report generation thread upon detecting a collision.

- **Report Generation Thread**:
  - Waits on the condition variable for collision notifications.
  - Processes collision events and updates the simulation report.

*Data Structure:*

- Shared memory stores drone positions indexed by time.
- Condition variables signal collision events.

### 4.2. Applied Patterns

- N/A 

### 4.3. Acceptance Tests

- N/A

## 5. Implementation

- Language: C 
- Mechanisms Used: pthread_create(), pthread_mutex_t, pthread_cond_t, shared memory via shmget()/shmat(), synchronization via semaphores. 

Artifacts:

- collision_detector.c: Implements collision detection logic. 
- report_thread.c: Handles report compilation and event logging.

## 6. Integration/Demonstration
   
- Integrates with shared memory setup and simulation report system.
   
Demonstration Plan:

1. Simulate drones with collision-prone paths. 
2. Run run_hybrid_simulation.sh to start the simulation. 
3. Observe real-time logging by the report generation thread. 
4. Check the final report file for collision records.

## 7. Observations

- N/A