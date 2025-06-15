package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.shodrone.showproposal.application.SendProposalControllerImpl;
import eapli.shodrone.showproposal.domain.ShowProposal;

import java.util.Scanner;

/**
 * The type Send proposal ui.
 */
public class SendProposalUI {
    private final SendProposalControllerImpl controller = new SendProposalControllerImpl();

    /**
     * Show boolean.
     *
     * @return the boolean
     */
    public boolean show() {
        System.out.println("=== Send Show Proposal ===");
        Iterable<ShowProposal> pendingProposals = controller.listPendingProposals();

        if (!pendingProposals.iterator().hasNext()) {
            System.out.println("No pending proposals available.");
            return false;
        }

        System.out.println("Select a proposal to send:");
        int index = 1;

        for (ShowProposal proposal : pendingProposals) {
            System.out.printf("%d. Proposal ID: %d, Customer: %s%n", index++, proposal.identity(), proposal.getCustomerVat());
        }

        Scanner scanner = new Scanner(System.in);
        int selectedIndex = scanner.nextInt();

        if (selectedIndex < 1 || selectedIndex > index) {
            System.out.println("Error: Invalid index. Please select a valid proposal.");
            return false;
        }

        try {
            ShowProposal selectedProposal = controller.getProposalByIndex(pendingProposals, selectedIndex-1);
            controller.sendProposalToCustomer(selectedProposal);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return false;
    }
}