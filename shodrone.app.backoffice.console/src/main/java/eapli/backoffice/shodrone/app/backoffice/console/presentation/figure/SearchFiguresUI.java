package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.util.CategoryPrinter;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.util.FigureDTOPrinter;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ListWidget;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.figure.application.SearchFiguresController;
import eapli.shodrone.figure.application.SearchFiguresControllerImpl;
import eapli.shodrone.figure.domain.DTO.FigureDTO;

import java.util.List;

public class SearchFiguresUI extends AbstractUI {

    private final SearchFiguresController controller = new SearchFiguresControllerImpl();
    private final FigureDTOPrinter printer = new FigureDTOPrinter();

    @Override
    protected boolean doShow() {
        System.out.println("Search Figure Catalogue");
        System.out.println("-----------------------");

        String categoryQuery = null;
        final List<String> availableCategories = this.controller.listAvailableCategories();
        if (!availableCategories.isEmpty()) {
            System.out.println("\nAvailable Categories (normalized):");
            final SelectWidget<String> categorySelector = new SelectWidget<>("Select a category (or press 0 to type custom/skip):", availableCategories, new CategoryPrinter());
            categorySelector.show();
            final String selectedCategory = categorySelector.selectedElement();

            if (categorySelector.selectedOption() != 0 && selectedCategory != null) {
                categoryQuery = selectedCategory; // Use the selected (already normalized) category
            } else if (categorySelector.selectedOption() == 0) {
                // Allow typing a custom category if "Skip" was chosen or if they want to type anyway
                String customCategory = Console.readLine("Enter Category to search (leave blank if not filtering by category):");
                if (customCategory != null && !customCategory.trim().isEmpty()) {
                    categoryQuery = customCategory;
                }
            }
        } else {
            System.out.println("No predefined categories found. You can still type a category to search.");
            String customCategory = Console.readLine("Enter Category to search (leave blank if not filtering by category):");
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
                // Using ListWidget for potentially better handling of headers with iterable
                ListWidget<FigureDTO> listWidget = new ListWidget<>(printer.getHeader(), results, printer);
                listWidget.show();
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