# US363 - Notify Report Thread via Condition Variables Upon Collision

## 1. Context

This user story enhances the responsiveness of the simulation system by implementing a real-time notification mechanism between the **collision detection** and **report generation** threads. It builds upon the multi-threaded parent process architecture established in US361 and US362, introducing **condition variables** to enable **event-driven communication** when a collision is detected.

The collision detection thread acts as the **producer** of collision events, while the report generation thread is the **consumer**. Condition variables and mutexes ensure **thread-safe**, efficient, and immediate processing of collision events — enabling real-time logging and a more accurate final simulation report.

### 1.1 List of Issues

* **Analysis:** Define the inter-thread signaling strategy for real-time notification of collisions.
* **Design:** Establish the condition variable-based notification system and mutex protection.
* **Implement:** Connect the collision detection and report threads with event queuing and safe communication.
* **Test:** Validate responsiveness, data consistency, and proper notification of all collision events.

## 2. Requirements

**US363** As a PO, I want the simulation system’s collision detection thread to notify the report generation thread through condition variables when a collision occurs, so that the report is updated in real time with accurate collision information.

### Acceptance Criteria

* **US363.1**: The collision detection thread monitors the shared memory for overlapping drone positions.
* **US363.2**: Upon detecting a collision, it signals the report generation thread using condition variables.
* **US363.3**: The report generation thread waits on the condition variable and processes/logs the collision event immediately.
* **US363.4**: Mutexes are used to ensure thread-safe notification and event handling.

### Dependencies / References

* Relies on US361 (hybrid simulation infrastructure) and US362 (thread structure).
* Integrates with the reporting functionality implemented in US365.


## 3. Analysis

This implementation requires:

* **Real-Time Collision Awareness**: Immediate reporting of collisions (hard or proximity).
* **Thread-safe Communication**: Shared data accessed by multiple threads must be protected.
* **Producer-Consumer Model**: Collision detection produces events, reporting consumes them.
* **Robustness under Load**: Must function correctly even under high collision frequencies.

Challenges addressed:

* Ensuring condition variables only trigger when meaningful events occur.
* Preventing missed signals or duplicate processing via event counters.
* Avoiding deadlocks through disciplined mutex use.

## 4. Design

### 4.1 Realization

**Collision Detection Thread** (Producer):

* Scans shared memory for position conflicts.
* On detecting collisions:

  * Records event to the shared event array.
  * Increments the global event count.
  * Signals `collision_event_cond` using mutex-protected `pthread_cond_signal()`.

**Report Generation Thread** (Consumer):

* Waits on `collision_event_cond` using `pthread_cond_timedwait()`.
* When signaled:

  * Checks for new events (via counter comparison).
  * Logs and records each unprocessed collision.
  * Updates internal count of processed events.

**Synchronization Primitives Used:**

* `collision_event_cond`: Condition variable for event notification.
* `report_mutex`, `collision_mutex`: Protect shared structures from concurrent writes.
* `events_count`, `processed_event_count`: Track new vs. handled events.

### 4.3. Applied Patterns

- N/A

### 4.4. Acceptance Tests

- N/A
## 5. Implementation

Language: C

Mechanisms used: 

* **Thread Synchronization**:

  * `pthread_cond_signal()`, `pthread_cond_timedwait()`
  * `pthread_mutex_lock()` / `unlock()` on shared memory sections
* **Real-time Logging**:

  * Event structures stored in shared memory
  * Logging functions from `reporting.c`
* **Thread Functions**:

  * `collision_detection_thread_func`
  * `report_generation_thread_func`

## 6. Integration / Demonstration

### Key Code Locations

* **Event Notification**: `hybrid_simulation.c`, lines 268–273

```c
pthread_mutex_lock(&shared_data->report_mutex);
pthread_cond_signal(&shared_data->collision_event_cond);
pthread_mutex_unlock(&shared_data->report_mutex);
```

* **Condition Wait and Event Processing**: `report_generation_thread_func`, lines 111–156

```c
pthread_mutex_lock(&shared_data->report_mutex);
pthread_cond_timedwait(&shared_data->collision_event_cond, &shared_data->report_mutex, &timeout);
process_new_events();
pthread_mutex_unlock(&shared_data->report_mutex);
```

* **Shared Data Structures**: `shared_memory.h/.c`

---

* Launch simulation: `./simulation <file_name.csv>`
* Observe console output example:

```console
[COLLISION THREAD] Notifying report thread of hard collision
[REPORT THREAD] Processing 1 new collision event(s)
[REPORT THREAD] HARD COLLISION logged: Drones 3 & 4 at time 12
```

* Final report available in: `simulation_report.txt`

### Testing

* Compile and run: `make`
* Test suite: `./simulation <file_name.csv>`

## 7. Observations

- N/A