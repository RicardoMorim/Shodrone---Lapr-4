package eapli.backoffice.shodrone.app.backoffice.console.presentation.figureanalysisdslplugin;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figureanalysisdslplugin.application.DSLPluginController;
import eapli.shodrone.figureanalysisdslplugin.application.DSLPluginControllerImpl;
import eapli.shodrone.figureanalysisdslplugin.domain.dto.DSLValidationResultDTO;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Console UI for deploying and managing DSL plugins.
 * Follows the established UI patterns in the workspace.
 */
public class TestDSLPluginUI extends AbstractUI {

    private final DSLPluginController controller = new DSLPluginControllerImpl();

    @Override
    protected boolean doShow() {

        drawFormTitle("Test DSL Code");

        try {
            // Get DSL code to test
            String dslCode = getDSLCodeInput();
            if (dslCode == null || dslCode.trim().isEmpty()) {
                System.out.println("No DSL code provided. Test cancelled.");
                return false;
            }

            // Test the DSL code
            DSLValidationResultDTO result = controller.testDSLCode( dslCode);

            // Display results
            displayValidationResults(result);

            return true;

        } catch (Exception e) {
            System.err.printf("Error testing DSL code: %s%n", e.getMessage());
            return false;
        }
    }


    private String getDSLCodeInput() {
        System.out.println("Choose DSL code input method:");
        System.out.println("1. Load from file");
        System.out.println("2. Enter manually");

        int choice = Console.readInteger("Choice (1-2):");

        switch (choice) {
            case 1:
                return loadDSLFromFile();
            case 2:
                return enterDSLManually();
            default:
                System.out.println("Invalid choice.");
                return null;
        }
    }

    private String loadDSLFromFile() {
        final String filePath = Console.readNonEmptyLine("DSL file path:", "File path is required");

        try {
            File file = new File(filePath);
            if (!file.exists()) {
                System.out.printf("File not found: %s%n", filePath);
                return null;
            }

            return Files.readString(Paths.get(filePath));

        } catch (IOException e) {
            System.err.printf("Error reading file: %s%n", e.getMessage());
            return null;
        }
    }

    private String enterDSLManually() {
        System.out.println("Enter DSL code (end with 'END' on a new line):");
        StringBuilder dslCode = new StringBuilder();
        String line;

        while (!(line = Console.readLine("")).equals("END")) {
            dslCode.append(line).append("\n");
        }

        return dslCode.toString();
    }

    private void displayValidationResults(DSLValidationResultDTO result) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("DSL VALIDATION RESULTS");
        System.out.println("=".repeat(50));

        System.out.printf("Valid: %s%n", result.isValid ? "YES" : "NO");
        System.out.printf("Commands Found: %d%n", result.commandCount);

        if (!result.errors.isEmpty()) {
            System.out.println("\nERRORS:");
            for (String error : result.errors) {
                System.out.printf("  ❌ %s%n", error);
            }
        }

        if (!result.warnings.isEmpty()) {
            System.out.println("\nWARNINGS:");
            for (String warning : result.warnings) {
                System.out.printf("  ⚠️  %s%n", warning);
            }
        }

        if (!result.parsedCommands.isEmpty()) {
            System.out.println("\nPARSED COMMANDS:");
            for (String command : result.parsedCommands) {
                System.out.printf("  ✅ %s%n", command);
            }
        }

        System.out.println("=".repeat(50));
    }

    @Override
    public String headline() {
        return "DSL Plugin Management";
    }
}