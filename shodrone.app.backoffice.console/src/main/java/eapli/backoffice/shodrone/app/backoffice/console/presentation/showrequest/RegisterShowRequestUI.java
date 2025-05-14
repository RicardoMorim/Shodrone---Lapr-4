package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest;


import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.showrequest.application.RegisterShowRequestController;
import eapli.shodrone.showrequest.application.RegisterShowRequestControllerImpl;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * User Interface for the "Register Show Request" use case.
 * Handles user input gathering and interaction with the controller.
 */
public class RegisterShowRequestUI extends AbstractUI {
    private static final Logger LOGGER = LogManager.getLogger(RegisterShowRequestUI.class);
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    // TODO: Instantiate the controller using a factory or direct instantiation
    //       Replace 'null' with the actual factory call, e.g., RegisterShowRequestControllerFactory.build();
    private final RegisterShowRequestController theController = new RegisterShowRequestControllerImpl();

    @Override
    protected boolean doShow() {
        System.out.println("\n== Register New Show Request ==");

        // --- Gather Input ---
        final String customerVat = Console.readLine("Customer VAT Number:");

        System.out.println("-- Place Details --");
        final String placeStreet = Console.readLine("Street:");
        final String placeCity = Console.readLine("City:");
        final String placeZipCode = Console.readLine("Zip Code:");
        final String placeCountry = Console.readLine("Country:");

        LocalDateTime showDateTime = null;
        while (showDateTime == null) {
            try {
                final String timeStr = Console.readLine("Requested Show Date and Time (YYYY-MM-DD HH:MM):");
                showDateTime = LocalDateTime.parse(timeStr, DATETIME_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date/time format. Please use YYYY-MM-DD HH:MM.");
            }
        }

        final int requestedDroneCount = Console.readInteger("Requested Drone Count:");
        final int durationMinutes = Console.readInteger("Requested Duration (minutes):");
        final String showDescription = Console.readLine("Show Description:");
        final String exclusivityRequirements = Console.readLine("Exclusivity Requirements (leave blank if none):");

        // --- Call Controller and Handle Outcome ---
        try {
            theController.registerShowRequest(
                    customerVat,
                    placeStreet, placeCity, placeZipCode, placeCountry,
                    showDateTime,
                    requestedDroneCount,
                    durationMinutes,
                    showDescription,
                    exclusivityRequirements
            );

            System.out.println("\nSUCCESS: Show Request registered successfully with PENDING status!");

        } catch (final IllegalArgumentException e) {
            System.out.println("\nERROR: Invalid data provided - " + e.getMessage());
            LOGGER.warn("Validation error during show request registration UI.", e);
        } catch (final IntegrityViolationException e) {
            System.out.println("\nERROR: Data conflict. It might be a duplicate entry or invalid reference.");
            LOGGER.warn("Data integrity violation during show request registration UI.", e);
        } catch (final ConcurrencyException e) {
            System.out.println("\nERROR: The data seems to have been modified by another user concurrently. Please try again.");
            LOGGER.warn("Concurrency issue during show request registration UI.", e);
        } catch (final IllegalStateException e) {
            // Often indicates an authorization issue or unexpected application state
            System.out.println("\nERROR: Operation cannot be completed - " + e.getMessage());
            LOGGER.error("State error during show request registration UI.", e);
        } catch (final Exception e) {
            // Catch-all for unexpected issues
            System.out.println("\nERROR: An unexpected error occurred during the registration process.");
            LOGGER.error("Unexpected error during show request registration UI.", e);
        }

        // Return false to indicate the UI operation is complete for this run.
        return false;
    }

    @Override
    public String headline() {
        // Provides the title displayed when this UI is active.
        return "Register New Show Request";
    }
}