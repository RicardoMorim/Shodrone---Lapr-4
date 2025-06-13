package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.figure.application.AddFigureController;
import eapli.shodrone.figure.application.AddFigureControllerImpl;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.FigureType;
import eapli.shodrone.figurecategory.application.ListFigureCategoryController;
import eapli.shodrone.figurecategory.application.ListFigureCategoryControllerImpl;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * UI for adding a figure to the catalogue with DSL validation support.
 */
public class AddFigureUI extends AbstractUI {

    private static final Logger LOGGER = LoggerFactory.getLogger(AddFigureUI.class);
    private final AddFigureController controller = new AddFigureControllerImpl();
    private final ListFigureCategoryController listCategoriesController = new ListFigureCategoryControllerImpl();

    @Override
    protected boolean doShow() {
        System.out.println("Add Figure to Catalogue");
        System.out.println("----------------------");

        try {
            // Collect basic figure information
            final String code = Console.readLine("Figure Code:");
            final String description = Console.readLine("Figure Description:");

            // Select category
            String categoryCode = selectFigureCategory();
            if (categoryCode == null) {
                System.out.println("No category selected. Operation cancelled.");
                return false;
            }

            // Collect keywords
            Set<String> keywords = collectKeywords();

            // DSL Input Method Selection
            String dslCode = collectDSLCode();
            if (dslCode == null) {
                System.out.println("No DSL code provided. Operation cancelled.");
                return false;
            }

            final String dslVersion = Console.readLine("DSL Version (e.g., 1.1.23):");

            // Figure type selection
            FigureType figureType = selectFigureType();
            if (figureType == null) {
                System.out.println("No figure type selected. Operation cancelled.");
                return false;
            }

            // Visibility settings
            boolean isPublic = Console.readBoolean("Is this figure public? (y/N):");
            String customerVat = null;
            if (!isPublic) {
                customerVat = Console.readLine("Exclusive to Customer VAT (leave blank for internal use only):");
                if (customerVat != null && customerVat.trim().isEmpty()) {
                    customerVat = null;
                }
            }

            // Create figure with DSL validation
            FigureDTO dto = controller.addFigure(code, description, categoryCode, keywords,
                    dslCode, dslVersion, figureType, isPublic, customerVat);

            // Success message following your project's pattern
            System.out.println("\n✅ Figure created successfully!");
            System.out.printf("Code: %s, Description: %s%n", dto.code, dto.figureDescription);
            System.out.printf("Category: %s, Type: %s%n", dto.category, dto.type);
            System.out.printf("DSL Version: %s, Status: %s%n", dto.dslVersion, dto.status);

        } catch (final IllegalArgumentException e) {
            // DSL validation errors and other validation issues
            System.out.println("\n❌ Error creating figure:");
            System.out.println(e.getMessage());
            // No logging needed here - this is user-facing display
        } catch (final IntegrityViolationException e) {
            System.out.println("\n❌ Error: Data conflict. The figure code might already exist or there's another integrity issue.");
            LOGGER.warn("Data integrity violation during figure creation", e);
        } catch (final ConcurrencyException e) {
            System.out.println("\n❌ Error: The data was modified by another user. Please try again.");
            LOGGER.warn("Concurrency issue during figure creation", e);
        } catch (final Exception e) {
            System.out.println("\n❌ An unexpected error occurred: " + e.getMessage());
            LOGGER.error("Unexpected error during figure creation", e);
        }

        Console.readLine("\nPress Enter to continue...");
        return false;
    }

    private String selectFigureCategory() {
        try {
            final Iterable<FigureCategoryDTO> categoriesIterable = listCategoriesController.listAllFigureCategories();
            final List<FigureCategoryDTO> categories = new ArrayList<>();
            categoriesIterable.forEach(categories::add);

            if (categories.isEmpty()) {
                System.out.println("No figure categories available. Please create a category first.");
                return null;
            }

            final SelectWidget<FigureCategoryDTO> selector = new SelectWidget<>(
                    "Select Figure Category:", categories,
                    dto -> System.out.printf("%s - %s", dto.code, dto.name)
            );
            selector.show();

            final FigureCategoryDTO selectedCategory = selector.selectedElement();
            return selectedCategory != null ? selectedCategory.code : null;

        } catch (Exception e) {
            System.out.println("Error loading categories: " + e.getMessage());
            return null;
        }
    }

    private Set<String> collectKeywords() {
        Set<String> keywords = new HashSet<>();
        final String keywordsInput = Console.readLine("Keywords (comma-separated, optional):");

        if (keywordsInput != null && !keywordsInput.trim().isEmpty()) {
            String[] keywordArray = keywordsInput.split(",");
            for (String keyword : keywordArray) {
                String trimmed = keyword.trim();
                if (!trimmed.isEmpty()) {
                    keywords.add(trimmed);
                }
            }
        }

        return keywords;
    }

    private String collectDSLCode() {
        System.out.println("\nDSL Code Input Options:");
        System.out.println("1. Enter DSL code manually");
        System.out.println("2. Load DSL code from file");
        System.out.println("0. Cancel");

        int choice = Console.readOption(1, 2, 0);

        switch (choice) {
            case 1:
                return inputDSLManually();
            case 2:
                return inputDSLFromFile();
            case 0:
            default:
                return null;
        }
    }

    private String inputDSLManually() {
        System.out.println("Enter DSL code (end with a line containing only 'END'):");
        StringBuilder dslCode = new StringBuilder();
        String line;
        while (!(line = Console.readLine("")).equals("END")) {
            dslCode.append(line).append("\n");
        }
        String result = dslCode.toString().trim();

        if (result.isEmpty()) {
            System.out.println("No DSL code entered.");
            return null;
        }

        return result;
    }

    private String inputDSLFromFile() {
        String filePath = Console.readLine("Enter path to DSL file:");

        try {
            String dslCode = Files.readString(Paths.get(filePath), StandardCharsets.UTF_8);
            System.out.printf("✅ Loaded %d characters from file: %s%n", dslCode.length(), filePath);

            // Show preview
            String[] lines = dslCode.split("\n");
            System.out.println("DSL Code Preview (first 5 lines):");
            for (int i = 0; i < Math.min(5, lines.length); i++) {
                System.out.printf("  %d: %s%n", i + 1, lines[i]);
            }
            if (lines.length > 5) {
                System.out.printf("  ... and %d more lines%n", lines.length - 5);
            }

            return dslCode;
        } catch (IOException e) {
            System.out.printf("❌ Cannot read file: %s%n", e.getMessage());
            System.out.println("Falling back to manual input...");
            return inputDSLManually();
        }
    }

    private FigureType selectFigureType() {
        System.out.println("\nSelect Figure Type:");
        System.out.println("1. STATIC");
        System.out.println("2. DYNAMIC");
        System.out.println("0. Cancel");

        int choice = Console.readOption(1, 2, 0);

        switch (choice) {
            case 1:
                return FigureType.STATIC;
            case 2:
                return FigureType.DYNAMIC;
            case 0:
            default:
                return null;
        }
    }

    @Override
    public String headline() {
        return "Add Figure to Catalogue";
    }
}