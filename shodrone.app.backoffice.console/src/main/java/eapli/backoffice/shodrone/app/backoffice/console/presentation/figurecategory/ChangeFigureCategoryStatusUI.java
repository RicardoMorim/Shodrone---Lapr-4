package eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.figurecategory.application.FigureCategoryController;
import eapli.shodrone.figurecategory.application.FigureCategoryControllerImpl;
import eapli.shodrone.figurecategory.domain.CategoryStatus;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * The type Change figure category status ui.
 */
public class ChangeFigureCategoryStatusUI extends AbstractUI {

    private final FigureCategoryController controller = new FigureCategoryControllerImpl();

    @Override
    protected boolean doShow() {
        System.out.println(headline());
        System.out.println("------------------------------------");

        final Iterable<FigureCategoryDTO> allCategoriesIterable = controller.listAllFigureCategories();
        final List<FigureCategoryDTO> allCategories = new ArrayList<>();
        allCategoriesIterable.forEach(allCategories::add);

        if (allCategories.isEmpty()) {
            System.out.println("No figure categories found in the system.");
            Console.readLine("\nPress Enter to continue...");
            return false;
        }

        // Display categories with their status for selection
        System.out.println("\nAvailable Figure Categories:");
        // Using a custom printer for SelectWidget that shows status
        final SelectWidget<FigureCategoryDTO> categorySelector = new SelectWidget<>(
                "Select a Figure Category:",
                allCategories,
                dto -> System.out.printf("%s - %s (Status: %s)", dto.code, dto.name, dto.status.equals(CategoryStatus.ACTIVE.toString()) ? "ACTIVE" : "INACTIVE")
        );
        categorySelector.show();
        final FigureCategoryDTO selectedCategory = categorySelector.selectedElement();

        if (selectedCategory == null) {
            System.out.println("No category selected. Aborting.");
            Console.readLine("\nPress Enter to continue...");
            return false;
        }

        System.out.println("\nSelected Category: " + selectedCategory.name + " (Current Status: " + (selectedCategory.status.equals(CategoryStatus.ACTIVE.toString()) ? "ACTIVE" : "INACTIVE") + ")");

        System.out.println("\nChoose an action:");
        System.out.println("1. Activate Category");
        System.out.println("2. Deactivate Category");
        System.out.println("0. Cancel");
        final int action = Console.readOption(1, 2, 0);

        try {
            FigureCategoryDTO updatedCategory = null;
            switch (action) {
                case 1: // Activate
                    if (selectedCategory.status.equals(CategoryStatus.ACTIVE.toString())) {
                        System.out.println("Category '" + selectedCategory.name + "' is already active.");
                    } else {
                        updatedCategory = controller.activateFigureCategory(selectedCategory.code);
                        System.out.println("\nSuccessfully activated category:");
                    }
                    break;
                case 2: // Deactivate
                    if (!selectedCategory.status.equals(CategoryStatus.ACTIVE.toString())) {
                        System.out.println("Category '" + selectedCategory.name + "' is already inactive.");
                    } else {
                        updatedCategory = controller.deactivateFigureCategory(selectedCategory.code);
                        System.out.println("\nSuccessfully deactivated category:");
                    }
                    break;
                case 0: // Cancel
                    System.out.println("Operation cancelled.");
                    return false;
                default:
                    System.out.println("Invalid option.");
                    return false;
            }

            if (updatedCategory != null) {
                // Using the DTO printer for a consistent display format
                FigureCategoryDTOPrinter printer = new FigureCategoryDTOPrinter();
                printer.visit(updatedCategory); // This will print code, name, and figureDescription
                // Additionally print status and last altered date as the standard printer might not include them
                System.out.printf("Status: %s%n", updatedCategory.status.equals(CategoryStatus.ACTIVE.toString()) ? "ACTIVE" : "INACTIVE");
                System.out.printf("Last Altered: %s%n", updatedCategory.statusAlterationDate != null ? updatedCategory.statusAlterationDate : "N/A");
            }

        } catch (NoSuchElementException e) {
            System.err.println("\nError: " + e.getMessage() + " The category might have been removed by another user.");
        } catch (IllegalStateException e) {
            System.err.println("\nError: " + e.getMessage() + " (This usually means the category was already in the desired state or a business rule was violated).");
        } catch (IllegalArgumentException e) {
            System.err.println("\nError: Invalid data provided. " + e.getMessage());
        } catch (ConcurrencyException e) {
            System.err.println("\nError: The data was modified by another user. Please try again. " + e.getMessage());
        } catch (Exception e) {
            System.err.println("\nAn unexpected error occurred: " + e.getMessage());
            // e.printStackTrace(); // For debugging
        }

        Console.readLine("\nPress Enter to continue...");
        return false;
    }

    @Override
    public String headline() {
        return "Change Figure Category Status";
    }
}