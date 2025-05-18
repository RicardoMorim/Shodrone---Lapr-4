package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.util.ShowRequestDTOPrinter;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.showProposal.Application.AcceptShowRequestController;
import eapli.shodrone.showProposal.Application.AcceptShowRequestFactory;
import eapli.shodrone.showProposal.domain.ExclusivityContract;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AcceptShowRequestUI extends AbstractUI {
    private static final Logger LOGGER = LogManager.getLogger(AcceptShowRequestUI.class);

    private final AcceptShowRequestController theController = AcceptShowRequestFactory.build();

    @Override
    protected boolean doShow() {
        final String customerVat = Console.readLine("Enter Customer VAT number:");
        if (customerVat.trim().isEmpty()) {
            System.out.println("Customer VAT cannot be empty.");
            return false;
        }

        System.out.println("Listing pending show requests for customer VAT: " + customerVat);
        // This controller method will need to be created/updated
        final Iterable<ShowRequestDTO> pendingRequests = this.theController.listPendingShowRequestsByClient(customerVat);

        if (!pendingRequests.iterator().hasNext()) {
            System.out.println("No pending show requests found for this customer, or customer not found.");
            return false;
        }

        final SelectWidget<ShowRequestDTO> selector = new SelectWidget<>(
                "Select a Show Request to accept for proposal:",
                pendingRequests,
                new ShowRequestDTOPrinter()::print
        );
        selector.show();

        final ShowRequestDTO selectedRequest = selector.selectedElement();

        if (selectedRequest != null) {
            // Use the explicit methods from ShowRequestDTO
            System.out.println("\nYou selected Show Request ID: " + selectedRequest.id());
            System.out.println("Client: " + selectedRequest.customerVat());
            System.out.println("FigureDescription: " + selectedRequest.showDescription());

            final String exclusivityDetails = Console.readLine("Enter initial exclusivity contract details for the proposal:");

            if (exclusivityDetails.trim().isEmpty()) {
                System.out.println("Exclusivity contract details cannot be empty. Operation cancelled.");
                return false;
            }

            try {
                // Pass the ID from the DTO's id() method
                this.theController.initiateProposalCreationForShowRequest(selectedRequest.id(), ExclusivityContract.valueOf(exclusivityDetails));
                System.out.println("\nShow Request accepted. Proposal creation has been initiated and will be processed.");

            } catch (final IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
                LOGGER.warn("Error accepting show request: {}", e.getMessage(), e);
            } catch (final ConcurrencyException | IntegrityViolationException e) {
                System.out.println("Database error: A concurrency or integrity issue occurred. Please try again.");
                LOGGER.error("Database error while accepting show request.", e);
            } catch (final Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
                LOGGER.error("Unexpected error in AcceptShowRequestUI.", e);
            }
        } else {
            System.out.println("No show request selected.");
        }
        return false;
    }

    @Override
    public String headline() {
        return "Accept Show Request and Create Proposal";
    }
}