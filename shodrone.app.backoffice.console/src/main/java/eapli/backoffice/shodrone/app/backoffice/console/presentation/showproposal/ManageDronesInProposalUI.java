package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.drone.DroneModelPrinter;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.util.DTOPrinter;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.drone.application.AddDroneToProposalController;
import eapli.shodrone.drone.application.AddDroneToProposalControllerImpl;
import eapli.shodrone.drone.application.RemoveDroneFromProposalController;
import eapli.shodrone.drone.application.RemoveDroneFromProposalControllerImpl;
import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * The type Manage drones in proposal ui.
 */
public class ManageDronesInProposalUI extends AbstractUI {

    private static final int EXIT_OPTION = 0;
    private static final int ADD_DRONE_OPTION = 1;
    private static final int REMOVE_DRONE_OPTION = 2;

    private final AddDroneToProposalController addController = new AddDroneToProposalControllerImpl();
    private final RemoveDroneFromProposalController removeController = new RemoveDroneFromProposalControllerImpl();

    /**
     * The interface Value printer.
     *
     * @param <T> the type parameter
     */
    @FunctionalInterface
    interface ValuePrinter<T> {
        /**
         * Print string.
         *
         * @param value the value
         * @return the string
         */
        String print(T value);
    }

    @Override
    public String headline() {
        return "Manage Drones in Show Proposal";
    }

    @Override
    protected boolean doShow() {
        ShowProposalDTO selectedProposal = selectProposal();
        if (selectedProposal == null) {
            return false;
        }

        boolean manageThisProposal = true;
        while (manageThisProposal) {
            try {
                displayProposalInfoWithDrones(selectedProposal);

                final int option = showOperationsMenu(selectedProposal);

                switch (option) {
                    case EXIT_OPTION:
                        manageThisProposal = false;
                        break;
                    case ADD_DRONE_OPTION:
                        ShowProposalDTO updatedAfterAdd = handleAddDroneModel(selectedProposal);
                        if (updatedAfterAdd != null) {
                            selectedProposal = updatedAfterAdd;
                        }
                        break;
                    case REMOVE_DRONE_OPTION:
                        ShowProposalDTO updatedAfterRemove = handleRemoveDroneModel(selectedProposal);
                        if (updatedAfterRemove != null) {
                            selectedProposal = updatedAfterRemove;
                        }
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                        break;
                }
            } catch (NoSuchElementException e) {
                System.err.println("Selection error: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("An unexpected error occurred: " + e.getMessage());
            }
        }
        return true;
    }

    private int showOperationsMenu(ShowProposalDTO proposal) {
        System.out.println("\nManage drones in #" + proposal.id);
        System.out.println("===========================================");
        System.out.println(ADD_DRONE_OPTION + " - Add/Update drones in Proposal");
        System.out.println(REMOVE_DRONE_OPTION + " - Remove drones from Proposal");
        System.out.println(EXIT_OPTION + " - Exit to main menu");

        return Console.readInteger("Select an option: ");
    }

    private ShowProposalDTO selectProposal() {
        Iterable<ShowProposalDTO> proposals;
        try {
            proposals = addController.listProposalsForDroneAddition();
        } catch (Exception e) {
            System.err.println("Error fetching proposals: " + e.getMessage());
            return null;
        }

        if (!proposals.iterator().hasNext()) {
            System.out.println("No proposals available for updating.");
            return null;
        }

        System.out.println("\nAvailable proposals:");
        System.out.printf("%-5s %-20s %-15s %-15s%n", "ID", "VAT Client", "Total Drones", "Status");
        System.out.println("-".repeat(60));

        List<ShowProposalDTO> proposalList = new ArrayList<>();
        proposals.forEach(p -> {
            proposalList.add(p);
            System.out.printf("%-5d %-20s %-15d %-15s%n",
                    p.id, p.customerVat, p.totalDroneCount, p.status);
        });

        if (proposalList.isEmpty()) {
            System.out.println("No available proposals.");
            return null;
        }

        final DTOPrinter<ShowProposalDTO> printer = new ShowProposalDTOPrinter();

        final SelectWidget<ShowProposalDTO> selector = new SelectWidget<>(
                "\nSelect a proposal to update the number of drones:",
                proposalList,
                printer::print
        );

        selector.show();
        return selector.selectedElement();
    }

    private void displayProposalInfoWithDrones(ShowProposalDTO proposal) {
        System.out.println("\n=== Proposal details (#" + proposal.id + ") ===");
        System.out.println("Client VAT: " + proposal.customerVat);
        System.out.println("Status: " + proposal.status);
        System.out.println("Total number of drones: " + proposal.totalDroneCount);
        System.out.println("Drone models and quantities:");
        if (proposal.droneModelQuantities != null && !proposal.droneModelQuantities.isEmpty()) {
            proposal.droneModelQuantities.forEach((model, qty) ->
                    System.out.println("  - " + model + ": " + qty + " drones"));
        } else {
            System.out.println("  No drones assigned to this proposal yet.");
        }
        System.out.println("===================================");
    }

    private ShowProposalDTO handleAddDroneModel(ShowProposalDTO currentProposal) {
        try {
            displayInventoryInfo();
            DroneModel selectedModel = selectDroneModelFromInventory();
            if (selectedModel == null) {
                return currentProposal;
            }

            int currentQuantityInProposal = currentProposal.droneModelQuantities.getOrDefault(selectedModel.identity(), 0);
            int newTotalQuantity = inputQuantityForAdd(selectedModel, currentQuantityInProposal);

            if (newTotalQuantity < 0) {
                System.out.println("Quantity cannot be negative. No changes made.");
                return currentProposal;
            }

            ShowProposalDTO updatedProposal = addController.addDroneModelToProposal(
                    currentProposal.id, selectedModel.identity(), newTotalQuantity);

            if (newTotalQuantity == 0) {
                System.out.println("Drone model " + selectedModel.identity() + " removed from proposal successfully.");
            } else {
                System.out.println("Drones for model " + selectedModel.identity() + " updated to quantity " + newTotalQuantity + " successfully.");
            }
            return updatedProposal;

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (NoSuchElementException e) {
            System.err.println("Input/Selection error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An unexpected error occurred while adding drones: " + e.getMessage());
        }
        return currentProposal;
    }

    private ShowProposalDTO handleRemoveDroneModel(ShowProposalDTO currentProposal) {
        try {
            if (currentProposal.droneModelQuantities == null || currentProposal.droneModelQuantities.isEmpty()) {
                System.out.println("No drones to remove from this proposal.");
                return currentProposal;
            }

            String modelNameToRemove = selectDroneModelFromProposal(currentProposal.droneModelQuantities);
            if (modelNameToRemove == null) {
                return currentProposal;
            }

            int currentQuantity = currentProposal.droneModelQuantities.getOrDefault(modelNameToRemove, 0);
            if (currentQuantity == 0) {
                System.out.println("Model " + modelNameToRemove + " is not in the proposal or has quantity 0.");
                return currentProposal;
            }

            int quantityToRemove = Console.readInteger("Enter quantity of " + modelNameToRemove + " to remove (current: " + currentQuantity + ", enter 0 for no change, max " + currentQuantity + "): ");

            if (quantityToRemove < 0) {
                System.out.println("Quantity to remove cannot be negative. No changes made.");
                return currentProposal;
            }
            if (quantityToRemove == 0) {
                System.out.println("No quantity specified for removal. No changes made.");
                return currentProposal;
            }
            if (quantityToRemove > currentQuantity) {
                System.out.println("Cannot remove " + quantityToRemove + " drones. Only " + currentQuantity + " are in the proposal for this model. No changes made.");
                return currentProposal;
            }

            ShowProposalDTO updatedProposal = removeController.removeDroneQuantityFromProposal(
                    currentProposal.id, modelNameToRemove, quantityToRemove);
            System.out.println(quantityToRemove + " drones of model " + modelNameToRemove + " removed successfully.");
            return updatedProposal;

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (NoSuchElementException e) {
            System.err.println("Input/Selection error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An unexpected error occurred while removing drones: " + e.getMessage());
        }
        return currentProposal;
    }

    private void displayInventoryInfo() {
        System.out.println("\n=== DRONE INVENTORY ===");
        Map<DroneModel, Integer> inventory = addController.getInventoryCount();

        System.out.printf("%-20s %-15s%n", "Model", "Available");
        System.out.println("-".repeat(40));

        for (Map.Entry<DroneModel, Integer> entry : inventory.entrySet()) {
            System.out.printf("%-20s %-15d%n",
                    entry.getKey().identity(), entry.getValue());
        }
    }

    private DroneModel selectDroneModelFromInventory() {
        Iterable<DroneModel> models = addController.listAvailableDroneModels();

        DroneModelPrinter printer = new DroneModelPrinter();
        final SelectWidget<DroneModel> selector = new SelectWidget<>(
                "Select a drone model:",
                models,
                printer::print
        );

        selector.show();
        return selector.selectedElement();
    }

    private String selectDroneModelFromProposal(Map<String, Integer> droneModelsInProposal) {
        List<String> modelNames = new ArrayList<>(droneModelsInProposal.keySet());

        System.out.println("\nDrone models currently in proposal:");
        for (int i = 0; i < modelNames.size(); i++) {
            String modelName = modelNames.get(i);
            int quantity = droneModelsInProposal.get(modelName);
            System.out.println((i + 1) + ". " + modelName + " (" + quantity + " drones)");
        }

        int choice = Console.readInteger("Select a model to remove drones from (1-" + modelNames.size() + "): ");

        if (choice < 1 || choice > modelNames.size()) {
            System.out.println("Invalid choice.");
            return null;
        }

        return modelNames.get(choice - 1);
    }

    private int inputQuantityForAdd(DroneModel model, int currentQuantityInProposal) {
        Map<DroneModel, Integer> inventory = addController.getInventoryCount();
        int available = inventory.getOrDefault(model, 0);

        System.out.println("\nSelected model: " + model.identity());
        System.out.println("Available in inventory: " + available);
        System.out.println("Currently in proposal: " + currentQuantityInProposal);

        String input = Console.readLine("Enter new total quantity for this model (0 to remove, max " + available + "): ");

        try {
            int quantity = Integer.parseInt(input);
            if (quantity < 0 || quantity > available) {
                System.out.println("Invalid quantity. Must be between 0 and " + available);
                return -1;
            }
            return quantity;
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
            return -1;
        }
    }
}