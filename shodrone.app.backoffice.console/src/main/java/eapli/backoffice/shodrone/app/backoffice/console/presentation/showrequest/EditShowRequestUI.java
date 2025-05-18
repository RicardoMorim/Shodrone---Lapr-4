package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.util.FigureDTOPrinter;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.util.ShowRequestDTOPrinter;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.figure.application.ListActivePublicFiguresControllerImpl;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.showrequest.application.EditShowRequestController;
import eapli.shodrone.showrequest.application.EditShowRequestControllerImpl;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTO;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestUpdateDTO;
import eapli.shodrone.showrequest.domain.ShowRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * The type Edit show request ui.
 */
public class EditShowRequestUI extends AbstractUI {
    private static final Logger LOGGER = LogManager.getLogger(EditShowRequestUI.class);
    private final EditShowRequestController theController = new EditShowRequestControllerImpl();
    private final ListActivePublicFiguresControllerImpl listFiguresController = new ListActivePublicFiguresControllerImpl(); // For adding figures

    protected boolean doShow() {
        final String customerVat = Console.readLine("Enter Customer VAT number:");
        if (customerVat.trim().isEmpty()) {
            System.out.println("Customer VAT cannot be empty.");
            return false;
        }

        System.out.println("Listing editable show requests for customer VAT: " + customerVat);
        final Iterable<ShowRequestDTO> editableRequests = this.theController.listEditableShowRequestsByClient(customerVat);

        if (!editableRequests.iterator().hasNext()) {
            System.out.println("No editable show requests found for this customer, or customer not found.");
            return false;
        }

        // Use the new ShowRequestDTOPrinter
        final SelectWidget<ShowRequestDTO> selector = new SelectWidget<>(
                "Select a Show Request to edit:",
                editableRequests,
                new ShowRequestDTOPrinter()::print
        );

        selector.show();

        final ShowRequestDTO selectedRequestDTO = selector.selectedElement();

        if (selectedRequestDTO == null) {
            System.out.println("No show request selected.");
            return false;
        }

        System.out.println("\nEditing Show Request ID: " + selectedRequestDTO.id());
        System.out.println("Current Details:");

        System.out.println("  Street: " + selectedRequestDTO.location().street());
        System.out.println("  City: " + selectedRequestDTO.location().city());
        System.out.println("  Zip Code: " + selectedRequestDTO.location().zipCode());
        System.out.println("  Country: " + selectedRequestDTO.location().country());
        System.out.println("  Date/Time: " + selectedRequestDTO.showDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        System.out.println("  Drone Count: " + selectedRequestDTO.requestedDroneCount());
        System.out.println("  Duration (min): " + selectedRequestDTO.durationMinutes());
        System.out.println("  FigureDescription: " + selectedRequestDTO.showDescription());
        System.out.println("  Exclusivity: " + selectedRequestDTO.exclusivityRequirements());
        System.out.println("\nEnter new values or leave blank to keep current value.");

        ShowRequestUpdateDTO updateDTO = new ShowRequestUpdateDTO();

        String newStreetStr = Console.readLine(String.format("New Street (current: %s):", selectedRequestDTO.location().street()));
        if (!newStreetStr.trim().isEmpty()) {
            updateDTO.newStreet(newStreetStr);
        }

        String newCityStr = Console.readLine(String.format("New City (current: %s):", selectedRequestDTO.location().city()));
        if (!newCityStr.trim().isEmpty()) {
            try {
                updateDTO.newCity(newCityStr);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number for latitude. Keeping current value.");
            }
        }

        String newZipCode = Console.readLine(String.format("New ZipCode (current: %s):", selectedRequestDTO.location().zipCode()));
        if (!newZipCode.trim().isEmpty()) {
            try {
                updateDTO.newZipCode(newZipCode);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number for longitude. Keeping current value.");
            }
        }

        String newCountry = Console.readLine(String.format("New Country (current: %s):", selectedRequestDTO.location().country()));
        if (!newCountry.trim().isEmpty()) {
            try {
                updateDTO.newCountry(newCountry);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number for altitude. Keeping current value.");
            }
        }

        String newDateTimeStr = Console.readLine(String.format("New Date/Time (YYYY-MM-DD HH:MM:SS) (current: %s):", selectedRequestDTO.showDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)));
        if (!newDateTimeStr.trim().isEmpty()) {
            try {
                LocalDateTime newDateTime = LocalDateTime.parse(newDateTimeStr, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
                updateDTO.newShowDateTime(newDateTime);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date/time format. Keeping current value.");
            }
        }

        String newDroneCountStr = Console.readLine(String.format("New Requested Drone Count (current: %d):", selectedRequestDTO.requestedDroneCount()));
        if (!newDroneCountStr.trim().isEmpty()) {
            try {
                updateDTO.newRequestedDroneCount(Integer.valueOf(newDroneCountStr));
            } catch (NumberFormatException e) {
                System.out.println("Invalid number for drone count. Keeping current value.");
            }
        }

        String newDurationStr = Console.readLine(String.format("New Duration in minutes (current: %d):", selectedRequestDTO.durationMinutes()));
        if (!newDurationStr.trim().isEmpty()) {
            try {
                updateDTO.newDurationMinutes(Integer.valueOf(newDurationStr));
            } catch (NumberFormatException e) {
                System.out.println("Invalid number for duration. Keeping current value.");
            }
        }

        String newDescriptionStr = Console.readLine(String.format("New Show FigureDescription (current: %s):", selectedRequestDTO.showDescription()));
        if (!newDescriptionStr.trim().isEmpty()) {
            updateDTO.newShowDescription(newDescriptionStr);
        }

        String newExclusivityStr = Console.readLine(String.format("New Exclusivity Requirements (current: %s):", selectedRequestDTO.exclusivityRequirements()));
        if (!newExclusivityStr.trim().isEmpty()) {
            updateDTO.newExclusivityRequirements(newExclusivityStr);
        }

        Set<FigureCode> initialFigures = selectedRequestDTO.selectedCatalogueFigures();
        Set<FigureCode> localSelectedFigures = new HashSet<>(initialFigures); // Start with a copy of initial figures
        boolean figuresWereModifiedInSession = false;

        if (Console.readBoolean("\nDo you want to modify the selected figures for this request? (y/N)")) {
            manageFiguresLocally(localSelectedFigures, selectedRequestDTO.customerVat());
            figuresWereModifiedInSession = !initialFigures.equals(localSelectedFigures);
        }

        if (figuresWereModifiedInSession) {
            updateDTO.newSelectedCatalogueFigures(localSelectedFigures);
        }
        // If figuresWereModifiedInSession is false, updateDTO.getNewSelectedCatalogueFigures() will be empty (Optional.empty()),
        // so the controller won't attempt to update figures unless explicitly set.



        // Check if any update was actually made
        if (!updateDTO.isPlaceBeingUpdated() &&
                updateDTO.getNewShowDateTime().isEmpty() &&
                updateDTO.getNewRequestedDroneCount().isEmpty() &&
                updateDTO.getNewDurationMinutes().isEmpty() &&
                updateDTO.getNewShowDescription().isEmpty() &&
                updateDTO.getNewExclusivityRequirements().isEmpty() && figuresWereModifiedInSession) {
            System.out.println("No changes were made.");
            return false;
        }

        try {
            ShowRequest updatedRequest = this.theController.updateShowRequest(selectedRequestDTO.id(), updateDTO);
            System.out.println("\nShow Request updated successfully!");
            System.out.println("Updated Details:");
            // Display details from the 'updatedRequest' object
            System.out.println("  Street: " + updatedRequest.getPlace().street());
            System.out.println("  City: " + updatedRequest.getPlace().city());
            System.out.println("  Zip Code: " + updatedRequest.getPlace().zipCode());
            System.out.println("  Country: " + updatedRequest.getPlace().country());
            System.out.println("  Date/Time: " + updatedRequest.getTime().dateTime().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            System.out.println("  Drone Count: " + updatedRequest.getRequestedDroneCount().value());
            System.out.println("  Duration (min): " + updatedRequest.getDuration().minutes());
            System.out.println("  FigureDescription: " + updatedRequest.getDescription().value());
            System.out.println("  Exclusivity: " + updatedRequest.getExclusivityRequirements().value());

        } catch (final IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
            LOGGER.warn("Error editing show request: {}", e.getMessage(), e);
        } catch (final ConcurrencyException | IntegrityViolationException e) {
            System.out.println("Database error: A concurrency or integrity issue occurred. Please try again.");
            LOGGER.error("Database error while editing show request.", e);
        } catch (final Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
            LOGGER.error("Unexpected error in EditShowRequestUI.", e);
        }
        return false;
    }

    private void manageFiguresLocally(Set<FigureCode> localSelectedFigures, String customerVat) {
        boolean keepManagingFigures = true;
        while (keepManagingFigures) {
            System.out.println("\n--- Figure Management (Current Edit Session) ---");
            System.out.println("Currently selected figures:");
            if (localSelectedFigures.isEmpty()) {
                System.out.println("No figures currently selected.");
            } else {

                Iterable<FigureDTO> currentFigureDTOs = this.theController.getFiguresByCodes(localSelectedFigures);
                FigureDTOPrinter.printHeader();
                for (FigureDTO dto : currentFigureDTOs) {
                    new FigureDTOPrinter().visit(dto);
                    System.out.println();
                }
            }
            System.out.println("-------------------------------------------------");

            System.out.println("1. Add Figure(s) from Catalogue to this selection");
            System.out.println("2. Remove Figure(s) from this selection");
            System.out.println("0. Done with Figure Management for this session");
            int choice = Console.readOption(1, 2, 0);

            switch (choice) {
                case 1:
                    addFiguresToLocalSet(localSelectedFigures, customerVat);
                    break;
                case 2:
                    removeFiguresFromLocalSet(localSelectedFigures);
                    break;
                case 0:
                    keepManagingFigures = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void addFiguresToLocalSet(Set<FigureCode> localSelectedFigures, String customerVat) {
        System.out.println("\n--- Add Figures to Current Selection ---");
        Iterable<FigureDTO> availableForAddingDTO;
        try {
            availableForAddingDTO = this.listFiguresController.listFiguresForProposal(Optional.ofNullable(customerVat));
        } catch (IllegalArgumentException e) {
            System.out.println("Error fetching figures from catalogue: " + e.getMessage());
            return;
        }

        List<FigureDTO> figuresToDisplayForAdding = StreamSupport.stream(availableForAddingDTO.spliterator(), false)
                .filter(dto -> !localSelectedFigures.contains(dto.code)) // Filter out already in local set
                .collect(Collectors.toList());

        if (figuresToDisplayForAdding.isEmpty()) {
            System.out.println("No new figures available in the catalogue to add (or all available are already in your current selection).");
            return;
        }

        boolean keepAdding = true;
        while (keepAdding && !figuresToDisplayForAdding.isEmpty()) {
            // FigureDTOPrinter.printHeader(); // Assuming this exists and is appropriate
            final SelectWidget<FigureDTO> figureSelector = new SelectWidget<>("Select figure to ADD (or 0 to stop adding):", figuresToDisplayForAdding, new FigureDTOPrinter() );
            figureSelector.show();
            FigureDTO figureToAddDTO = figureSelector.selectedElement();

            if (figureToAddDTO != null) {
                if (localSelectedFigures.add(figureToAddDTO.code)) {
                    System.out.println("Figure '" + figureToAddDTO.code + "' added to current selection.");
                }
                figuresToDisplayForAdding = figuresToDisplayForAdding.stream()
                        .filter(dto -> !dto.code.equals(figureToAddDTO.code))
                        .collect(Collectors.toList());
                if (figuresToDisplayForAdding.isEmpty()) {
                    System.out.println("No more new figures to add from the current catalogue list.");
                    keepAdding = false;
                } else {
                    keepAdding = Console.readBoolean("Add another figure to selection? (y/N)");
                }
            } else {
                keepAdding = false;
            }
        }
        System.out.println("Finished adding figures to current selection.");
    }

    private void removeFiguresFromLocalSet(Set<FigureCode> localSelectedFigures) {
        System.out.println("\n--- Remove Figures from Current Selection ---");
        if (localSelectedFigures.isEmpty()) {
            System.out.println("No figures currently in selection to remove.");
            return;
        }

        List<FigureCode> figuresAvailableForRemoval = new ArrayList<>(localSelectedFigures); // Modifiable copy for selection by index

        boolean keepRemoving = true;
        while (keepRemoving && !figuresAvailableForRemoval.isEmpty()) {
            System.out.println("Figures in current selection (codes):");
            for(int i=0; i < figuresAvailableForRemoval.size(); i++) {
                System.out.printf("%d. %s%n", i + 1, figuresAvailableForRemoval.get(i).toString());
            }
            System.out.println("0. Stop removing");

            int selection = Console.readInteger("Enter number of figure to remove (or 0 to stop):");
            if (selection == 0) {
                keepRemoving = false;
            } else if (selection > 0 && selection <= figuresAvailableForRemoval.size()) {
                FigureCode codeToRemove = figuresAvailableForRemoval.remove(selection - 1);
                localSelectedFigures.remove(codeToRemove);
                System.out.println("Figure '" + codeToRemove + "' removed from current selection.");
                if (figuresAvailableForRemoval.isEmpty()) {
                    System.out.println("No more figures in current selection to remove.");
                    keepRemoving = false;
                }
            } else {
                System.out.println("Invalid selection.");
            }
        }
        System.out.println("Finished removing figures from current selection.");
    }

    @Override
    public String headline() {
        return "Edit Show Request";
    }
}