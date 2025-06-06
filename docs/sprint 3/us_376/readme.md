# US376 - Show Testing

## 1. Context

This is the first implementation of the functionality defined in US376. It is introduced in Sprint 3 to allow Drone Tech users to initiate the testing of a complete drone show in the Show Simulator. This is a crucial step to verify the safety and coordination of a show before deployment, particularly regarding collisions and proper figure execution.

### 1.1 List of issues

Analysis: Identify how shows are selected from the Backoffice Server, and determine how to initiate a simulation for the selected show.

Design: Design a user interface to browse and select available shows. Define the interaction between the Backoffice Server and Show Simulator.

Implement: Develop logic for show selection, data transfer, and initialization of simulation in the simulator environment.

Test: Test that a valid show can be selected and launched for simulation, and validate that errors (e.g., invalid configuration, missing files) are handled gracefully.


## 2. Requirements

**US 376** As a Drone Tech, I want to select a show to be tested in the Show Simulator, among any of those available at the Backoffice Server.

**Acceptance Criteria:**

- US376.1: The system must retrieve and list all testable shows from the Backoffice Server.

- US376.2: The Drone Tech must be able to select one show for testing from the available list.

- US376.3: The selected show’s configuration and drone programs must be loaded into the Show Simulator.

- US376.4:  The simulation must start upon confirmation and reflect all figures, timings, and drone mappings.

**Dependencies/References:**

- There is a dependency on US317 - show proposals must be marked as accepted.

- There is a dependency on US344 - drone code must already be generated.

- There is a reference on US378 - remote Drones connect to Show Simulator after test is started.


## 3. Analysis

To support show testing, the simulator must access previously accepted show proposals, including all associated figures and generated drone programs. Only shows marked as “Accepted” and with completed simulation code generation are eligible for testing.

Entities involved:

- ShowProposal

- DroneProgram

- ScheduledShow

- SimulatorInterface

## 4. Design

### 4.1. Realization

The ShowTestLauncher is the main class for this functionality. It performs the following:
 
- Connects to the Backoffice Server using a REST client.

- Retrieves a list of shows with status “Accepted” and with generated drone programs.

- Displays available shows to the user (in CLI or GUI).

- Upon selection, bundles the show’s configuration and launches the simulation through ShowSimulatorInterface.

### 4.3. Applied Patterns

- N/A ??


### 4.4. Acceptance Tests

- N/A ??


## 5. Implementation


Main components:

- ShowProposal
    - Holds show configuration, figures, and mappings.
  
- DroneProgram
    - Contains the pre-generated program for each drone in the show.
  
- ShowTestLauncherUI
    - UI class to browse and select shows.

- ShowSimulatorInterface
    - Interface to the simulation backend.
  
- ShowRepositoryClient
    - Connects to the server to retrieve testable shows.
  
## 6. Integration/Demonstration

Integration Points:
- The ShowTestLauncherUI allows the Drone Tech to browse available shows retrieved from the Backoffice Server.

- The ShowRepositoryClient connects to the Backoffice via REST API to fetch accepted show proposals that are ready for testing.

- The ShowSimulatorInterface receives the selected show and launches the test in the local or distributed simulator environment.

- The DroneProgramRepository provides access to the generated drone code files associated with the selected show figures.

Demonstration Instructions:

- Start the Backoffice Server and ensure testable shows are available.

- Launch the ShowTestLauncher.

- View the list of accepted shows with simulation-ready drone programs.

- Select a show from the list.

- Confirm that the simulator initializes with the correct show and starts the simulation.

- Observe drone activity and verify synchronization across figures and drones.


## 7. Observations

- N/A



