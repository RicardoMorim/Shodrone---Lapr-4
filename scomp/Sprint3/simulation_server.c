#include "simulation_server.h"
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <sys/socket.h>
#include <netinet/in.h>
#include <arpa/inet.h>
#include <signal.h>
#include <sys/wait.h>
#include <errno.h>
#include <time.h>
#include <sys/stat.h>

static volatile int server_running = 1;

void signal_handler(int sig) {
    if (sig == SIGINT || sig == SIGTERM) {
        printf("\nShutting down simulation server...\n");
        server_running = 0;
    }
}

int start_simulation_server(int port) {
    int server_fd, client_fd;
    struct sockaddr_in address;
    int opt = 1;
    socklen_t addrlen = sizeof(address);
    
    // Setup signal handlers
    signal(SIGINT, signal_handler);
    signal(SIGTERM, signal_handler);
    signal(SIGCHLD, SIG_IGN); // Prevent zombie processes
    
    // Create socket
    if ((server_fd = socket(AF_INET, SOCK_STREAM, 0)) == 0) {
        perror("Socket creation failed");
        return -1;
    }
    
    // Set socket options
    if (setsockopt(server_fd, SOL_SOCKET, SO_REUSEADDR | SO_REUSEPORT, &opt, sizeof(opt))) {
        perror("Setsockopt failed");
        close(server_fd);
        return -1;
    }
    
    address.sin_family = AF_INET;
    address.sin_addr.s_addr = INADDR_ANY;
    address.sin_port = htons(port);
    
    // Bind socket
    if (bind(server_fd, (struct sockaddr *)&address, sizeof(address)) < 0) {
        perror("Bind failed");
        close(server_fd);
        return -1;
    }
    
    // Listen for connections
    if (listen(server_fd, MAX_PENDING_CONNECTIONS) < 0) {
        perror("Listen failed");
        close(server_fd);
        return -1;
    }
    
    printf("Simulation server listening on port %d...\n", port);
    
    while (server_running) {
        // Accept client connection
        if ((client_fd = accept(server_fd, (struct sockaddr *)&address, &addrlen)) < 0) {
            if (errno == EINTR) continue; // Interrupted by signal
            perror("Accept failed");
            continue;
        }
        
        printf("Client connected from %s:%d\n", 
               inet_ntoa(address.sin_addr), ntohs(address.sin_port));
        
        // Handle client in separate process
        pid_t pid = fork();
        if (pid == 0) {
            // Child process
            close(server_fd);
            handle_client_connection(client_fd);
            close(client_fd);
            exit(0);
        } else if (pid > 0) {
            // Parent process
            close(client_fd);
        } else {
            perror("Fork failed");
            close(client_fd);
        }
    }
    
    close(server_fd);
    printf("Simulation server stopped.\n");
    return 0;
}

void handle_client_connection(int client_fd) {
    char buffer[BUFFER_SIZE];
    char response[BUFFER_SIZE];
    SimulationRequest request;
    
    // Read request from client
    ssize_t bytes_read = recv(client_fd, buffer, sizeof(buffer) - 1, 0);
    if (bytes_read <= 0) {
        send_error_response(client_fd, "Failed to read request");
        return;
    }
    
    buffer[bytes_read] = '\0';
    printf("Received request: %s\n", buffer);
    
    // Parse request
    if (!parse_simulation_request(buffer, &request)) {
        send_error_response(client_fd, "Invalid request format");
        return;
    }
    
    // Send acknowledgment
    snprintf(response, sizeof(response), "REQUEST_RECEIVED;READY_FOR_CSV\n");
    send(client_fd, response, strlen(response), 0);
    
    // Receive CSV data
    char csv_data[MAX_CSV_SIZE];
    bytes_read = recv(client_fd, csv_data, sizeof(csv_data) - 1, 0);
    if (bytes_read <= 0) {
        send_error_response(client_fd, "Failed to receive CSV data");
        return;
    }
    csv_data[bytes_read] = '\0';
    
    // Write CSV data to temporary file
    if (!write_csv_to_file(csv_data, request.temp_csv_file)) {
        send_error_response(client_fd, "Failed to write CSV data to file");
        return;
    }
    
    // Send processing confirmation
    snprintf(response, sizeof(response), "CSV_RECEIVED;PROCESSING\n");
    send(client_fd, response, strlen(response), 0);
    
    // Process simulation
    char report_content[MAX_REPORT_SIZE];
    if (process_simulation_request(&request, report_content, sizeof(report_content))) {
        send_simulation_results(client_fd, report_content);
    } else {
        send_error_response(client_fd, "Simulation execution failed");
    }
    
    // Cleanup temporary files
    cleanup_temp_files(&request);
}

int parse_simulation_request(const char* request_str, SimulationRequest* request) {
    memset(request, 0, sizeof(SimulationRequest));
    
    // Expected format: SIMULATE;DRONE_COUNT:count
    char* request_copy = strdup(request_str);
    char* token = strtok(request_copy, ";");
    
    if (!token || strcmp(token, "SIMULATE") != 0) {
        free(request_copy);
        return 0;
    }
    
    while ((token = strtok(NULL, ";")) != NULL) {
        if (strncmp(token, "DRONE_COUNT:", 12) == 0) {
            request->drone_count = atoi(token + 12);
        }
    }
    
    free(request_copy);
    
    // Generate temp filenames
    time_t now = time(NULL);
    snprintf(request->temp_csv_file, sizeof(request->temp_csv_file), 
             "temp_simulation_%ld.csv", now);
    snprintf(request->temp_report_file, sizeof(request->temp_report_file), 
             "simulation_report_%ld.txt", now);
    
    // Validate required fields
    if (request->drone_count <= 0) {
        return 0;
    }
      return 1;
}

int write_csv_to_file(const char* csv_data, const char* filename) {
    FILE *file = fopen(filename, "w");
    if (!file) {
        printf("Failed to create CSV file: %s\n", filename);
        return 0;
    }
    
    if (fputs(csv_data, file) == EOF) {
        printf("Failed to write CSV data to file\n");
        fclose(file);
        return 0;
    }
    
    fclose(file);
    printf("CSV data written to file: %s\n", filename);
    return 1;
}

int read_report_file(const char* report_path, char* buffer, size_t buffer_size) {
    FILE *report_file = fopen(report_path, "r");
    if (!report_file) {
        printf("Failed to open report file: %s\n", report_path);
        return 0;
    }
    
    // Read entire file content
    size_t total_read = 0;
    size_t bytes_read;
    
    while (total_read < buffer_size - 1 && 
           (bytes_read = fread(buffer + total_read, 1, 
                              buffer_size - total_read - 1, report_file)) > 0) {
        total_read += bytes_read;
    }
    
    buffer[total_read] = '\0';
    fclose(report_file);
    
    printf("Report file read successfully (%zu bytes)\n", total_read);
    return 1;
}

int process_simulation_request(SimulationRequest* request, char* result_buffer, size_t buffer_size) {
    char command[512];
    
    printf("Running simulation with file: %s\n", request->temp_csv_file);
    
    // Execute simulation using the built simulation executable
    snprintf(command, sizeof(command), "./simulation %s", request->temp_csv_file);
    
    int exit_code = system(command);
    if (exit_code != 0) {
        printf("Simulation command failed with exit code: %d\n", exit_code);
        return 0;
    }
    
    // Read generated report (the simulation outputs to simulation_report.txt by default)
    if (!read_report_file("simulation_report.txt", result_buffer, buffer_size)) {
        snprintf(result_buffer, buffer_size, 
                "ERROR: Could not read simulation report file\n");
        return 0;
    }
    
    printf("Simulation completed successfully\n");
    return 1;
}

void send_simulation_results(int client_fd, const char* report_content) {
    char response_header[256];
    size_t content_length = strlen(report_content);
    
    // Send response header
    snprintf(response_header, sizeof(response_header), 
             "SIMULATION_COMPLETE;SIZE:%zu\n", content_length);
    send(client_fd, response_header, strlen(response_header), 0);
    
    // Send report content
    send(client_fd, report_content, content_length, 0);
    
    printf("Simulation results sent to client (%zu bytes)\n", content_length);
}

void send_error_response(int client_fd, const char* error_message) {
    char response[512];
    snprintf(response, sizeof(response), "ERROR:%s\n", error_message);
    send(client_fd, response, strlen(response), 0);
    printf("Error response sent: %s\n", error_message);
}

void cleanup_temp_files(SimulationRequest* request) {
    if (strlen(request->temp_csv_file) > 0) {
        if (unlink(request->temp_csv_file) == 0) {
            printf("Cleaned up temp CSV file: %s\n", request->temp_csv_file);
        }
    }
    
    if (strlen(request->temp_report_file) > 0) {
        if (unlink(request->temp_report_file) == 0) {
            printf("Cleaned up temp report file: %s\n", request->temp_report_file);
        }
    }
    
    // Also clean up the default report file
    if (unlink("simulation_report.txt") == 0) {
        printf("Cleaned up default report file\n");
    }
}

// Main function for standalone server
int main(int argc, char* argv[]) {
    int port = DEFAULT_PORT;
    
    if (argc > 1) {
        port = atoi(argv[1]);
        if (port <= 0 || port > 65535) {
            fprintf(stderr, "Invalid port number: %s\n", argv[1]);
            return 1;
        }
    }
    
    printf("Starting Show Simulation Server...\n");
    printf("Port: %d\n", port);
    printf("Use Ctrl+C to stop the server\n\n");
    
    return start_simulation_server(port);
}
