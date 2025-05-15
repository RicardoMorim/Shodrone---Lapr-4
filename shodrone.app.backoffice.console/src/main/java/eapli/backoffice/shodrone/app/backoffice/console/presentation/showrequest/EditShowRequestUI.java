package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.util.DTOPrinter;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.util.ShowRequestDTOPrinter;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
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

public class EditShowRequestUI extends AbstractUI {
    private static final Logger LOGGER = LogManager.getLogger(EditShowRequestUI.class);
    private final EditShowRequestController theController = new EditShowRequestControllerImpl();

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
        System.out.println("  Description: " + selectedRequestDTO.showDescription());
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
                updateDTO.newRequestedDroneCount(Integer.parseInt(newDroneCountStr));
            } catch (NumberFormatException e) {
                System.out.println("Invalid number for drone count. Keeping current value.");
            }
        }

        String newDurationStr = Console.readLine(String.format("New Duration in minutes (current: %d):", selectedRequestDTO.durationMinutes()));
        if (!newDurationStr.trim().isEmpty()) {
            try {
                updateDTO.newDurationMinutes(Integer.parseInt(newDurationStr));
            } catch (NumberFormatException e) {
                System.out.println("Invalid number for duration. Keeping current value.");
            }
        }

        String newDescriptionStr = Console.readLine(String.format("New Show Description (current: %s):", selectedRequestDTO.showDescription()));
        if (!newDescriptionStr.trim().isEmpty()) {
            updateDTO.newShowDescription(newDescriptionStr);
        }

        String newExclusivityStr = Console.readLine(String.format("New Exclusivity Requirements (current: %s):", selectedRequestDTO.exclusivityRequirements()));
        if (!newExclusivityStr.trim().isEmpty()) {
            updateDTO.newExclusivityRequirements(newExclusivityStr);
        }

        // Check if any update was actually made
        if (!updateDTO.isPlaceBeingUpdated() &&
                updateDTO.getNewShowDateTime().isEmpty() &&
                updateDTO.getNewRequestedDroneCount().isEmpty() &&
                updateDTO.getNewDurationMinutes().isEmpty() &&
                updateDTO.getNewShowDescription().isEmpty() &&
                updateDTO.getNewExclusivityRequirements().isEmpty()) {
            System.out.println("No changes were made.");
            return false;
        }

        try {
            ShowRequest updatedRequest = this.theController.updateShowRequest(selectedRequestDTO.id(), updateDTO);
            System.out.println("\nShow Request updated successfully!");
            System.out.println("Updated Details:");
            System.out.println("  Street: " + selectedRequestDTO.location().street());
            System.out.println("  City: " + selectedRequestDTO.location().city());
            System.out.println("  Zip Code: " + selectedRequestDTO.location().zipCode());
            System.out.println("  Country: " + selectedRequestDTO.location().country());
            System.out.println("  Date/Time: " + updatedRequest.getTime().dateTime().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            System.out.println("  Drone Count: " + updatedRequest.getRequestedDroneCount().value());
            System.out.println("  Duration (min): " + updatedRequest.getDuration().minutes());
            System.out.println("  Description: " + updatedRequest.getDescription().value());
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

    @Override
    public String headline() {
        return "Edit Show Request";
    }
}