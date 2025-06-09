# US378 - Running test

## 1. Context

This user story is introduced in Sprint 3 and is the first implementation of this functionality. It allows a Drone Tech to connect a Remote Drone (executing on a different node in a network) to the Show Simulator. This is essential to support distributed testing of drone shows, particularly useful when testing with a large number of drones that exceed the capacity of a single local machine.

### 1.1 List of issues

Analysis: Understand the communication mechanism between the simulator and remote drone processes, and define protocols for initialization, state updates, and termination.

Design: Design network communication APIs or protocols between the Show Simulator and Remote Drone nodes. Define message formats and authentication requirements.

Implement: Develop networking components in the simulator to receive remote connections and in the drone client to establish the connection and follow simulation commands.

Test: Simulate local and remote test environments. Validate connection handling, position synchronization, error recovery, and correct simulation execution on both ends.



## 2. Requirements

**US 378** As a Drone Tech, I want to connect a Remote Drone running at a remote network node to the Show Simulator.

**Acceptance Criteria:**

- US378.1: The simulator must accept connections from remote drones over the network.

- US378.2: A Remote Drone process must identify itself and subscribe to a specific show instance.

- US378.3: The simulator must synchronize each remote drone’s simulation step with the local simulation loop.

- US378.4: The system must detect and handle dropped connections gracefully.

**Dependencies/References:**

- There is a dependency on US376 - which launches the show simulation to which the remote drone will connect.

- There is a reference of US261-US265 - simulation framework must support position updates and inter-process communication.

- There is a reference of US364 -  time step synchronization mechanisms may be reused.



## 3. Analysis

The remote drone component must run independently on another machine and connect to the central simulator via a defined network protocol. This protocol must support:

- Initial handshake and show identification.

-  Receiving movement commands or parameters.

-   Sending periodic position updates to the simulator.

-   Receiving simulation synchronization messages (step-by-step ticks).

-   Handling shutdown or error signals.

TCP was selected for its reliability and built-in connection handling, which simplifies step synchronization and fault tolerance.

## 4. Design

### 4.1. Realization

-



### 4.3. Applied Patterns

- N/A


### 4.4. Acceptance Tests

- N/A


## 5. Implementation

- 




## 6. Integration/Demonstration

-




## 7. Observations


- N/A





