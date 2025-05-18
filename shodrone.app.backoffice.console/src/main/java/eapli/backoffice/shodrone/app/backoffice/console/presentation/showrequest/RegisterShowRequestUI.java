package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest;


import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.util.FigureDTOPrinter;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.figure.application.ListActivePublicFiguresControllerImpl;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.showrequest.application.RegisterShowRequestController;
import eapli.shodrone.showrequest.application.RegisterShowRequestControllerImpl;
import eapli.shodrone.showrequest.domain.ShowRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

/**
 * User Interface for the "Register Show Request" use case.
 * Handles user input gathering and interaction with the controller.
 */
public class RegisterShowRequestUI extends AbstractUI {
    private static final Logger LOGGER = LogManager.getLogger(RegisterShowRequestUI.class);
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final RegisterShowRequestController theController = new RegisterShowRequestControllerImpl();
    private final ListActivePublicFiguresControllerImpl listFiguresController = new ListActivePublicFiguresControllerImpl();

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
        final String showDescription = Console.readLine("Show FigureDescription:");
        final String exclusivityRequirements = Console.readLine("Exclusivity Requirements (leave blank if none):");


        Set<FigureCode> selectedCatalogueFigures = new HashSet<>();
        boolean addFigures = Console.readBoolean("Do you want to add figures from the catalogue to this request? (y/N)");


        if (addFigures) {
            System.out.println("\n--- Select Figures from Catalogue ---");
            Iterable<FigureDTO> availableFiguresDTO;
            try {
                // Use the customerVatStr entered earlier for fetching client-specific figures
                availableFiguresDTO = this.listFiguresController.listFiguresForProposal(Optional.of(customerVat));
            } catch (IllegalArgumentException e) {
                System.out.println("Error fetching figures: " + e.getMessage());
                LOGGER.warn("Error listing figures for proposal during show request registration: {}", e.getMessage());
                return false;
            }

            if (!availableFiguresDTO.iterator().hasNext()) {
                System.out.println("No figures available for selection (public or for this client).");
            } else {
                List<FigureDTO> figureList = new ArrayList<>();
                availableFiguresDTO.forEach(figureList::add);
                FigureDTOPrinter.printHeader(); // Print header for the figure list

                boolean keepAddingFigures = true;
                while (keepAddingFigures && !figureList.isEmpty()) {
                    final SelectWidget<FigureDTO> selector = new SelectWidget<>("Available Figures (select one, or 0 to stop):", figureList, new FigureDTOPrinter());
                    selector.show();
                    FigureDTO selectedFigureDTO = selector.selectedElement();

                    if (selectedFigureDTO != null) {
                        if (selectedCatalogueFigures.add(selectedFigureDTO.code)) {
                            System.out.println("Figure '" + selectedFigureDTO.code + "' added.");
                            figureList.remove(selectedFigureDTO); // avoid duplicate selection
                        } else {
                            System.out.println("Figure '" + selectedFigureDTO.code + "' was already added.");
                        }
                    } else {
                        // User selected option 0 (exit/stop)
                        keepAddingFigures = false;
                        System.out.println("Finished adding figures.");
                    }

                    if (keepAddingFigures && !figureList.isEmpty()) {
                        keepAddingFigures = Console.readBoolean("Add another figure? (y/N)");
                    } else if (figureList.isEmpty() && selectedFigureDTO != null) {
                        System.out.println("No more figures available to add from the current list.");
                        keepAddingFigures = false;
                    }
                }
            }
        }


        // --- Call Controller and Handle Outcome ---
        try {
            ShowRequest show = theController.registerShowRequest(
                    customerVat,
                    placeStreet, placeCity, placeZipCode, placeCountry,
                    showDateTime,
                    requestedDroneCount,
                    durationMinutes,
                    showDescription,
                    exclusivityRequirements,
                    selectedCatalogueFigures
            );

            System.out.println("\nSUCCESS: Show Request registered successfully with PENDING status!");
            System.out.println("Show Request ID: " + show.identity().toString());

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