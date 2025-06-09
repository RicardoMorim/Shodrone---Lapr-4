package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserSession;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.showproposal.application.AddFigureToProposalController;
import eapli.shodrone.showproposal.application.AddFigureToProposalControllerImpl;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;


import java.util.Map;

public class AddFigureToProposalUI extends AbstractUI {

    private final AddFigureToProposalController controller = new AddFigureToProposalControllerImpl();

    @Override
    protected boolean doShow() {
        try {
            // 1. Get current authenticated user
            SystemUser user = AuthzRegistry.authorizationService().session()
                    .map(UserSession::authenticatedUser)
                    .orElse(null);
            if (user == null) {
                System.out.println("No authenticated user found. Please login first.");
                return false;
            }

            // 2. List proposals eligible for adding figures
            Iterable<ShowProposalDTO> proposals = controller.listAvailableProposalsForFigureAddition();
            if (!proposals.iterator().hasNext()) {
                System.out.println("No available proposals found for figure addition.");
                return false;
            }

            // 3. Select proposal
            ShowProposalDTO selectedProposal = selectProposal(proposals);
            if (selectedProposal == null) {
                System.out.println("No proposal selected. Operation cancelled.");
                return false;
            }

            // 4. List available figures
            Iterable<Figure> figures = controller.listActiveFigures();
            if (!figures.iterator().hasNext()) {
                System.out.println("No available figures to add.");
                return false;
            }

            // 5. Select figure
            Figure selectedFigure = selectFigure(figures);
            if (selectedFigure == null) {
                System.out.println("No figure selected. Operation cancelled.");
                return false;
            }

            /* 6. Input mapping (simulate with a placeholder, adapt as needed)
            Map<String, String> mapping = controller.inputDroneTypeToModelMapping(selectedFigure, selectedProposal);
            */

            // 7. Confirm and add
            System.out.println("You are about to add figure " + selectedFigure.code() + " to proposal " + selectedProposal.id);
            boolean confirm = Console.readBoolean("Proceed? (y/n): ");
            if (!confirm) {
                System.out.println("Operation cancelled.");
                return false;
            }

            //ShowProposalDTO result = controller.addFigureToProposal(selectedProposal.id, selectedFigure.code(), mapping);
            //System.out.println("Figure added successfully at position: " + result.position);

        } catch (Exception e) {
            System.out.println("Error adding figure to proposal: " + e.getMessage());
            return false;
        }
        return true;
    }

    @Override
    public String headline() {
        return "Add Figure to Proposal (US312)";
    }

    private ShowProposalDTO selectProposal(Iterable<ShowProposalDTO> proposals) {
        System.out.println("\nProposals Available to Add Figures:");
        final SelectWidget<ShowProposalDTO> selector = new SelectWidget<>(
                "Select a Proposal:",
                proposals,
                p -> System.out.println("ID: " + p.id + " | Customer: " + p.customerVat + " | Status: " + p.status)
        );
        selector.show();
        return selector.selectedElement();
    }

    private Figure selectFigure(Iterable<Figure> figures) {
        System.out.println("\nAvailable Figures:");
        final SelectWidget<Figure> selector = new SelectWidget<>(
                "Select a Figure:",
                figures,
                f -> System.out.println("Code: " + f.code() + " | Description: " + f.description())
        );
        selector.show();
        return selector.selectedElement();
    }
}