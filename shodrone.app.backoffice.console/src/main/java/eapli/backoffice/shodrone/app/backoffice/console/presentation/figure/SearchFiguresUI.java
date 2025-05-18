package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.util.FigureDTOPrinter;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory.FigureCategoryDTOPrinter;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.figure.application.SearchFiguresController;
import eapli.shodrone.figure.application.SearchFiguresControllerImpl;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;

import java.util.ArrayList;
import java.util.List;

/**
 * The type Search figures ui.
 */
public class SearchFiguresUI extends AbstractUI {

    private final SearchFiguresController controller = new SearchFiguresControllerImpl();
    private final FigureDTOPrinter printer = new FigureDTOPrinter();

    @Override
    protected boolean doShow() {
        System.out.println("Search Figure Catalogue");
        System.out.println("-----------------------");

        String categoryQuery = null;
        // Use the new method that returns FigureCategoryDTOs
        final Iterable<FigureCategoryDTO> availableCategoryDTOsIterable = this.controller.listAvailableFigureCategories();
        List<FigureCategoryDTO> availableCategoryDTOs = new ArrayList<>();
        availableCategoryDTOsIterable.forEach(availableCategoryDTOs::add); // Convert iterable to list for SelectWidget

        if (!availableCategoryDTOs.isEmpty()) {
            System.out.println("\nAvailable Figure Categories:");

            // Use FigureCategoryDTOPrinter for the SelectWidget
            final SelectWidget<FigureCategoryDTO> categorySelector = new SelectWidget<>(
                    "Select a category (or press 0 to type custom/skip):",
                    availableCategoryDTOs, // Pass the list of DTOs
                    new FigureCategoryDTOPrinter()); // Use the correct printer

            categorySelector.show();
            final FigureCategoryDTO selectedCategoryDTO = categorySelector.selectedElement();

            if (categorySelector.selectedOption() != 0 && selectedCategoryDTO != null) {
                categoryQuery = selectedCategoryDTO.name; // Use the name from the DTO for the query
            } else if (categorySelector.selectedOption() == 0) {
                // Allow typing a custom category if "Skip" was chosen or if they want to type anyway
                String customCategory = Console.readLine("Enter Category Name to search (leave blank if not filtering by category):");
                if (customCategory != null && !customCategory.trim().isEmpty()) {
                    categoryQuery = customCategory;
                }
            }
        } else {
            System.out.println("No predefined figure categories found. You can still type a category name to search.");
            String customCategory = Console.readLine("Enter Category Name to search (leave blank if not filtering by category):");
            if (customCategory != null && !customCategory.trim().isEmpty()) {
                categoryQuery = customCategory;
            }
        }

        final String keywordsQuery = Console.readLine("Enter Keywords to search (comma-separated, leave blank if not filtering by keywords):");

        try {
            final Iterable<FigureDTO> results = this.controller.searchFigures(categoryQuery, keywordsQuery);

            if (!results.iterator().hasNext()) {
                System.out.println("\nNo figures found matching your criteria.");
            } else {
                System.out.println("\nSearch Results:");
                System.out.println(printer.getHeader()); // Print header once
                for (final FigureDTO dto : results) {
                    printer.visit(dto); // Print each figure
                }
                // Alternatively, if you prefer ListWidget:
                // ListWidget<FigureDTO> listWidget = new ListWidget<>(printer.getHeader(), results, printer);
                // listWidget.show();
            }
        } catch (IllegalArgumentException e) {
            System.err.println("\nError: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("\nAn unexpected error occurred: " + e.getMessage());
            // Consider logging the stack trace for debugging: e.printStackTrace();
        }

        Console.readLine("\nPress Enter to continue...");
        return false; // Keeps the user in the current menu
    }

    @Override
    public String headline() {
        return "Search Figure Catalogue";
    }
}