package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.util.FigureDTOPrinter;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.figure.application.AddFigureController;
import eapli.shodrone.figure.application.AddFigureControllerImpl;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.FigureType; // Make sure this enum is correctly imported

import java.util.Arrays;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Collectors;

public class AddFigureUI extends AbstractUI {

    private final AddFigureController controller = new AddFigureControllerImpl();
    private final FigureDTOPrinter printer = new FigureDTOPrinter(); // To display the created figure

    @Override
    protected boolean doShow() {
        System.out.println("Add New Figure to Catalogue");
        System.out.println("---------------------------");

        try {
            final String code = Console.readLine("Figure Code:");
            final String description = Console.readLine("Description:");
            final String category = Console.readLine("Category:");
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
                return false;
            }

            final boolean isPublic = Console.readBoolean("Is the figure public? (y/N):");
            String exclusiveToCustomerVat = null;
            if (!isPublic) {
                exclusiveToCustomerVat = Console.readLine("Exclusive to Customer VAT Number:");
                if (exclusiveToCustomerVat != null && exclusiveToCustomerVat.trim().isEmpty()) {
                    exclusiveToCustomerVat = null; // Treat empty input as null
                }
            }

            FigureDTO createdFigure = controller.addFigure(code, description, category, keywords,
                    dslCode, dslVersion, figureType,
                    isPublic, exclusiveToCustomerVat);

            System.out.println("\nFigure added successfully:");
            printer.visit(createdFigure); // Use the printer to display the DTO

        } catch (IntegrityViolationException e) {
            System.err.println("\nError: " + e.getMessage());
        } catch (IllegalArgumentException | NoSuchElementException e) {
            System.err.println("\nValidation Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("\nAn unexpected error occurred: " + e.getMessage());
            // For debugging, you might want to print the stack trace:
            // e.printStackTrace();
        }

        Console.readLine("\nPress Enter to continue...");
        return false; // Return to the previous menu
    }

    @Override
    public String headline() {
        return "Add New Figure";
    }
}