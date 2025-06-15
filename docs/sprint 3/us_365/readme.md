# US365 - Generate and Store Final Simulation Report

## 1. Context

This user story completes the simulation framework by implementing **final reporting capabilities** that consolidate and persist simulation outcomes. Building on the real-time reporting and event tracking system from US361 through US364, this story enables the **report generation thread** to synthesize all collected data into a comprehensive post-simulation report.

The final report provides **drone technicians** with clear, actionable insight into each simulation run by summarizing drone statuses, detailing collision/warning events, and confirming validation results. The report is output both to the **console** and to a **persistent file** (`simulation_report.txt`) for archival and review purposes.

### 1.1 List of Issues

* **Analysis**: Identify all data sources needed for report aggregation.
* **Design**: Define the report layout, structure, and output mechanisms.
* **Implementation**: Ensure thread-safe aggregation and real-time updates.
* **Testing**: Validate consistency across simulation types and data integrity.

## 2. Requirements

**US365** As a Drone Tech, I want a comprehensive report that details the simulation outcomes — including drone execution statuses, collision events (with timestamps and positions), and overall validation results — so that I can assess the safety and performance of the figure post-simulation.

### Acceptance Criteria

* **US365.1**: The report generation thread aggregates simulation data from shared memory at simulation end.
* **US365.2**: The report includes drone statuses, total drones, and detailed event logs (timestamped and positional).
* **US365.3**: A clear PASS/FAIL/ABORTED validation status is included in the output.
* **US365.4**: The final report is saved to a file in a structured format for reference.

### Dependencies / References

* Depends on shared memory system from US361.
* Extends reporting thread logic from US362 and US363.
* Coordinates with data synchronization logic introduced in US364.

## 3. Analysis

The report generation functionality must:

* **Aggregate Real-Time Data**: Accumulate data during and after simulation using the report thread.
* **Consolidate Multiple Data Types**: Merge event records, drone statuses, timing information, and abort flags.
* **Support Multiple Formats**: Output report to both console and `simulation_report.txt`.
* **Ensure Data Integrity**: Use mutexes for thread-safe access to shared data structures.
* **Handle All Simulation Outcomes**: Clean runs, warnings, hard collisions, and aborts.

Key concerns:

* Avoid race conditions during final report generation.
* Ensure all events are captured, including those just before simulation ends.
* Maintain readable, informative formatting for both stakeholders and testers.

## 4. Design

### 4.1 Realization

**Report Generation Thread**:

* Listens for event notifications during simulation (via `collision_event_cond`).
* At simulation end, calls `generate_comprehensive_report()` to aggregate and format all data.
* Delegates persistent output to `generate_report_file()`.

**Data Sources**:

* `EventRecord` array for all proximity warnings and hard collisions.
* `warning_flags` and `hard_collision_flags` arrays for per-drone statuses.
* Abort/termination flags from `SharedSimulationData`.

**Report Output**:

* **Console Summary**: Real-time formatted status output for simulation monitoring.
* **File Report**: Persistent `.txt` report capturing all events and validation outcome.

## 5. Implementation

Language: **C**

Mechanisms used:

* **Thread Synchronization**:

  * `pthread_mutex_lock()` / `pthread_mutex_unlock()` for shared memory protection
  * `pthread_cond_timedwait()` for real-time collision event handling

* **File I/O**:

  * `fopen()`, `fprintf()`, `fclose()` for generating `simulation_report.txt`

* **Report Functions**:

  * `report_generation_thread_func()`
  * `generate_comprehensive_report()`
  * `generate_report_file()`

## 6. Integration / Demonstration

### Key Code Locations

**Event Aggregation and Final Report Trigger**:
`report_generation_thread_func()`

```c
printf("[REPORT THREAD] Generating final report\n");
generate_comprehensive_report(data);
```

**Console Report Generation**:
`generate_comprehensive_report()`

```c
printf("Hard Collisions: %d\n", *data->collision_count);
printf("Proximity Warnings: %d\n", proximity_warnings);
printf("Drone Status Summary:\n");
...
```

**File Report Writing**:
`generate_report_file()` 

```c
fprintf(report_file, "TIME %d: HARD COLLISION between Drone %d and %d...\n");
...
fprintf(report_file, "Simulation %s\n", simulation_failed ? "FAIL" : "PASS");
```

**Run Instructions**:

```bash
make
./simulation files/big_colision.csv
```

**Console Output Example**:

```console
=== COMPREHENSIVE SIMULATION REPORT ===
Total Events Recorded: 3
Hard Collisions: 1
Proximity Warnings: 2

Drone Status Summary:
- Drone 0: CLEAN
- Drone 1: COLLIDED
- Drone 2: PROXIMITY WARNINGS
...

Simulation Status: FAIL
=== END REPORT ===
```

**Generated File: `simulation_report.txt`**:

```
Simulation Report
Total Drones: 15
Hard Collision Events: 1
Proximity Warning Events: 2

Event Details:
TIME 2: HARD COLLISION between Drone 1 and 3 at ...
TIME 1: WARNING between Drone 2 and 4 at ...
...

Simulation FAIL
```

## 7. Observations

- N/A