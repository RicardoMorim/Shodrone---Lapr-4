# US261 - Initialize simulation for a figure

## 1. Context

This user story is the foundation for the entire simulation system and represents the starting point of the drone simulation system, which allows testing a drone figure before it is added to the figure library. The goal is to ensure the simulation runs correctly and provides the base structure to process drone movements and detect collisions.
This task is being assigned for the first time.

### 1.1 List of issues

Analysis: Understand what is required to start the simulation process and launch drone simulations in parallel.

Design: Plan how to manage processes and communication using pipes and signals in C.

Implement: Use fork() to spawn one process per drone and implement inter-process communication using pipes.

Test: Run initial simulations to verify process creation, message flow, and basic system setup.

## 2. Requirements

**US 261** As a system user, I want to start a simulation process for a figure so that I can check for collisions before approving it.

**Acceptance Criteria:**

- US261.1: This component must be implemented in C and must utilize processes, pipes, and signals.

- US261.2: The system should fork a new process for each drone in the figure.

- US261.3: Each drone process should execute its designated movement script.

- US261.4: Pipes should facilitate communication between the main process and each drone process.

- US261.5: The main process should track drone positions over time using an appropriate data structure.


**Dependencies/References:**

- There are references on US262,US263,US264,US265 - they rely on the simulation system initialization.


## 3. Analysis

The simulation must be initiated by a user action, triggering the main process to:

- Read the figure’s configuration (number of drones, movement scripts).

- Fork a new process per drone, with each executing its own movement logic.

- Establish a communication mechanism (pipes) to receive position updates.

- Begin a loop in the main process to manage simulation flow and gather data.

## 4. Design

### 4.1. Realization

*Main Process:*

- Initializes the simulation environment.

- Creates a pipe for each drone.

- Forks a process per drone and launches the appropriate script.

- Collects messages from each drone via its pipe.

*Drone Process:*

- Run movement logic and periodically send position updates to the main process.

*Data Flow:*

- Pipes connect each drone process to the main controller.

- The main process stores or forwards data for further analysis (to be implemented in US262+).

### 4.3. Applied Patterns

- N/A

### 4.4. Acceptance Tests

*Test 1:* Confirm simulation creates the correct number of child processes.

*Refers to Acceptance Criteria:* US261.2

*Test 2:* Validate that each drone sends data through its pipe.

*Refers to Acceptance Criteria:* US261.3, US261.4

*Test 3:* Ensure the main process receives and logs data from all drones.

*Refers to Acceptance Criteria:* US261.5

**(Note: The tests must be for a large number of drones that process normal flows, collisions and process termination)**


## 5. Implementation

- Language: C
- Mechanisms used: fork(), pipe(), execl(), signal(), and custom data structures

Source files:

- main_simulation.c: Launches the simulation, creates pipes, forks drone processes

- drone_runner.c: Represents drone logic and sends position updates

- pipe_util.c: Helper for managing pipes and data reading

## 6. Integration/Demonstration

- To test this functionality:

    - Compile using provided Makefile.

    - Prepare mock drone movement scripts or functions.

    - Run ./simulate_figure <figure_config_file> to start the simulation.

    - Observe output (stdout/log) showing:

        - Each drone being created

        - Messages being received by the main process

- The simulation system sets up the core runtime environment needed for US262–US265.

## 7. Observations

- N/A



