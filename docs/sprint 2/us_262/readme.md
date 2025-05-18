# US262 - Capture and process drone movements

## 1. Context

This user story aims to implement a drone show simulation system to ensure the safety and viability of drone figures before deployment. This is the first time this functionality is being developed and is a core component in simulating drone movement within a 3D environment.
This US supports and extends the simulation system initiated in US261, forming a crucial building block for US263


### 1.1 List of issues

Analysis: Determine how drone processes will communicate and how positions will be stored efficiently.

Design: Define how the system will format and store drone positions using a time-indexed 3D matrix.

Implement: Build inter-process communication using pipes and log position updates in the main process.

Test: Run test simulations to verify data flow, matrix storage, and communication correctness.

## 2. Requirements

**US 262** As a simulation process, I want to receive movement commands from drone scripts
So that I can track drone positions over time.

**Acceptance Criteria:**

- US262.1: Each drone process must send position updates to the main process via a pipe.

- US262.2: The main process should maintain a time-indexed 3D matrix to track drone positions.

- US262.3: The system must store past positions to anticipate and detect potential collisions.

**Dependencies/References:**

- There is a dependency on US261 - relies on the simulation system initialization. 

- There is a reference on US263 - requires the drones positions to detetct collisions.

- There is a reference on US265 - for the simulation report.


## 3. Analysis

The system simulates multiple drone processes sending positional data to a main controller.
Each process corresponds to a drone executing a script, and the simulation system must maintain spatial awareness over time.
So is very important time synchronization across processes and efficient memory structure for storing spatial and temporal data.


## 4. Design

### 4.1. Realization

*Main Process:*

- Initializes simulation environment and pipes.

- Spawns child processes for each drone.

- Listens to incoming position updates.

- Updates internal 3D time-indexed matrix.

*Drone Process:*

- Sends structured position updates at each timestep.

*Data Struture:*

- A 3D matrix indexed by time

- Sends structured position updates at each timestep.

### 4.3. Applied Patterns

- N/A

### 4.4. Acceptance Tests

*Test 1:* Validates that each drone process can send position data to the main process and it is logged in the correct time index.

*Refers to Acceptance Criteria:* US262.1, US262.2

*Test 2:* Confirms that historical position data is preserved and accessible for collision detection.

*Refers to Acceptance Criteria:* US262.3

**(Note: The tests must be for a large number of drones that process normal flows, collisions and process termination)**


## 5. Implementation

- Language: C
- Mechanisms used: fork(), pipe(), select(), custom data structures

Artifacts:

- main_simulator.c: handles process creation and position tracking.

- drone_sim.c: mocks drone process that sends movement commands.


## 6. Integration/Demonstration

- This module integrates directly with US261’s simulation starter.

- The test program should include:

  - A shell script (run_simulation.sh) to compile and run the simulation.

  - Sample drone movement scripts as input.

- Demonstration includes running the simulation and observing pipe-based communication and 3D matrix updates.

## 7. Observations

- N/A




