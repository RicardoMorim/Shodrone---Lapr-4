# US365 - Generate and store final simulation report

## 1. Context

This user story is part of the simulation system that validates drone figures and shows through real-time testing and analysis. US365 focuses on compiling the results of a simulation session — including drone execution statuses and any collision events — into a comprehensive report that can be reviewed for safety validation.

This US builds upon the shared memory and multithreaded architecture set in US361 and US362, and it is directly triggered by collision detection updates.

### 1.1 List of issues

Analysis: Identify the simulation data (e.g., drone status, collisions) to be collected and define how it should be structured in the report.

Design: Decide the format and fields for the simulation report and define how data is collected across threads.

Implement: Aggregate data from shared memory and other sources; write the report to a persistent file once the simulation ends.

Test: Simulate various scenarios (with/without collisions) and validate the completeness and accuracy of the report.

## 2. Requirements

**US 365** As a system user, I want a comprehensive report that details the simulation outcomes — including drone execution statuses, collision events (with timestamps and positions), and overall validation results — So that I can assess the safety and performance of the figure post - simulation.

**Acceptance Criteria:**

- US365.1: The report generation thread aggregates data from the shared memory once the simulation concludes

- US365.2: The report includes the total number of drones, individual execution statuses, and detailed collision events.

- US365.3: The final validation result (pass/fail) is clearly indicated.

- US365.4: The complete report is saved to a file for future reference.

**Dependencies/References:**

- There is a dependency on US362 - provides the report generation thread.

- There is a dependency on US363 - triggers updates via condition variables on collision events.

## 3. Analysis

The system must compile simulation data into a structured, persistent file once all drone processes have terminated. The report serves as the final validation tool and must include complete metadata on the simulation session.

The report thread must remain synchronized with collision detection and drone processes to ensure accurate, up-to-date information. Proper concurrency control is necessary to avoid data races or partial updates.

## 4. Design

### 4.1. Realization

*Report Generation Thread:*

- Waits for simulation completion signal and monitors condition variables for collision events.

- Collects:
 
  - Total number of drones;
  - Execution status of each drone;
  - Timestamped collision logs;
  - Overall validation result (pass/fail)

- Writes report in structured text or JSON format to a file

*Shared Memory/Data Sources:*

- Drones final positions and statuses.
- Collision records updated by the collision detection thread.
- Optionally, environmental influence data.

*Synchronization:*

- Uses mutexes for shared data protection.

- Uses condition variables to wait for collision updates or simulation completion.

### 4.3. Applied Patterns

- N/A

### 4.4. Acceptance Tests

- N/A

## 5. Implementation

- Language: C
- Mechanisms used: pthread, fopen(), fprintf(), shared memory, condition variables, mutexes.

Artifacts:

- report_thread.c: Implements logic for gathering and writing simulation results.

- report_writer.h: Header for report format definitions.

- simulation_report.txt: Output file (or JSON if structured logging is implemented).


## 6. Integration/Demonstration

- Integrates directly with the threads initialized.

- Demonstration steps:

  - Run the full simulation.

  - Observe the creation and content of the simulation report file.
  
  - Verify consistency with drone behavior and collision logs.


## 7. Observations

- N/A




