# US263 - Detect Drone Collisions in Real-Time

## 1. Context

As a simulation system, I want to continuously monitor drone positions for overlaps so that I can identify and report collisions.

## 2. Requirements

**Acceptance Criteria:**

- US263.1 The system must detect when two or more drones occupy the same position at the same time.
- US263.2 Upon detecting a collision, the system should log the event and notify the involved drones via signals.
- US263.3 Each drone must handle the received signal and notify the system user with a message.
- US263.4 When a drone receives a `SIGUSR1` (collision detected), it should block other signals while handling it.
- US263.5 The system should allow early termination if collisions exceed a predefined threshold by sending termination signals to drones.

**Dependencies/References:**

- Relies on US262 for capturing and processing drone movements.
- Relies on US264 for synchronizing drone execution with a time step.
- Supports US265 for generating simulation reports.

## 3. Analysis

- The system must continuously monitor drone positions and detect overlaps.
- A signal-based mechanism will be used to notify drones of collisions.
- Drones must handle signals in a thread-safe manner, ensuring no other signals interfere during collision handling.
- A threshold mechanism will be implemented to terminate the simulation early if collisions exceed a predefined limit.

## 4. Design

### 4.1. Realization

*Main Process:*

- Continuously monitors the 3D time-indexed matrix (from US262) for overlapping positions.
- Logs collision events and sends `SIGUSR1` signals to the involved drones.
- Tracks the number of collisions and terminates the simulation early if the threshold is exceeded.

*Drone Process:*

- Receives `SIGUSR1` signals and blocks other signals while handling the collision.
- Notifies the system user with a message upon handling the signal.

*Collision Detection Mechanism:*

- Uses the 3D time-indexed matrix to identify overlapping positions.
- Implements a logging mechanism to record collision events.
- Sends termination signals to all drones if the collision threshold is exceeded.

### 4.2. Acceptance Tests



## 5. Implementation

- **Language:** C
- **Mechanisms used:** `fork()`, `pipe()`, `select()`, signal handling, custom data structures.

**Artifacts:**

- `collision_monitor.c`: Handles real-time monitoring of drone positions and collision detection.
- `drone_signal_handler.c`: Implements signal handling for drones to process collision notifications.

## 6. Integration/Demonstration

- This module integrates directly with US262’s simulation system.

- The test program should include:

  - A shell script (`run_collision_detection.sh`) to compile and run the collision detection system.
  - Sample drone movement scripts as input.

- Demonstration includes running the simulation, observing real-time collision detection, and verifying signal-based notifications and logging.

## 7. Observations

- N/A