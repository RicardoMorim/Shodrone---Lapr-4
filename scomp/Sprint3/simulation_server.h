#ifndef SIMULATION_SERVER_H
#define SIMULATION_SERVER_H

#include <stdbool.h>
#include <stddef.h>

// Configuration constants
#define DEFAULT_PORT 8080
#define MAX_PENDING_CONNECTIONS 5
#define BUFFER_SIZE 1024
#define MAX_REPORT_SIZE 65536
#define MAX_CSV_SIZE 32768

// Client request structure
typedef struct {
    char csv_file_path[256];
    char temp_csv_file[256];
    char temp_report_file[256];
    int drone_count;
} SimulationRequest;

// Function declarations
int start_simulation_server(int port);
void handle_client_connection(int client_fd);
int parse_simulation_request(const char* request_str, SimulationRequest* request);
int process_simulation_request(SimulationRequest* request, char* result_buffer, size_t buffer_size);
int write_csv_to_file(const char* csv_data, const char* filename);
int read_report_file(const char* report_path, char* buffer, size_t buffer_size);
void send_simulation_results(int client_fd, const char* report_content);
void send_error_response(int client_fd, const char* error_message);
void cleanup_temp_files(SimulationRequest* request);

#endif