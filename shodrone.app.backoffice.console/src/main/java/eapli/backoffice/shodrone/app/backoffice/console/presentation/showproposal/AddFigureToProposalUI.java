package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.drone.domain.DroneType;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.showproposal.application.AddFigureToProposalController;
import eapli.shodrone.showproposal.application.AddFigureToProposalControllerImpl;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * The type Add figure to proposal ui.
 */
public class AddFigureToProposalUI extends AbstractUI {

    private final AddFigureToProposalController controller = new AddFigureToProposalControllerImpl();

    @Override
    protected boolean doShow() {
        try {

            // 1. List proposals eligible for adding figures
            Iterable<ShowProposalDTO> proposals = controller.listAvailableProposalsForFigureAddition();
            if (!proposals.iterator().hasNext()) {
                System.out.println("No available proposals found for figure addition.");
                return false;
            }

            // 2. Select proposal
            ShowProposalDTO selectedProposal = selectProposal(proposals);
            if (selectedProposal == null) {
                System.out.println("No proposal selected. Operation cancelled.");
                return false;
            }

            // 3. List available figures
            Iterable<Figure> figures = controller.listActiveFigures();
            if (!figures.iterator().hasNext()) {
                System.out.println("No available figures to add.");
                return false;
            }

            // 4. Select figure
            Figure selectedFigure = selectFigure(figures);
            if (selectedFigure == null) {
                System.out.println("No figure selected. Operation cancelled.");
                return false;
            }

            // 5. Get required drone types for the selected figure
            System.out.println("getting types");
            Set<DroneType> requiredDroneTypes = controller.getRequiredDroneTypesForFigure(selectedFigure.code());
            if (requiredDroneTypes.isEmpty()) {
                System.out.println("Selected figure does not require any drone types.");
                return false;
            }
            System.out.println("Listing availalbeModels");
            // 6. List available drone models
            Iterable<DroneModel> availableModels = controller.listAvailableDroneModels();

            // 7. Prompt user to map each drone type to a model
            Map<String, String> mapping = new HashMap<>();
            for (DroneType droneType : requiredDroneTypes) {
                System.out.println("\nSelect a drone model for drone type: " + droneType.type());
                SelectWidget<DroneModel> modelSelector = new SelectWidget<>(
                        "Available Models:",
                        availableModels,
                        m -> System.out.println("Model: " + m.identity())
                );
                modelSelector.show();
                DroneModel selectedModel = modelSelector.selectedElement();
                if (selectedModel == null) {
                    System.out.println("No model selected for type " + droneType.type() + ". Operation cancelled.");
                    return false;
                }
                mapping.put(droneType.type(), selectedModel.identity());
            }

            // 8. Confirm and add
            System.out.println("You are about to add figure " + selectedFigure.code() + " to proposal " + selectedProposal.id);
            boolean confirm = Console.readBoolean("Proceed? (y/n): ");
            if (!confirm) {
                System.out.println("Operation cancelled.");
                return false;
            }

            ShowProposalDTO result = controller.addFigureToProposal(selectedProposal.id, selectedFigure.code(), mapping);

            int position = Integer.parseInt(result.position) ;

            System.out.println("✅ Figure added successfully!");
            System.out.println("Figure: " + selectedFigure.code() + " (" + selectedFigure.description() + ")");
            System.out.println("Added to proposal: " + result.id);
            System.out.println("Position in sequence: " + position);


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