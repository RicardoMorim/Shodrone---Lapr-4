package eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.figurecategory.application.EditFigureCategoryController;
import eapli.shodrone.figurecategory.application.EditFigureCategoryControllerImpl;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;

import java.util.ArrayList;
import java.util.List;

/**
 * The type Edit figure category ui.
 */
public class EditFigureCategoryUI extends AbstractUI {

    private final EditFigureCategoryController controller = new EditFigureCategoryControllerImpl();

    @Override
    protected boolean doShow() {
        System.out.println("Edit Figure Category");
        System.out.println("--------------------");

        final Iterable<FigureCategoryDTO> allCategoriesIterable = controller.listAllFigureCategories();
        if (!allCategoriesIterable.iterator().hasNext()) {
            System.out.println("No figure categories found in the catalogue.");
            Console.readLine("\nPress Enter to continue...");
            return false;
        }

        final List<FigureCategoryDTO> allCategories = new ArrayList<>();
        allCategoriesIterable.forEach(allCategories::add);

        final SelectWidget<FigureCategoryDTO> selector = new SelectWidget<>(
                "Select a Figure Category to edit:", allCategories, new FigureCategoryDTOPrinter());
        selector.show();

        final FigureCategoryDTO selectedCategory = selector.selectedElement();

        if (selectedCategory == null) {
            System.out.println("No figure category selected. Aborting.");
            Console.readLine("\nPress Enter to continue...");
            return false;
        }

        System.out.println("\nEditing Category: " + selectedCategory.code + " - " + selectedCategory.name);
        System.out.println("Current FigureDescription: " + (selectedCategory.description != null ? selectedCategory.description : "N/A"));

        String newName = Console.readLine("Enter new name (current: " + selectedCategory.name + ", press Enter to keep):");
        if (newName.isBlank()) {
            newName = selectedCategory.name;
        }

        String newDescription = Console.readLine("Enter new figureDescription (current: " +
                (selectedCategory.description != null ? selectedCategory.description : "N/A") +
                ", press Enter to keep):");
        if (newDescription.isBlank()) {
            newDescription = selectedCategory.description;
        }
        // The controller expects non-null figureDescription, so if it was null and user presses enter, it should remain null thus we pass an empty string
        if (selectedCategory.description == null && newDescription.isBlank()) {
            newDescription = "";
        }


        try {
            FigureCategoryDTO updatedCategory = controller.editFigureCategory(selectedCategory.code, newName, newDescription);
            System.out.println("\nFigure Category updated successfully:");
            System.out.println("Code: " + updatedCategory.code);
            System.out.println("Name: " + updatedCategory.name);
            System.out.println("FigureDescription: " + (updatedCategory.description != null ? updatedCategory.description : "N/A"));
        } catch (IllegalArgumentException e) {
            System.err.println("\nError: Invalid input. " + e.getMessage());
        } catch (IntegrityViolationException e) {
            System.err.println("\nError: Data integrity violation. " + e.getMessage());
        } catch (ConcurrencyException e) {
            System.err.println("\nError: This category was modified by another user. Please try again.");
        } catch (Exception e) {
            System.err.println("\nAn unexpected error occurred: " + e.getMessage());
            // For debugging: e.printStackTrace();
        }

        Console.readLine("\nPress Enter to continue...");
        return false;
    }

    @Override
    public String headline() {
        return "Edit Figure Category";
    }
}