package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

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


public class ManageDronesInProposalUI extends AbstractUI {

    private static final int EXIT_OPTION = 0;
    private static final int ADD_DRONE_OPTION = 1;
    private static final int REMOVE_DRONE_OPTION = 2;

    private final AddDroneToProposalController addController = new AddDroneToProposalControllerImpl();
    private final RemoveDroneFromProposalController removeController = new RemoveDroneFromProposalControllerImpl();

    @FunctionalInterface
    interface ValuePrinter<T> {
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
            return false; // Mensagem já impressa em selectProposal
        }

        boolean manageThisProposal = true;
        while (manageThisProposal) {
            try {
                // selectedProposal é atualizado abaixo após cada operação bem-sucedida
                displayProposalInfoWithDrones(selectedProposal);

                final int option = showOperationsMenu(selectedProposal);

                switch (option) {
                    case EXIT_OPTION:
                        manageThisProposal = false;
                        break;
                    case ADD_DRONE_OPTION:
                        ShowProposalDTO updatedAfterAdd = handleAddDroneModel(selectedProposal);
                        if (updatedAfterAdd != null) {
                            selectedProposal = updatedAfterAdd; // Atualiza selectedProposal com o DTO retornado
                        }
                        break;
                    case REMOVE_DRONE_OPTION:
                        ShowProposalDTO updatedAfterRemove = handleRemoveDroneModel(selectedProposal);
                        if (updatedAfterRemove != null) {
                            selectedProposal = updatedAfterRemove; // Atualiza selectedProposal com o DTO retornado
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
        System.out.println(ADD_DRONE_OPTION + " - Add drones to Proposal");
        System.out.println(REMOVE_DRONE_OPTION + " - Remove drones from Proposal");
        System.out.println(EXIT_OPTION + " - Exit to main menu");

        return Console.readInteger("Select an option: ");
    }

    private ShowProposalDTO selectProposal() {
        Iterable<ShowProposalDTO> proposals;
        try {
            // Pode usar addController ou removeController, ambos devem listar propostas pendentes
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
        // Cabeçalho: ID, VAT Client, Total Drones, Status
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

        final ValuePrinter<ShowProposalDTO> printer = p -> String.format("#%d - Client: %s (Total Drones: %d, Status: %s)",
                p.id, p.customerVat, p.totalDroneCount, p.status);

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
        System.out.println("Number of drones: " + proposal.totalDroneCount); // Este valor é do DTO atualizado
        System.out.println("Model and quantity:");
        if (proposal.droneModelQuantities != null && !proposal.droneModelQuantities.isEmpty()) {
            proposal.droneModelQuantities.forEach((model, qty) ->
                    System.out.println("  - " + model + ": " + qty));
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

            if (newTotalQuantity <= 0) {
                System.out.println("Desired quantity must be positive. No changes made.");
                return currentProposal;
            }

            // O controlador retorna o DTO atualizado
            ShowProposalDTO updatedProposal = addController.addDroneModelToProposal(currentProposal.id, selectedModel.identity(), newTotalQuantity);
            System.out.println("Drones for model " + selectedModel.identity() + " updated to quantity " + newTotalQuantity + " successfully.");
            return updatedProposal; // Retorna o DTO atualizado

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

            // O controlador retorna o DTO atualizado
            ShowProposalDTO updatedProposal = removeController.removeDroneQuantityFromProposal(currentProposal.id, modelNameToRemove, quantityToRemove);
            System.out.println(quantityToRemove + " drones of model " + modelNameToRemove + " removed successfully.");
            return updatedProposal; // Retorna o DTO atualizado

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
        System.out.println("\n=== Drone Inventory ===");
        Map<DroneModel, Integer> inventory;
        try {
            inventory = addController.getInventoryCount();
        } catch (Exception e) {
            System.err.println("Error fetching inventory: " + e.getMessage());
            return;
        }

        if (inventory.isEmpty()) {
            System.out.println("No drones available in the inventory.");
            return;
        }
        System.out.printf("%-25s %-15s%n", "Model", "Available Quantity");
        System.out.println("-".repeat(45));
        for (Map.Entry<DroneModel, Integer> entry : inventory.entrySet()) {
            System.out.printf("%-25s %-15d%n", entry.getKey().identity(), entry.getValue());
        }
    }

    private DroneModel selectDroneModelFromInventory() {
        Iterable<DroneModel> models;
        try {
            models = addController.listAvailableDroneModels();
        } catch (Exception e) {
            System.err.println("Error fetching drone models: " + e.getMessage());
            return null;
        }

        if (!models.iterator().hasNext()) {
            System.out.println("No drone models available in the inventory.");
            return null;
        }
        final SelectWidget<DroneModel> selector = new SelectWidget<>(
                "\nSelect a drone model to update", models, DroneModel::identity);
        selector.show();
        return selector.selectedElement();
    }

    private String selectDroneModelFromProposal(Map<String, Integer> droneModelsInProposal) {
        List<String> modelNames = new ArrayList<>(droneModelsInProposal.keySet());
        if (modelNames.isEmpty()){
            System.out.println("No drone models currently in this proposal to remove.");
            return null;
        }

        System.out.println("\nSelect a drone model to remove:");
        final ValuePrinter<String> printer = modelName -> modelName + " (Quantity: " + droneModelsInProposal.get(modelName) + ")";
        final SelectWidget<String> selector = new SelectWidget<>(
                "Models in proposal:",
                modelNames,
                printer::print
        );
        selector.show();
        return selector.selectedElement();
    }

    private int inputQuantityForAdd(DroneModel model, int currentQuantityInProposal) {
        Map<DroneModel, Integer> inventory = addController.getInventoryCount();
        int systemAvailable = inventory.getOrDefault(model, 0);


        System.out.println("\nSelected model for addition: " + model.identity());
        System.out.println("Currently in proposal: " + currentQuantityInProposal);
        System.out.println("Total in the system for this model: " + systemAvailable);

        if (systemAvailable == 0) {
            System.out.println("This model is currently out of stock in the system.");
            // A lógica do controlador irá impedir a adição se a quantidade desejada exceder a disponível.
        }

        int desiredTotalQuantity = -1;
        while (desiredTotalQuantity < 0) {
            String input = Console.readLine("Enter the new TOTAL quantity for model '" + model.identity() +
                    "' in this proposal (current: " + currentQuantityInProposal + ", system available: " + systemAvailable + "): ");
            try {
                desiredTotalQuantity = Integer.parseInt(input);
                if (desiredTotalQuantity < 0) {
                    System.out.println("Quantity cannot be negative. Please enter a valid number.");
                }
                // A validação contra systemAvailable é feita pelo controlador.
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                desiredTotalQuantity = -1;
            }
        }
        return desiredTotalQuantity;
    }
}