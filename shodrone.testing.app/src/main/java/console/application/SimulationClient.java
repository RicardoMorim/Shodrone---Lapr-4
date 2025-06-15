package console.application;


import console.domain.SimulationResult;

import java.io.*;
import java.net.Socket;

/**
 * TCP client for communicating with the C simulation engine.
 * Sends CSV data and receives simulation results.
 */
public class SimulationClient {
    
    private static final String SIMULATION_HOST = "localhost";
    private static final int SIMULATION_PORT = 8080; // Updated to match C server
    private static final int TIMEOUT_MS = 300000; // 5 minutes

    /**
     * Runs a simulation by sending CSV data to the C engine.
     *
     * @param csvData    the CSV simulation data
     * @param droneCount the number of drones
     * @return simulation results
     * @throws Exception if communication fails
     */
    public SimulationResult runSimulation(String csvData, int droneCount) throws Exception {

        try (Socket socket = new Socket(SIMULATION_HOST, SIMULATION_PORT);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            socket.setSoTimeout(TIMEOUT_MS);

            // Send simulation command - updated protocol
            System.out.println("📡 Sending simulation request to C engine...");

            // Protocol: SIMULATE;DRONE_COUNT:count
            String command = String.format("SIMULATE;DRONE_COUNT:%d", droneCount);
            out.println(command);

            // Wait for acknowledgment
            String response = in.readLine();
            if (response == null || !response.equals("REQUEST_RECEIVED;READY_FOR_CSV")) {
                throw new RuntimeException("Server did not acknowledge request: " + response);
            }

            // Send CSV data directly
            System.out.println("📊 Sending CSV data...");
            out.print(csvData);
            out.flush();

            // Wait for CSV confirmation
            response = in.readLine();
            if (response == null || !response.equals("CSV_RECEIVED;PROCESSING")) {
                throw new RuntimeException("Server did not acknowledge CSV data: " + response);
            }

            System.out.println("🔄 Simulation running...");

            // Process simulation results
            SimulationResult.Builder resultBuilder = new SimulationResult.Builder();
            StringBuilder reportContent = new StringBuilder();
            
            while ((response = in.readLine()) != null) {
                if (response.startsWith("SIMULATION_COMPLETE;SIZE:")) {
                    // Parse the size and read the report content
                    int size = Integer.parseInt(response.substring(26));
                    
                    // Read the report content
                    char[] reportBuffer = new char[size];
                    int totalRead = 0;
                    while (totalRead < size) {
                        int read = in.read(reportBuffer, totalRead, size - totalRead);
                        if (read == -1) break;
                        totalRead += read;
                    }
                    
                    String reportText = new String(reportBuffer, 0, totalRead);
                    
                    // Parse report to extract summary information
                    parseReportData(reportText, resultBuilder);
                    
                    resultBuilder.success(true)
                               .droneCount(droneCount)
                               .reportContent(reportText);
                    break;
                    
                } else if (response.startsWith("ERROR:")) {
                    String error = response.substring(6);
                    resultBuilder.success(false)
                               .errorMessage(error)
                               .droneCount(droneCount);
                    break;
                }
            }

            return resultBuilder.build();
        }    }

    /**
     * Parses the simulation report to extract key metrics.
     */
    private void parseReportData(String reportText, SimulationResult.Builder resultBuilder) {
        // Extract basic metrics from the report text
        int collisionCount = 0;
        int warningCount = 0;
        int timeSteps = 0;
        
        String[] lines = reportText.split("\n");
        for (String line : lines) {
            line = line.trim();
            
            // Look for collision information
            if (line.contains("Hard Collisions:")) {
                try {
                    String[] parts = line.split(":");
                    if (parts.length > 1) {
                        collisionCount = Integer.parseInt(parts[1].trim());
                    }
                } catch (NumberFormatException e) {
                    // Ignore parsing errors
                }
            }
            
            // Look for warning information  
            if (line.contains("Proximity Warnings:")) {
                try {
                    String[] parts = line.split(":");
                    if (parts.length > 1) {
                        warningCount = Integer.parseInt(parts[1].trim());
                    }
                } catch (NumberFormatException e) {
                    // Ignore parsing errors
                }
            }
            
            // Look for time step information
            if (line.contains("Time Steps:") || line.contains("Total Time:")) {
                try {
                    String[] parts = line.split(":");
                    if (parts.length > 1) {
                        timeSteps = Integer.parseInt(parts[1].trim());
                    }
                } catch (NumberFormatException e) {
                    // Ignore parsing errors
                }
            }
        }
        
        resultBuilder.collisionCount(collisionCount)
                    .warningCount(warningCount)
                    .timeSteps(timeSteps)
                    .executionTimeMs(System.currentTimeMillis()); // Placeholder
    }
}