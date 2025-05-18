package eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figurecategory.application.FigureCategoryController;
import eapli.shodrone.figurecategory.application.FigureCategoryControllerImpl;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The type List all figure categories ui.
 */
public class ListAllFigureCategoriesUI extends AbstractUI {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListAllFigureCategoriesUI.class);
    private final FigureCategoryController controller = new FigureCategoryControllerImpl();

    @Override
    protected boolean doShow() {
        System.out.println("List All Figure Categories");
        System.out.println("--------------------------");

        try {
            Iterable<FigureCategoryDTO> categories = controller.listAllFigureCategories();

            if (!categories.iterator().hasNext()) {
                System.out.println("\nNo figure categories found in the system.");
            } else {
                System.out.println("\nAll Figure Categories:");
                // Using a simple iteration and DTO's toString.
                // For a more structured table, you might use a ListWidget or manual formatting.
                // Example header:
                System.out.printf("%-15s | %-30s | %-50s | %-10s%n", "Code", "Name", "FigureDescription", "Status");
                System.out.println(new String(new char[110]).replace("\0", "-")); // Separator line

                for (final FigureCategoryDTO dto : categories) {
                    // Use the DTO fields directly for more control over formatting
                    System.out.printf("%-15s | %-30s | %-50s | %-10s%n",
                            dto.code,
                            dto.name,
                            dto.description != null ? dto.description : "N/A",
                            dto.status); // status is now part of DTO
                }
            }
        } catch (eapli.framework.infrastructure.authz.application.exceptions.UnauthorizedException e) {
            LOGGER.warn("Unauthorized attempt to list all figure categories.", e);
            System.err.println("\nError: You are not authorized to perform this action. " + e.getMessage());
        } catch (Exception e) {
            LOGGER.error("An unexpected error occurred while listing all figure categories.", e);
            System.err.println("\nAn unexpected error occurred: " + e.getMessage());
            // For debugging purposes, you might want to print the stack trace
            // e.printStackTrace();
        }

        Console.readLine("\nPress Enter to continue...");
        return false; // Keeps the user in the current menu or returns to the previous one
    }

    @Override
    public String headline() {
        return "List All Figure Categories";
    }
}