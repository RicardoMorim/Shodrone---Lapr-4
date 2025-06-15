package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;


import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;

import eapli.shodrone.showproposal.application.AcceptShowProposalControllerImpl;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.Collection;

/**
 * The type Accept show proposal ui.
 */
public class AcceptShowProposalUI extends AbstractUI {

    private static final Logger LOGGER = LogManager.getLogger(AcceptShowProposalUI.class);

    private final AcceptShowProposalControllerImpl theController = new AcceptShowProposalControllerImpl();

    @Override
    protected boolean doShow() {
        final String customerVat = Console.readLine("Enter Customer VAT number:");
        if (customerVat.trim().isEmpty()) {
            System.out.println("Customer VAT cannot be empty.");
            return false;
        }

        System.out.println("Listing show proposals for customer VAT: " + customerVat);

        final Iterable<ShowProposalDTO> acceptedRequestsIterable = this.theController.listAcceptedShowRequestsByClient(customerVat);

        if (!acceptedRequestsIterable.iterator().hasNext()) {
            System.out.println("No accepted show requests found for this customer, or customer not found.");
            return false;
        }

        final Collection<ShowProposalDTO> acceptedRequests = new ArrayList<>();

        for (ShowProposalDTO dto : acceptedRequestsIterable) {
            acceptedRequests.add(dto);
        }

        ShowProposalDTOPrinter dtoPrinter = new ShowProposalDTOPrinter();

        final SelectWidget<ShowProposalDTO> selector = new SelectWidget<>(
                "Select a Show Proposal to accept:",
                acceptedRequests,
                dtoPrinter::print
        );
        selector.show();

        final ShowProposalDTO selectedProposals = selector.selectedElement();

        if (selectedProposals != null) {
            System.out.println("\nYou selected Show Proposal ID: " + selectedProposals.id);
            System.out.println("Client: " + selectedProposals.customerVat);
            System.out.println("FigureDescription: " + selectedProposals.showDescription);


            try {
                // Pass the ID from the DTO's id() method
                this.theController.initiateShowCreationFromShowPoposal(selectedProposals);
                System.out.println("\nShow Proposal accepted. Show creation has been initiated and will be processed.");

            } catch (final IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
                LOGGER.warn("Error accepting show proposal: {}", e.getMessage());
            } catch (final ConcurrencyException | IntegrityViolationException e) {
                System.out.println("Database error: A concurrency or integrity issue occurred. Please try again.");
                LOGGER.error("Database error while accepting show proposal.");
            } catch (final Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
                LOGGER.error("Unexpected error in AcceptShowProposalUI.");
            }
        } else {
            System.out.println("No show proposal selected.");
        }
        return false;
    }

    @Override
    public String headline() {
        return "Accept Show Proposal and Create Show";
    }
}
