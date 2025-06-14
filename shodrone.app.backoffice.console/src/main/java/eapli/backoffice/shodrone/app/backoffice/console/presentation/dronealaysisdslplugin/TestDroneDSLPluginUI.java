package eapli.backoffice.shodrone.app.backoffice.console.presentation.dronealaysisdslplugin;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronelanguagedslplugin.application.DroneDSLPluginController;
import eapli.shodrone.dronelanguagedslplugin.application.DroneDSLPluginControllerImpl;
import eapli.shodrone.dronelanguagedslplugin.domain.dto.DroneValidationResultDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;

/**
 * Console UI for testing drone DSL code.
 * Allows users to input DSL code manually or load from file for validation.
 */
public class TestDroneDSLPluginUI extends AbstractUI {

    private static final Logger LOGGER = LoggerFactory.getLogger(TestDroneDSLPluginUI.class);
    private final DroneDSLPluginController controller = new DroneDSLPluginControllerImpl();

    @Override
    protected boolean doShow() {
        drawFormTitle("Test Drone DSL Code");

        try {
            // Get DSL code to test
            String dslCode = getDSLCodeInput();
            if (dslCode == null || dslCode.trim().isEmpty()) {
                System.out.println("No DSL code provided. Test cancelled.");
                return false;
            }

            System.out.println("\n=== Testing Drone DSL Code ===");
            System.out.printf("Code length: %d characters%n", dslCode.length());

            // Test the DSL code
            DroneValidationResultDTO result = controller.testDroneDSLCode(dslCode);

            // Display results
            displayValidationResults(result);

            return true;

        } catch (Exception e) {
            System.err.printf("Error testing drone DSL code: %s%n", e.getMessage());
            LOGGER.error("Error during drone DSL testing", e);
            return false;
        }
    }

    private String getDSLCodeInput() {
        System.out.println("\nChoose drone DSL code input method:");
        System.out.println("1. Load from file");
        System.out.println("2. Enter manually");
        System.out.println("0. Cancel");

        int choice = Console.readOption(1, 2, 0);

        switch (choice) {
            case 1:
                return loadDSLFromFile();
            case 2:
                return enterDSLManually();
            case 0:
            default:
                return null;
        }
    }

    private String loadDSLFromFile() {
        System.out.println("\nFile Input Options:");
        System.out.println("- You can use absolute paths: C:\\path\\to\\drone_script.txt");
        System.out.println("- You can use relative paths: examples/drone_example_1.txt");
        System.out.println();

        final String filePath = Console.readLine("Enter path to drone DSL file:");

        if (filePath == null || filePath.trim().isEmpty()) {
            System.out.println("No file path provided.");
            return null;
        }

        try {
            File file = new File(filePath.trim());
            if (!file.exists()) {
                System.out.printf("File not found: %s%n", filePath);
                System.out.println("Please check the path and try again.");
                return null;
            }

            if (!file.isFile()) {
                System.out.printf("Path does not point to a file: %s%n", filePath);
                return null;
            }

            String dslCode = Files.readString(Paths.get(filePath.trim()), StandardCharsets.UTF_8);
            System.out.printf("✅ Successfully loaded %d characters from file: %s%n", dslCode.length(), filePath);

            // Show preview of loaded content
            String[] lines = dslCode.split("\n");
            System.out.println("\nDrone DSL Code Preview (first 5 lines):");
            for (int i = 0; i < Math.min(5, lines.length); i++) {
                System.out.printf("  %d: %s%n", i + 1, lines[i]);
            }
            if (lines.length > 5) {
                System.out.printf("  ... and %d more lines%n", lines.length - 5);
            }

            return dslCode;

        } catch (IOException e) {
            System.err.printf("❌ Error reading file: %s%n", e.getMessage());
            LOGGER.warn("Failed to read drone DSL file: {}", filePath, e);
            return null;
        }
    }

    private String enterDSLManually() {
        System.out.println("\nEnter drone DSL code manually:");
        System.out.println("- Type your drone DSL code line by line");
        System.out.println("- End with a line containing only 'END'");
        System.out.println("- Example start: 'DroneOne programming language version 0.86'");
        System.out.println();

        StringBuilder dslCode = new StringBuilder();
        String line;
        int lineNumber = 1;

        while (!(line = Console.readLine(String.format("%2d: ", lineNumber))).equals("END")) {
            dslCode.append(line).append("\n");
            lineNumber++;
        }

        String result = dslCode.toString().trim();

        if (result.isEmpty()) {
            System.out.println("No drone DSL code entered.");
            return null;
        }

        System.out.printf("✅ Entered %d lines of drone DSL code%n", lineNumber - 1);
        return result;
    }

    private void displayValidationResults(DroneValidationResultDTO result) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DRONE DSL VALIDATION RESULTS");
        System.out.println("=".repeat(60));

        // Basic info
        System.out.printf("Drone Type: %s%n", result.droneType);
        System.out.printf("Version: %s%n", result.version);
        System.out.printf("Valid: %s%n", result.isValid ? "✅ YES" : "❌ NO");
        System.out.printf("Commands Found: %d%n", result.commandCount);

        // Errors
        if (!result.errors.isEmpty()) {
            System.out.println("\n🚨 ERRORS:");
            for (String error : result.errors) {
                System.out.printf("  ❌ %s%n", error);
            }
        }

        // Warnings
        if (!result.warnings.isEmpty()) {
            System.out.println("\n⚠️  WARNINGS:");
            for (String warning : result.warnings) {
                System.out.printf("  ⚠️  %s%n", warning);
            }
        }

        // Commands
        if (!result.parsedCommands.isEmpty()) {
            System.out.println("\n📋 PARSED COMMANDS:");
            for (int i = 0; i < result.parsedCommands.size(); i++) {
                System.out.printf("  %d. %s%n", i + 1, result.parsedCommands.get(i));
            }
        }

        // Summary
        System.out.println("\n" + "-".repeat(60));
        if (result.isValid) {
            System.out.println("✅ Drone DSL code is VALID and ready for execution!");
        } else {
            System.out.printf("❌ Drone DSL code has %d error(s) that must be fixed.%n", result.errors.size());
        }
        System.out.println("-".repeat(60));
    }

    @Override
    public String headline() {
        return "Test Drone DSL Plugin";
    }
}