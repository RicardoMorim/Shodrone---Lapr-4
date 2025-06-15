package console.application;


import console.domain.SimulationResult;

import java.io.*;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * TCP client for communicating with the C simulation engine.
 * Sends CSV data and receives simulation results.
 */
public class SimulationClient {

    private static final String SIMULATION_HOST = "localhost";
    private static final int SIMULATION_PORT = 9999;
    private static final int TIMEOUT_MS = 300000; // 5 minutes

    /**
     * Runs a simulation by sending CSV data to the C engine.
     *
     * @param csvData the CSV simulation data
     * @param droneCount the number of drones
     * @return simulation results
     * @throws Exception if communication fails
     */
    public SimulationResult runSimulation(String csvData, int droneCount) throws Exception {

        // Save CSV to temporary file for C program
        Path tempCsvFile = saveCsvToTempFile(csvData);

        try (Socket socket = new Socket(SIMULATION_HOST, SIMULATION_PORT);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            socket.setSoTimeout(TIMEOUT_MS);

            // Send simulation command
            System.out.println("📡 Sending simulation data to C engine...");

            // Protocol: SIMULATE;CSV_FILE:path;DRONE_COUNT:count
            String command = String.format("SIMULATE;CSV_FILE:%s;DRONE_COUNT:%d",
                    tempCsvFile.toAbsolutePath().toString(), droneCount);
            out.println(command);

            // Monitor progress
            SimulationResult.Builder resultBuilder = new SimulationResult.Builder();
            String response;

            while ((response = in.readLine()) != null) {
                System.out.println("📊 " + response);

                if (response.startsWith("PROGRESS:")) {
                    int progress = Integer.parseInt(response.substring(9));
                    displayProgress(progress);

                } else if (response.startsWith("RESULT:")) {
                    String status = response.substring(7);
                    resultBuilder.success("SUCCESS".equals(status));

                } else if (response.startsWith("COLLISIONS:")) {
                    int collisions = Integer.parseInt(response.substring(11));
                    resultBuilder.collisionCount(collisions);

                } else if (response.startsWith("WARNINGS:")) {
                    int warnings = Integer.parseInt(response.substring(9));
                    resultBuilder.warningCount(warnings);

                } else if (response.startsWith("EXECUTION_TIME:")) {
                    long time = Long.parseLong(response.substring(15));
                    resultBuilder.executionTimeMs(time);

                } else if (response.startsWith("TIME_STEPS:")) {
                    int steps = Integer.parseInt(response.substring(11));
                    resultBuilder.timeSteps(steps);

                } else if (response.startsWith("REPORT_PATH:")) {
                    String reportPath = response.substring(12);
                    resultBuilder.reportPath(reportPath);

                } else if (response.startsWith("ERROR:")) {
                    String error = response.substring(6);
                    resultBuilder.success(false).errorMessage(error);

                } else if (response.equals("SIMULATION_COMPLETE")) {
                    break;
                }
            }

            resultBuilder.droneCount(droneCount);
            return resultBuilder.build();

        } finally {
            // Clean up temporary file
            try {
                Files.deleteIfExists(tempCsvFile);
            } catch (IOException e) {
                System.err.println("⚠️  Could not delete temporary file: " + tempCsvFile);
            }
        }
    }

    private Path saveCsvToTempFile(String csvData) throws IOException {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String filename = "show_simulation_" + timestamp + ".csv";

        Path tempDir = Paths.get(System.getProperty("java.io.tmpdir"), "shodrone_simulations");
        if (!Files.exists(tempDir)) {
            Files.createDirectories(tempDir);
        }

        Path csvFile = tempDir.resolve(filename);
        Files.write(csvFile, csvData.getBytes());

        System.out.println("💾 Saved simulation data to: " + csvFile.toAbsolutePath());
        return csvFile;
    }

    private void displayProgress(int progress) {
        int barLength = 50;
        int filled = (progress * barLength) / 100;
        StringBuilder bar = new StringBuilder("[");

        for (int i = 0; i < barLength; i++) {
            if (i < filled) {
                bar.append("█");
            } else {
                bar.append("░");
            }
        }
        bar.append("] ").append(progress).append("%");

        System.out.printf("\r🔄 Simulation Progress: %s", bar.toString());
        if (progress == 100) {
            System.out.println(); // New line when complete
        }
    }
}