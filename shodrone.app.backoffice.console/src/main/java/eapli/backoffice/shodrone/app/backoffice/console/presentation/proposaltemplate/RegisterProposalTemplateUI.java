package eapli.backoffice.shodrone.app.backoffice.console.presentation.proposaltemplate;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.showproposaltemplate.application.ProposalTemplateController;
import eapli.shodrone.showproposaltemplate.application.ProposalTemplateControllerImpl;
import eapli.shodrone.showproposaltemplate.domain.dto.ProposalTemplateDTO;
import eapli.shodrone.showproposaltemplate.services.TemplateFileService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

/**
 * User Interface for registering proposal templates.
 * Supports both manual content input and file-based input for better user experience.
 */
public class RegisterProposalTemplateUI extends AbstractUI {

    private static final Logger LOGGER = LoggerFactory.getLogger(RegisterProposalTemplateUI.class);
    private final ProposalTemplateController controller = new ProposalTemplateControllerImpl();

    @Override
    protected boolean doShow() {
        System.out.println();
        System.out.println("Register New Proposal Template");
        System.out.println("------------------------------");

        try {
            // Gather basic template information
            final String templateName = Console.readLine("Template Name (e.g., standard-en, vip-pt):");
            final String description = Console.readLine("Description:");
            final String language = Console.readLine("Language (e.g., en, pt):");
            final String type = Console.readLine("Type (e.g., standard, vip):");

            // Choose input method for template content
            final String content = getTemplateContent();

            if (content == null || content.trim().isEmpty()) {
                System.out.println("No content provided. Template registration cancelled.");
                return false;
            }

            // Create DTO and register template
            ProposalTemplateDTO dto = new ProposalTemplateDTO(templateName, description, content, language, type);
            ProposalTemplateDTO registeredTemplate = controller.registerProposalTemplate(dto);

            // Display success message
            displaySuccessMessage(registeredTemplate);
            return true;

        } catch (IllegalArgumentException | IllegalStateException e) {
            LOGGER.warn("Registration failed for template: {}", e.getMessage());
            System.out.println("Error registering template: " + e.getMessage());
            return false;
        } catch (IntegrityViolationException | ConcurrencyException e) {
            LOGGER.error("Database error during template registration", e);
            System.out.println("Database error occurred. Please try again later.");
            return false;
        } catch (Exception e) {
            LOGGER.error("Unexpected error during template registration", e);
            System.out.println("An unexpected error occurred: " + e.getMessage());
            return false;
        }
    }

    /**
     * Gets template content either from manual input or file input.
     *
     * @return The template content as a string
     */
    private String getTemplateContent() {
        System.out.println();
        System.out.println("Choose content input method:");
        System.out.println("1. Enter content manually (line by line)");
        System.out.println("2. Load content from file");

        final String choice = Console.readLine("Enter your choice (1 or 2):");

        switch (choice.trim()) {
            case "1":
                return getManualContent();
            case "2":
                return getFileContent();
            default:
                System.out.println("Invalid choice. Defaulting to manual entry.");
                return getManualContent();
        }
    }

    /**
     * Gets template content through manual line-by-line input.
     *
     * @return The manually entered content
     */
    private String getManualContent() {
        System.out.println();
        System.out.println("Enter Template Content One Line At A Time (type '--END--' on a new line to finish):");
        System.out.println();

        StringBuilder contentBuilder = new StringBuilder();
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if ("--END--".equals(line.trim())) {
                break;
            }
            contentBuilder.append(line).append("\n");
        }

        return contentBuilder.toString();
    }

    /**
     * Gets template content from a file.
     *
     * @return The file content as a string, or null if error occurs
     */
    private String getFileContent() {
        System.out.println();
        System.out.println("File Input Options:");
        System.out.println("- You can use just the filename if it's in the default directories");
        System.out.println("- You can use absolute paths: C:\\path\\to\\file.txt");
        System.out.println("- You can use relative paths: templates/template.txt");
        System.out.println();

        // Use controller instead of direct service call
        List<String> availableFiles = controller.listAvailableTemplateFiles();

        if (!availableFiles.isEmpty()) {
            System.out.println("Available template files in default directories:");
            for (String filename : availableFiles) {
                System.out.println("  - " + filename);
            }
            System.out.println();
        }

        final String filePath = Console.readLine("Enter file path or filename:");

        if (filePath == null || filePath.trim().isEmpty()) {
            System.out.println("No file path provided.");
            return null;
        }

        try {
            String content = controller.readTemplateFile(filePath.trim());
            System.out.println("Successfully loaded content from file.");
            System.out.println("Content length: " + content.length() + " characters");

            return content;

        } catch (IllegalArgumentException e) {
            LOGGER.error("Error reading file: {}", filePath, e);
            System.out.println("Error reading file: " + e.getMessage());
            return null;
        } catch (Exception e) {
            LOGGER.error("Unexpected error reading file: {}", filePath, e);
            System.out.println("Unexpected error reading file: " + e.getMessage());
            return null;
        }
    }

    /**
     * Displays success message with template details.
     *
     * @param template The registered template DTO
     */
    private void displaySuccessMessage(ProposalTemplateDTO template) {
        System.out.println();
        System.out.println("Proposal Template registered successfully!");
        System.out.println("Name: " + template.getName());
        System.out.println("Description: " + template.getDescription());
        System.out.println("Language: " + template.getLanguage());
        System.out.println("Type: " + template.getType());
        System.out.println("Content Length: " + template.getContent().length() + " characters");
    }

    @Override
    public String headline() {
        return "Register Proposal Template";
    }
}