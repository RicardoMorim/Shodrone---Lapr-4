package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.util.FigureDTOPrinter;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory.FigureCategoryDTOPrinter;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.figure.application.AddFigureController;
import eapli.shodrone.figure.application.AddFigureControllerImpl;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.FigureType;
import eapli.shodrone.figurecategory.application.AddFigureCategoryController;
import eapli.shodrone.figurecategory.application.AddFigureCategoryControllerImpl;
import eapli.shodrone.figurecategory.application.ListFigureCategoryController;
import eapli.shodrone.figurecategory.application.ListFigureCategoryControllerImpl;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;

import java.util.Arrays;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * The type Add figure ui.
 */
public class AddFigureUI extends AbstractUI {

    private final AddFigureController controller = new AddFigureControllerImpl();
    private final FigureDTOPrinter printer = new FigureDTOPrinter();
    private final ListFigureCategoryController listCategoriesController = new ListFigureCategoryControllerImpl();

    @Override
    protected boolean doShow() {
        System.out.println("Add New Figure to Catalogue");
        System.out.println("---------------------------");

        try {
            final String code = Console.readLine("Figure Code:");
            final String description = Console.readLine("FigureDescription:");

            // Select Figure Category
            System.out.println("\nAvailable Figure Categories (Active):");
            Iterable<FigureCategoryDTO> activeCategories = listCategoriesController.listAvailableFigureCategories();

            if (!activeCategories.iterator().hasNext()) {
                System.out.println("No active figure categories available. Please add one first or ensure they are active.");
                Console.readLine("\nPress Enter to continue...");
                return false;
            }

            final SelectWidget<FigureCategoryDTO> categorySelector = new SelectWidget<>("Select a Figure Category:", activeCategories, new FigureCategoryDTOPrinter());
            categorySelector.show();
            final FigureCategoryDTO selectedCategoryDTO = categorySelector.selectedElement();

            if (selectedCategoryDTO == null) {
                System.out.println("No figure category selected. Aborting.");
                Console.readLine("\nPress Enter to continue...");
                return false;
            }
            final String figureCategoryCode = selectedCategoryDTO.code;

            final String keywordsInput = Console.readLine("Keywords (comma-separated):");
            Set<String> keywords = new HashSet<>();
            if (keywordsInput != null && !keywordsInput.trim().isEmpty()) {
                keywords.addAll(Arrays.stream(keywordsInput.split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toSet()));
            }

            System.out.println("DSL Code (type 'END_DSL' on a new line to finish):");
            StringBuilder dslCodeBuilder = new StringBuilder();
            String line;
            while (!(line = Console.readLine("")).equalsIgnoreCase("END_DSL")) {
                dslCodeBuilder.append(line).append(System.lineSeparator());
            }
            final String dslCode = dslCodeBuilder.toString().trim();


            final String dslVersion = Console.readLine("DSL Version:");

            final SelectWidget<FigureType> typeSelector = new SelectWidget<>("Figure Type:", Arrays.asList(FigureType.values()));
            typeSelector.show();
            final FigureType figureType = typeSelector.selectedElement();
            if (figureType == null) {
                System.out.println("No figure type selected. Aborting.");
                Console.readLine("\nPress Enter to continue...");
                return false;
            }

            final boolean isPublic = Console.readBoolean("Is the figure public? (y/N):");
            String exclusiveToCustomerVat = null;
            if (!isPublic) {
                exclusiveToCustomerVat = Console.readLine("Exclusive to Customer VAT Number:");
                if (exclusiveToCustomerVat != null && exclusiveToCustomerVat.trim().isEmpty()) {
                    exclusiveToCustomerVat = null; // Treat empty as null
                }
            }

            FigureDTO createdFigure = controller.addFigure(code, description, figureCategoryCode, keywords,
                    dslCode, dslVersion, figureType,
                    isPublic, exclusiveToCustomerVat);

            System.out.println("\nFigure added successfully:");
            printer.visit(createdFigure);

        } catch (IntegrityViolationException | ConcurrencyException e) {
            System.err.println("\nError: " + e.getMessage());
        } catch (IllegalArgumentException | NoSuchElementException e) {
            System.err.println("\nValidation Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("\nAn unexpected error occurred: " + e.getMessage());
            // For debugging purposes, you might want to print the stack trace
            // e.printStackTrace();
        }

        Console.readLine("\nPress Enter to continue...");
        return false;
    }

    @Override
    public String headline() {
        return "Add New Figure";
    }
}