package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.util.ShowRequestDTOPrinter;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserSession;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.showproposal.application.CreateShowProposalController;
import eapli.shodrone.showproposal.application.CreateShowProposalControllerImpl;
import eapli.shodrone.showproposal.domain.CreatedBy;
import eapli.shodrone.showproposal.domain.dto.ShowProposalCreationDTO;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTO;
import eapli.shodrone.showrequest.domain.Place;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * UI for creating show proposals (US310).
 * Allows CRM Collaborators to create proposals based on eligible show requests with customizable values.
 */
public class CreateShowProposalUI extends AbstractUI {

    private final CreateShowProposalController theController = new CreateShowProposalControllerImpl();
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @Override
    protected boolean doShow() {

        try {
            // Step 1: Get current authenticated user for audit trail
            CreatedBy createdBy = getCurrentAuthenticatedUser();
            if (createdBy == null) {
                System.out.println("Unable to identify current user. Operation cancelled.");
                return false;
            }

            // Step 2: Get customer VAT (optional filter)
            final String customerVat = Console.readLine("Enter Customer VAT number (or press Enter to see all eligible requests):");

            // Step 3: List eligible show requests
            Iterable<ShowRequestDTO> eligibleRequests;
            if (customerVat == null || customerVat.trim().isEmpty()) {
                eligibleRequests = listAllEligibleRequests();
            } else {
                eligibleRequests = listEligibleRequestsByCustomer(customerVat.trim());
            }

            if (!eligibleRequests.iterator().hasNext()) {
                System.out.println("No eligible show requests found for proposal creation.");
                System.out.println("Only PENDING and SUBMITTED show requests without existing proposals are eligible.");
                return false;
            }

            // Step 4: Select show request
            ShowRequestDTO selectedRequest = selectShowRequest(eligibleRequests);
            if (selectedRequest == null) {
                System.out.println("No show request selected. Operation cancelled.");
                return false;
            }

            // Step 5: Input proposal details (allow modification of any field)
            ShowProposalCreationDTO proposalData = inputProposalDetails(selectedRequest);
            if (proposalData == null) {
                return false;
            }

            // Step 6: Create proposal
            ShowProposalDTO createdProposal = createProposal(selectedRequest.getId(), proposalData, createdBy);

            if (createdProposal != null) {
                displaySuccessMessage(createdProposal);
            }

        } catch (Exception e) {
            System.out.println("Error creating show proposal: " + e.getMessage());
            return false;
        }

        return false;
    }

    @Override
    public String headline() {
        return "Create Show Proposal (US310)";
    }

    /**
     * Lists all eligible show requests across all customers.
     */
    private Iterable<ShowRequestDTO> listAllEligibleRequests() {
        System.out.println("Loading all eligible show requests...");
        try {
            return theController.listEligibleShowRequests();
        } catch (Exception e) {
            System.out.println("Error loading show requests: " + e.getMessage());
            throw e; // Re-throw to be caught by doShow
        }
    }

    /**
     * Lists eligible show requests for a specific customer.
     */
    private Iterable<ShowRequestDTO> listEligibleRequestsByCustomer(String customerVat) {
        System.out.println("Loading eligible show requests for customer VAT: " + customerVat);

        try {
            Iterable<ShowRequestDTO> allEligible = theController.listEligibleShowRequests();
            return filterByCustomerVat(allEligible, customerVat);
        } catch (Exception e) {
            System.out.println("Error loading show requests for customer: " + e.getMessage());
            throw e; // Re-throw to be caught by doShow
        }
    }

    /**
     * Filters show requests by customer VAT.
     */
    private Iterable<ShowRequestDTO> filterByCustomerVat(Iterable<ShowRequestDTO> requests, String customerVat) {
        return () -> java.util.stream.StreamSupport.stream(requests.spliterator(), false)
                .filter(request -> customerVat.equals(request.getCustomerVat()))
                .iterator();
    }

    /**
     * Displays available show requests and allows selection.
     */
    private ShowRequestDTO selectShowRequest(Iterable<ShowRequestDTO> eligibleRequests) {
        System.out.println("\nEligible Show Requests for Proposal Creation:");
        System.out.printf("%-5s %-20s %-15s %-20s %-12s %-15s%n",
                "ID", "Customer VAT", "Drone Count", "Show Date", "Duration", "Status");
        System.out.println("-".repeat(100));

        for (ShowRequestDTO request : eligibleRequests) {
            System.out.printf("%-5d %-20s %-15d %-20s %-12d min %-15s%n",
                    request.getId(),
                    request.getCustomerVat(),
                    request.getRequestedDroneCount(),
                    formatDateTime(request.getShowDateTime()),
                    request.getDurationMinutes(),
                    request.getStatus());
        }
        System.out.println();

        final SelectWidget<ShowRequestDTO> selector = new SelectWidget<>(
                "Select a Show Request to create proposal:",
                eligibleRequests,
                new ShowRequestDTOPrinter()::print
        );

        selector.show();
        return selector.selectedElement();
    }

    /**
     * Prompts user for all proposal details, allowing modification of any field.
     * Fields not modified will use the original show request values.
     */
    private ShowProposalCreationDTO inputProposalDetails(ShowRequestDTO selectedRequest) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("PROPOSAL DETAILS INPUT");
        System.out.println("=".repeat(60));
        System.out.println("Based on Show Request ID: " + selectedRequest.getId());
        System.out.println("Customer VAT: " + selectedRequest.getCustomerVat());
        System.out.println();
        System.out.println("You can modify any field below. Leave blank to keep the original value from the show request.");
        System.out.println();

        ShowProposalCreationDTO proposalData = new ShowProposalCreationDTO();

        // Set defaults from show request
        proposalData.setDroneCount(selectedRequest.getRequestedDroneCount());
        proposalData.setShowDateTime(selectedRequest.getShowDateTime());
        proposalData.setDurationMinutes(selectedRequest.durationMinutes());
        proposalData.setShowDescription(selectedRequest.getShowDescription());
        proposalData.setExclusivityRequirements(selectedRequest.getExclusivityRequirements());
        proposalData.setPlace(selectedRequest.getPlace());

        try {
            // 1. Drone Count
            System.out.println("1. DRONE COUNT");
            System.out.println("Current: " + selectedRequest.getRequestedDroneCount() + " drones");
            String droneCountStr = Console.readLine("Enter drone count (press enter to keep the same): ");
            try{
                if (droneCountStr != null && !droneCountStr.trim().isEmpty()) {
                    int newDroneCount = Integer.parseInt(droneCountStr);
                    if (newDroneCount <= 0) {
                        System.out.println("Drone count must be positive. Keeping original value.");
                    } else {
                        proposalData.setDroneCount(newDroneCount);
                        if (newDroneCount != selectedRequest.getRequestedDroneCount()) {
                            System.out.println("Note: You changed drone count from " + selectedRequest.getRequestedDroneCount() + " to " + newDroneCount);
                            System.out.println("Remember: All figures in the show must use ALL drones (US310.3)");
                        }
                    }
                }
            }catch (NumberFormatException e){
                System.out.println("Invalid drone count entered. Keeping original value.");
            }

            // 2. Show Date and Time
            System.out.println("\n2. SHOW DATE AND TIME");
            System.out.println("Current: " + formatDateTime(selectedRequest.getShowDateTime()));
            String newDateTimeStr = Console.readLine("New date/time (YYYY-MM-DD HH:MM) or press Enter to keep current: ");
            if (newDateTimeStr != null && !newDateTimeStr.trim().isEmpty()) {
                try {
                    LocalDateTime newDateTime = LocalDateTime.parse(newDateTimeStr, DATETIME_FORMATTER);
                    if (newDateTime.isBefore(LocalDateTime.now().plusHours(24))) {
                        System.out.println("Show date must be at least 24 hours in the future. Keeping original value.");
                    } else {
                        proposalData.setShowDateTime(newDateTime);
                    }
                } catch (DateTimeParseException e) {
                    System.out.println("Invalid date format. Keeping original value.");
                }
            }

            // 3. Duration
            System.out.println("\n3. SHOW DURATION");
            System.out.println("Current: " + selectedRequest.durationMinutes() + " minutes");
            String durationStr = Console.readLine("New duration in minutes (or press Enter to keep current): ");
            try {
                if (durationStr != null && !durationStr.trim().isEmpty()) {
                    int newDuration = Integer.parseInt(durationStr);
                    if (newDuration <= 0) {
                        System.out.println("Duration must be positive. Keeping original value.");
                    } else {
                        proposalData.setDurationMinutes(newDuration);
                    }
                }
            }catch (NumberFormatException e) {
                System.out.println("Invalid duration format. Keeping original value.");
            }

            // 4. Show Description
            System.out.println("\n4. SHOW DESCRIPTION");
            System.out.println("Current: " + selectedRequest.getShowDescription());
            String newDescription = Console.readLine("New description (or press Enter to keep current): ");
            if (newDescription != null && !newDescription.trim().isEmpty()) {
                proposalData.setShowDescription(newDescription);
            }

            // 5. Location Details
            if (Console.readBoolean("\n5. LOCATION - Do you want to modify the show location? (y/N): ")) {
                System.out.println("Current location:");
                System.out.println("  Street: " + selectedRequest.getPlace().street());
                System.out.println("  City: " + selectedRequest.getPlace().city());
                System.out.println("  Zip Code: " + selectedRequest.getPlace().zipCode());
                System.out.println("  Country: " + selectedRequest.getPlace().country());

                String newStreet = Console.readLine("New street (or press Enter to keep current): ");
                String newCity = Console.readLine("New city (or press Enter to keep current): ");
                String newZipCode = Console.readLine("New zip code (or press Enter to keep current): ");
                String newCountry = Console.readLine("New country (or press Enter to keep current): ");

                String finalStreet = (newStreet != null && !newStreet.trim().isEmpty()) ? newStreet.trim() : selectedRequest.getPlace().street();
                String finalCity = (newCity != null && !newCity.trim().isEmpty()) ? newCity.trim() : selectedRequest.getPlace().city();
                String finalZipCode = (newZipCode != null && !newZipCode.trim().isEmpty()) ? newZipCode.trim() : selectedRequest.getPlace().zipCode();
                String finalCountry = (newCountry != null && !newCountry.trim().isEmpty()) ? newCountry.trim() : selectedRequest.getPlace().country();

                proposalData.setPlace(Place.valueOf(finalStreet, finalCity, finalZipCode, finalCountry));
            }

            // 6. Exclusivity Requirements
            System.out.println("\n6. EXCLUSIVITY REQUIREMENTS");
            System.out.println("Current: " + formatExclusivityRequirements(selectedRequest.getExclusivityRequirements()));
            String newExclusivity = Console.readLine("New exclusivity requirements (or press Enter to keep current): ");
            if (newExclusivity != null) { // Allow empty string to clear requirements if desired
                proposalData.setExclusivityRequirements(newExclusivity.trim());
            }


            // 7. Confirmation
            System.out.println("\n" + "=".repeat(60));
            System.out.println("PROPOSAL SUMMARY");
            System.out.println("=".repeat(60));
            System.out.println("Drone Count: " + proposalData.getDroneCount());
            System.out.println("Show Date/Time: " + proposalData.getShowDateTime().format(DATETIME_FORMATTER));
            System.out.println("Duration: " + proposalData.getDurationMinutes() + " minutes");
            System.out.println("Description: " + proposalData.getShowDescription());
            System.out.println("Location: " + formatPlace(proposalData.getPlace()));
            System.out.println("Exclusivity: " + formatExclusivityRequirements(proposalData.getExclusivityRequirements()));
            System.out.println("=".repeat(60));

            boolean confirm = Console.readBoolean("Create proposal with these details? (y/N): ");
            if (!confirm) {
                System.out.println("Proposal creation cancelled.");
                return null;
            }

            return proposalData;

        } catch (Exception e) {
            System.out.println("Error gathering proposal details: " + e.getMessage());
            return null;
        }
    }

    /**
     * Gets current authenticated user for audit trail.
     */
    private CreatedBy getCurrentAuthenticatedUser() {
        try {
            SystemUser currentUser = AuthzRegistry.authorizationService().session()
                    .map(UserSession::authenticatedUser)
                    .orElse(null);

            if (currentUser == null) {
                System.out.println("No authenticated user found. Please login first.");
                return null;
            }

            // Assuming username is the email for CreatedBy
            String userIdentifier = currentUser.username().toString();
            return CreatedBy.valueOf(userIdentifier);

        } catch (Exception e) {
            System.out.println("Error getting authenticated user information: " + e.getMessage());
            return null;
        }
    }

    /**
     * Creates the show proposal with custom details.
     */
    private ShowProposalDTO createProposal(Long showRequestId, ShowProposalCreationDTO proposalData, CreatedBy createdBy) {
        try {
            System.out.println("Creating show proposal...");

            ShowProposalDTO proposal = theController.createShowProposal(
                    showRequestId,
                    createdBy,
                    proposalData
            );

            System.out.println("Show proposal created successfully!");
            return proposal;

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
            return null;
        } catch (IllegalStateException e) {
            System.out.println("Cannot create proposal: " + e.getMessage());
            return null;
        } catch (Exception e) { // Catching broader exceptions from controller/domain
            System.out.println("Unexpected error creating proposal: " + e.getMessage());
            return null;
        }
    }

    /**
     * Displays success message with proposal details.
     */
    private void displaySuccessMessage(ShowProposalDTO proposal) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SHOW PROPOSAL CREATED SUCCESSFULLY");
        System.out.println("=".repeat(60));
        System.out.println("Proposal ID: " + proposal.id);
        System.out.println("Show Request ID: " + proposal.showRequestId);
        System.out.println("Customer VAT: " + proposal.customerVat);
        System.out.println("Customer Name: " + proposal.customerName);
        System.out.println("Total Drone Count: " + proposal.totalDroneCount);
        System.out.println("Status: " + proposal.status);
        System.out.println("Created By: " + proposal.createdBy);
        System.out.println("Creation Date: " + proposal.creationDate);
        System.out.println();
        System.out.println("Show Details:");
        System.out.println("  Location: " + formatPlace(proposal.showPlace));
        System.out.println("  Date/Time: " + formatDateTime(proposal.showTime));
        System.out.println("  Duration: " + formatDuration(proposal.duration));
        System.out.println("  Description: " + proposal.showDescription);
        System.out.println("  Exclusivity Contract: " + formatExclusivityContract(proposal.exclusivityContract));
        if (proposal.droneModelQuantities != null && !proposal.droneModelQuantities.isEmpty()) {
            System.out.println("  Drone Models & Quantities:");
            proposal.droneModelQuantities.forEach((model, qty) ->
                    System.out.println("    - " + model + ": " + qty)
            );
        } else {
            System.out.println("  Drone Models & Quantities: Not specified in this proposal yet.");
        }
    }

    private String formatExclusivityRequirements(Object requirementsObj) {
        if (requirementsObj == null) {
            return "No exclusivity requirements";
        }
        String requirements = requirementsObj.toString().trim();
        return requirements.isEmpty() ? "No exclusivity requirements" : requirements;
    }

    private String formatExclusivityContract(String contractDetails) {
        if (contractDetails == null || contractDetails.trim().isEmpty()) {
            return "No exclusivity contract (no requirements specified)";
        }
        return contractDetails;
    }

    private String formatDateTime(Object timeObj) {
        if (timeObj == null) {
            return "N/A";
        }
        if (timeObj instanceof LocalDateTime) {
            return ((LocalDateTime) timeObj).format(DATETIME_FORMATTER);
        }
        if (timeObj instanceof eapli.shodrone.showrequest.domain.Time) {
            return ((eapli.shodrone.showrequest.domain.Time) timeObj).dateTime().format(DATETIME_FORMATTER);
        }
        return timeObj.toString();
    }

    private String formatPlace(Object placeObj) {
        if (placeObj == null) {
            return "N/A";
        }
        // Assuming Place has a well-defined toString() method
        return placeObj.toString();
    }

    private String formatDuration(Object durationObj) {
        if (durationObj == null) {
            return "N/A";
        }
        if (durationObj instanceof eapli.shodrone.showrequest.domain.Duration) {
            return ((eapli.shodrone.showrequest.domain.Duration) durationObj).minutes() + " minutes";
        }

        return durationObj.toString();
    }
}