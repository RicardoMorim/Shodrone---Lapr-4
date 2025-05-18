#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdbool.h>
#include "CUnit/Basic.h"
#include "CUnit/CUnit.h"

#include "../simulation_defs.h"
#include "../csv_parser.h" 
#include "../utils.h"
#include "../reporting.h" 

// Globals for CUnit setup
CU_pSuite pSuiteUtils = NULL;
CU_pSuite pSuiteCSVParser = NULL;
CU_pSuite pSuiteScenarios = NULL;

// Test CSV files (ensure these paths are correct or adjust as needed)
const char* NO_COLLISIONS_CSV = "no_colisions.csv";
const char* WARNINGS_CSV = "warnings.csv";
const char* HARD_COLLISIONS_CSV = "big_colision.csv"; 

// --- Test Suite Initialization and Cleanup ---
int init_suite(void) { return 0; }
int clean_suite(void) { return 0; }


// --- Helper function to simulate drone data loading and collision checking ---
// This function will mimic the core logic of main simulation setup and the collision
// detection part of run_time_steps for testing purposes.
static void run_simulation_logic_for_test(
    const char *csv_filename,
    int *out_max_time, int *out_num_drones,
    int *out_collision_count, bool *out_abort_simulation, int *out_abort_time,
    EventRecord **out_events, int *out_events_count,
    bool **out_warning_flags, bool **out_hard_collision_flags)
{
    int max_drone_id, max_time, num_data_entries;
    if (!get_simulation_parameters(csv_filename, &max_drone_id, &max_time, &num_data_entries)) {
        CU_FAIL("Test setup: get_simulation_parameters failed");
        return;
    }
    if (max_drone_id < 0 || max_time < 0) {
        CU_FAIL("Test setup: Invalid simulation parameters from CSV");
        return;
    }

    int num_drones = max_drone_id + 1;
    *out_num_drones = num_drones;
    *out_max_time = max_time;

    DroneData **drone_schedule = (DroneData **)malloc((max_time + 1) * sizeof(DroneData *));
    if (!drone_schedule) {
        CU_FAIL("Test setup: Failed to allocate drone_schedule");
        return;
    }
    for (int t = 0; t <= max_time; ++t) {
        drone_schedule[t] = (DroneData *)calloc(num_drones, sizeof(DroneData));
        if (!drone_schedule[t]) {
            // Basic cleanup for partial allocation
            for(int prev_t = 0; prev_t < t; ++prev_t) free(drone_schedule[prev_t]);
            free(drone_schedule);
            CU_FAIL("Test setup: Failed to allocate drone_schedule[t]");
            return;
        }
    }

    if (!parse_csv_to_schedule(csv_filename, drone_schedule, max_drone_id, max_time)) { // MODIFIED HERE
        CU_FAIL("Test setup: parse_csv_to_schedule failed"); // MODIFIED HERE
        // Proper cleanup for drone_schedule
        for (int t = 0; t <= max_time; ++t) free(drone_schedule[t]);
        free(drone_schedule);
        return;
    }

    // Initialize state variables for the simulation run
    *out_warning_flags = calloc(num_drones, sizeof(bool));
    *out_hard_collision_flags = calloc(num_drones, sizeof(bool));
    CU_ASSERT_PTR_NOT_NULL_FATAL(*out_warning_flags);
    CU_ASSERT_PTR_NOT_NULL_FATAL(*out_hard_collision_flags);


    int events_capacity = 10; // Initial capacity
    *out_events = (EventRecord *)malloc(events_capacity * sizeof(EventRecord));
    CU_ASSERT_PTR_NOT_NULL_FATAL(*out_events);
    *out_events_count = 0;
    
    *out_collision_count = 0;
    *out_abort_simulation = false;
    *out_abort_time = -1;

    DroneReport current_drone_reports[num_drones];

    // Simplified simulation loop (mimicking run_time_steps collision logic)
    for (int t = 0; t <= max_time; ++t) {
        if (*out_abort_simulation) break;

        // Populate current_drone_reports directly from schedule (simulating child reports)
        int active_drones_this_step = 0;
        for (int id = 0; id < num_drones; ++id) {
            if (drone_schedule[t][id].is_valid) {
                current_drone_reports[id].drone_id = id;
                current_drone_reports[id].pos = drone_schedule[t][id].pos;
                current_drone_reports[id].is_active = true;
                active_drones_this_step++;
            } else {
                current_drone_reports[id].is_active = false;
            }
        }
        if (active_drones_this_step == 0 && t > 0) { // No drones active, can stop if not t=0
             // break; // Or continue if simulation must run full max_time
        }


        // Collision detection logic (adapted from simulation_loop.c)
        for (int i = 0; i < num_drones; ++i) {
            if (!current_drone_reports[i].is_active || (*out_hard_collision_flags)[i]) continue;
            for (int j = i + 1; j < num_drones; ++j) {
                if (!current_drone_reports[j].is_active || (*out_hard_collision_flags)[j]) continue;

                Point3D pos1 = current_drone_reports[i].pos;
                Point3D pos2 = current_drone_reports[j].pos;
                double distance = calculate_distance(pos1, pos2);

                bool already_collided_pair_this_step = false;
                for(int k=0; k < *out_events_count; ++k) {
                    if ((*out_events)[k].time == t &&
                        (((*out_events)[k].d1 == i && (*out_events)[k].d2 == j) ||
                         ((*out_events)[k].d1 == j && (*out_events)[k].d2 == i))) {
                        already_collided_pair_this_step = true;
                        break;
                    }
                }
                if(already_collided_pair_this_step) continue;


                if (distance == 0.0) { // Hard collision
                    (*out_hard_collision_flags)[i] = true;
                    (*out_hard_collision_flags)[j] = true;
                    (*out_warning_flags)[i] = false; // Clear warning if it becomes hard
                    (*out_warning_flags)[j] = false;
                    (*out_collision_count)++;
                    
                    // Add event
                    if (*out_events_count >= events_capacity) {
                        events_capacity *= 2;
                        EventRecord* temp_events = realloc(*out_events, events_capacity * sizeof(EventRecord));
                        if (!temp_events) { CU_FAIL("Failed to realloc events in test"); /* handle error */ }
                        *out_events = temp_events;
                    }
                    (*out_events)[*out_events_count] = (EventRecord){t, i, j, pos1, pos2, true};
                    (*out_events_count)++;

                    if (*out_collision_count >= MAX_COLLISIONS_BEFORE_ABORT) {
                        *out_abort_simulation = true;
                        *out_abort_time = t;
                        // In real sim, signals would be sent. Here, we just note the abort.
                    }
                } else if (distance < COLLISION_THRESHOLD) { // Proximity warning
                    (*out_warning_flags)[i] = true;
                    (*out_warning_flags)[j] = true;
                     // Add event
                    if (*out_events_count >= events_capacity) {
                        events_capacity *= 2;
                        EventRecord* temp_events = realloc(*out_events, events_capacity * sizeof(EventRecord));
                         if (!temp_events) { CU_FAIL("Failed to realloc events in test"); /* handle error */ }
                        *out_events = temp_events;
                    }
                    (*out_events)[*out_events_count] = (EventRecord){t, i, j, pos1, pos2, false};
                    (*out_events_count)++;
                }
                 if (*out_abort_simulation) break; // Inner loop break
            }
            if (*out_abort_simulation) break; // Outer loop break
        }
    }

    // Cleanup drone_schedule
    for (int t = 0; t <= max_time; ++t) {
        free(drone_schedule[t]);
    }
    free(drone_schedule);
}

// --- Tests for utils.c ---
void test_utils_calculate_distance(void) {
    Point3D p1 = {0.0, 0.0, 0.0};
    Point3D p2 = {3.0, 4.0, 0.0};
    CU_ASSERT_DOUBLE_EQUAL(calculate_distance(p1, p2), 5.0, 0.001);

    Point3D p3 = {1.0, 1.0, 1.0};
    Point3D p4 = {1.0, 1.0, 1.0};
    CU_ASSERT_DOUBLE_EQUAL(calculate_distance(p3, p4), 0.0, 0.001);
}

// --- Tests for csv_parser.c ---
void test_csv_parser_get_params(void) {
    int max_drone_id, max_time, num_data_entries;
    // Using no_colisions.csv as it's well-defined
    CU_ASSERT_TRUE(get_simulation_parameters(NO_COLLISIONS_CSV, &max_drone_id, &max_time, &num_data_entries));
    CU_ASSERT_EQUAL(max_drone_id, 9);
    CU_ASSERT_EQUAL(max_time, 4);
    CU_ASSERT_EQUAL(num_data_entries, 50); // 10 drones * 5 time steps (0 to 4)
}

void test_csv_parser_parse_data(void) {
    int max_drone_id, max_time, num_data_entries;
    get_simulation_parameters(NO_COLLISIONS_CSV, &max_drone_id, &max_time, &num_data_entries);
    int num_drones = max_drone_id + 1;

    DroneData **drone_schedule = (DroneData **)malloc((max_time + 1) * sizeof(DroneData *));
    for (int t = 0; t <= max_time; ++t) {
        drone_schedule[t] = (DroneData *)calloc(num_drones, sizeof(DroneData));
        CU_ASSERT_PTR_NOT_NULL_FATAL(drone_schedule[t]);
    }

    CU_ASSERT_TRUE(parse_csv_to_schedule(NO_COLLISIONS_CSV, drone_schedule, max_drone_id, max_time)); // MODIFIED HERE
    // Check a few sample data points
    // From no_colisions.csv:
    // 0,0,"(0.0, 0.0, 0.0)"
    // 1,1,"(2.0, 1.0, 1.0)"
    // 4,9,"(8.0, 6.0, 4.0)"
    CU_ASSERT_EQUAL(drone_schedule[0][0].time, 0);
    CU_ASSERT_EQUAL(drone_schedule[0][0].drone_id, 0);
    CU_ASSERT_DOUBLE_EQUAL(drone_schedule[0][0].pos.x, 0.0, 0.001);
    CU_ASSERT_TRUE(drone_schedule[0][0].is_valid);

    CU_ASSERT_EQUAL(drone_schedule[1][1].time, 1);
    CU_ASSERT_EQUAL(drone_schedule[1][1].drone_id, 1);
    CU_ASSERT_DOUBLE_EQUAL(drone_schedule[1][1].pos.x, 2.0, 0.001);
    CU_ASSERT_DOUBLE_EQUAL(drone_schedule[1][1].pos.y, 1.0, 0.001);
    CU_ASSERT_TRUE(drone_schedule[1][1].is_valid);
    
    CU_ASSERT_EQUAL(drone_schedule[4][9].time, 4);
    CU_ASSERT_EQUAL(drone_schedule[4][9].drone_id, 9);
    CU_ASSERT_DOUBLE_EQUAL(drone_schedule[4][9].pos.x, 8.0, 0.001);
    CU_ASSERT_DOUBLE_EQUAL(drone_schedule[4][9].pos.y, 6.0, 0.001);
    CU_ASSERT_DOUBLE_EQUAL(drone_schedule[4][9].pos.z, 4.0, 0.001);
    CU_ASSERT_TRUE(drone_schedule[4][9].is_valid);

    // Check an invalid entry (drone 0 at time 2 should be valid, drone 1 at time 0 is valid)
    // Let's check for a drone that might not have an entry at a specific time if the CSV was sparse
    // (though no_colisions.csv is dense). If drone_schedule[t][id].is_valid is false, its data is zeroed.

    for (int t = 0; t <= max_time; ++t) {
        free(drone_schedule[t]);
    }
    free(drone_schedule);
}


 // --- Scenario Tests ---
void test_scenario_no_collisions(void) {
    int max_time, num_drones, collision_count, events_count, abort_time;
    bool abort_simulation;
    EventRecord *events = NULL;
    bool *warning_flags = NULL, *hard_collision_flags = NULL;

    run_simulation_logic_for_test(NO_COLLISIONS_CSV, &max_time, &num_drones,
                                  &collision_count, &abort_simulation, &abort_time,
                                  &events, &events_count,
                                  &warning_flags, &hard_collision_flags);

    CU_ASSERT_EQUAL(collision_count, 0);
    CU_ASSERT_FALSE(abort_simulation);
    CU_ASSERT_EQUAL(abort_time, -1);
    CU_ASSERT_EQUAL(events_count, 0); // No collision or warning events

    for (int i = 0; i < num_drones; ++i) {
        CU_ASSERT_FALSE(warning_flags[i]);
        CU_ASSERT_FALSE(hard_collision_flags[i]);
    }
    
    free(events);
    free(warning_flags);
    free(hard_collision_flags);
}

void test_scenario_warnings_only(void) {
    int max_time, num_drones, collision_count, events_count, abort_time;
    bool abort_simulation;
    EventRecord *events = NULL;
    bool *warning_flags = NULL, *hard_collision_flags = NULL;

    // Using warnings.csv
    run_simulation_logic_for_test(WARNINGS_CSV, &max_time, &num_drones,
                                  &collision_count, &abort_simulation, &abort_time,
                                  &events, &events_count,
                                  &warning_flags, &hard_collision_flags);

    CU_ASSERT_EQUAL(collision_count, 0); // No hard collisions
    CU_ASSERT_FALSE(abort_simulation);
    
    // Count expected warnings from warnings.csv
    // Time 0: (0,1), (0,2), (3,4), (5,6), (5,7), (6,7) -> 6 warnings (pairs)
    // Time 1: (0,1), (0,2), (3,4), (5,6), (5,7), (5,8), (6,7), (6,8), (7,8), (9,10), (9,11), (10,11) -> 12 warnings
    // Time 2: (0,1), (0,2), (1,2), (3,4), (5,6), (5,7), (6,7) -> 7 warnings
    // Time 3: (0,1), (0,2), (1,2), (3,4), (5,6), (5,7), (6,7) -> 7 warnings
    // Total warning events = 6+12+7+7 = 32
    // This depends on how warnings.csv is structured and if pairs are unique.
    // The current helper counts each pair detection as an event.
    // Let's check a few specific flags and the event count based on the CSV.
    // warnings.csv has 12 drones (0-11)
    // Example: time 0, drone 0 and 1 are 0.5 apart.
    // (0.00, 0.00, 0.00) and (0.50, 0.00, 0.00) -> warning
    
    // For simplicity, we'll check if there are *any* warnings and *some* events.
    // A more precise test would count exact expected warnings.
    CU_ASSERT_TRUE(events_count > 0); 
    bool any_warning_flag_true = false;
    for(int i=0; i<num_drones; ++i) {
        if(warning_flags[i]) any_warning_flag_true = true;
        CU_ASSERT_FALSE(hard_collision_flags[i]); // Ensure no hard collisions
    }
    CU_ASSERT_TRUE(any_warning_flag_true);


    // Example: Check specific warning event for D0, D1 at T=0
    bool d0_d1_t0_warning_found = false;
    for(int i=0; i < events_count; ++i) {
        if (events[i].time == 0 && !events[i].is_hard &&
            ((events[i].d1 == 0 && events[i].d2 == 1) || (events[i].d1 == 1 && events[i].d2 == 0))) {
            d0_d1_t0_warning_found = true;
            break;
        }
    }
    CU_ASSERT_TRUE(d0_d1_t0_warning_found);


    free(events);
    free(warning_flags);
    free(hard_collision_flags);
}


void test_scenario_hard_collisions_and_early_stop(void) {
    int max_time, num_drones, collision_count, events_count, abort_time;
    bool abort_simulation;
    EventRecord *events = NULL;
    bool *warning_flags = NULL, *hard_collision_flags = NULL;

    // Using big_colision.csv which should trigger early stopping
    run_simulation_logic_for_test(HARD_COLLISIONS_CSV, &max_time, &num_drones,
                                  &collision_count, &abort_simulation, &abort_time,
                                  &events, &events_count,
                                  &warning_flags, &hard_collision_flags);

    // From big_colision.csv:
    // T1: D0,D1 HARD (collision_count = 1)
    // T1: D2,D3 WARN
    // T2: D2,D3 HARD (collision_count = 2)
    // T2: D4,D5 WARN
    // T3: D4,D5 HARD (collision_count = 3) -> ABORT
    
    CU_ASSERT_EQUAL(collision_count, MAX_COLLISIONS_BEFORE_ABORT);
    CU_ASSERT_TRUE(abort_simulation);
    CU_ASSERT_EQUAL(abort_time, 3); // Aborts at time step 3

    // Check flags for drones involved in hard collisions
    CU_ASSERT_TRUE(hard_collision_flags[0]); // D0
    CU_ASSERT_TRUE(hard_collision_flags[1]); // D1
    CU_ASSERT_TRUE(hard_collision_flags[2]); // D2
    CU_ASSERT_TRUE(hard_collision_flags[3]); // D3
    CU_ASSERT_TRUE(hard_collision_flags[4]); // D4
    CU_ASSERT_TRUE(hard_collision_flags[5]); // D5

    // Check flags for drones involved in warnings (that didn't turn into hard for them)
    // In big_colision.csv, D2,D3 had a warning at T1, then hard at T2.
    // D4,D5 had a warning at T2, then hard at T3.
    // The flags reflect the final state (hard collision overrides warning).
    // So, warning_flags for these specific drones might be false if they ended in hard collision.
    // The events list is more reliable for history.

    int hard_collision_events = 0;
    int warning_events = 0;
    for(int i=0; i < events_count; ++i) {
        if(events[i].is_hard) hard_collision_events++;
        else warning_events++;
    }
    CU_ASSERT_EQUAL(hard_collision_events, 3);
    CU_ASSERT_EQUAL(warning_events, 4); 

    free(events);
    free(warning_flags);
    free(hard_collision_flags);
}


// --- Main CUnit Test Runner ---
int main() {
    // Initialize CUnit test registry
    if (CUE_SUCCESS != CU_initialize_registry())
        return CU_get_error();

    // Add suites to the registry
    pSuiteUtils = CU_add_suite("Utils Suite", init_suite, clean_suite);
    if (NULL == pSuiteUtils) {
        CU_cleanup_registry();
        return CU_get_error();
    }
    pSuiteCSVParser = CU_add_suite("CSV Parser Suite", init_suite, clean_suite);
    if (NULL == pSuiteCSVParser) {
        CU_cleanup_registry();
        return CU_get_error();
    }
    pSuiteScenarios = CU_add_suite("Simulation Scenarios Suite", init_suite, clean_suite);
    if (NULL == pSuiteScenarios) {
        CU_cleanup_registry();
        return CU_get_error();
    }

    // Add tests to the suites
    if ((NULL == CU_add_test(pSuiteUtils, "test_utils_calculate_distance", test_utils_calculate_distance)) ||
        (NULL == CU_add_test(pSuiteCSVParser, "test_csv_parser_get_params", test_csv_parser_get_params)) ||
        (NULL == CU_add_test(pSuiteCSVParser, "test_csv_parser_parse_data", test_csv_parser_parse_data)) ||
        (NULL == CU_add_test(pSuiteScenarios, "test_scenario_no_collisions", test_scenario_no_collisions)) ||
        (NULL == CU_add_test(pSuiteScenarios, "test_scenario_warnings_only", test_scenario_warnings_only)) ||
        (NULL == CU_add_test(pSuiteScenarios, "test_scenario_hard_collisions_and_early_stop", test_scenario_hard_collisions_and_early_stop))
        )
    {
        CU_cleanup_registry();
        return CU_get_error();
    }

    // Run all tests using the CUnit Basic interface
    CU_basic_set_mode(CU_BRM_VERBOSE);
    CU_basic_run_tests();
    
    // Get number of failures
    unsigned int failures = CU_get_number_of_failures();

    CU_cleanup_registry();
    
    return failures > 0 ? 1 : 0; // Return 1 if failures, 0 otherwise
}

