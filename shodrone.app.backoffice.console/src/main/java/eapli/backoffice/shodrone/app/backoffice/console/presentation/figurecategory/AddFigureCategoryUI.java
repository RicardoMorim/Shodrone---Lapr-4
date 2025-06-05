package eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figurecategory.application.AddFigureCategoryController;
import eapli.shodrone.figurecategory.application.AddFigureCategoryControllerImpl;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;

/**
 * The type Add figure category ui.
 */
public class AddFigureCategoryUI extends AbstractUI {
    private final AddFigureCategoryController controller = new AddFigureCategoryControllerImpl();
    private final FigureCategoryDTOPrinter printer = new FigureCategoryDTOPrinter();

    @Override
    protected boolean doShow() {
        System.out.println("Add New Figure Category");
        System.out.println("-----------------------");
        final String code = Console.readLine("Category Code (e.g., FCAT-001):");
        final String name = Console.readLine("Category Name (e.g., Animals):");
        final String description = Console.readLine("FigureDescription (optional):");

        try {
            FigureCategoryDTO newCategory = controller.addFigureCategory(code, name, description);
            System.out.println("\nFigure Category added successfully:");
            System.out.println(printer.getHeader());
            printer.visit(newCategory);
        } catch (IllegalArgumentException e) {
            System.err.println("\nError: Invalid data. " + e.getMessage());
        } catch (IntegrityViolationException e) {
            if (e.getMessage() != null && e.getMessage().toLowerCase().contains("category_name")) {
                System.err.println("\nError: A category with this name already exists.");
            } else {
                System.err.println("\nError: " + e.getMessage());
            }
        } catch (ConcurrencyException e) {
            System.err.println("\nError: The data was modified by another user. Please try again.");
        } catch (Exception e) {
            System.err.println("\nAn unexpected error occurred: " + e.getMessage());
        }
        Console.readLine("\nPress Enter to continue...");
        return false;
    }

    @Override
    public String headline() {
        return "Add Figure Category";
    }
}