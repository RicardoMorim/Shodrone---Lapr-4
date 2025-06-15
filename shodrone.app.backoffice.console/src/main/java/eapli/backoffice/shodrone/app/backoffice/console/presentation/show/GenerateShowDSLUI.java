package eapli.backoffice.shodrone.app.backoffice.console.presentation.show;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.util.DTOPrinter;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.show.application.GenerateShowDSLController;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.ShowProposalFigure;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;

/**
 * UI for generating show DSL from accepted show proposals (US348).
 * Allows Drone Techs to select a show proposal and generate its high-level DSL description.
 */
public class GenerateShowDSLUI extends AbstractUI {

    private final GenerateShowDSLController controller = new GenerateShowDSLController();

    @Override
    protected boolean doShow() {
        try {
            // 1. List accepted proposals available for DSL generation
            Iterable<ShowProposal> proposals = controller.listAcceptedProposalsForDSLGeneration();

            if (!proposals.iterator().hasNext()) {
                System.out.println("No accepted show proposals found for DSL generation.");
                System.out.println("Make sure there are proposals with status 'ACCEPTED' that contain figures and drone mappings.");
                return false;
            }

            // 2. Let user select a proposal
            ShowProposal selectedProposal = selectProposal(proposals);
            if (selectedProposal == null) {
                System.out.println("No proposal selected. Operation cancelled.");
                return false;
            }

            // 3. Display proposal details for confirmation
            displayProposalDetails(selectedProposal);

            boolean confirm = Console.readBoolean("Generate DSL for this proposal? (y/n): ");
            if (!confirm) {
                System.out.println("Operation cancelled.");
                return false;
            }

            // 4. Generate the DSL
            System.out.println("\nGenerating show DSL...");
            String generatedDSL = controller.generateShowDSL(selectedProposal);

            // 5. Display the generated DSL
            displayGeneratedDSL(generatedDSL);

            // 6. Ask if user wants to save to file
            boolean saveToFile = Console.readBoolean("Save DSL to file? (y/n): ");
            if (saveToFile) {
                saveDSLToFile(generatedDSL, selectedProposal);
            }

            System.out.println("\nShow DSL generation completed successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("Unexpected error during DSL generation: " + e.getMessage());
            e.printStackTrace();
            return false;
        }

        return true;
    }


    private ShowProposal selectProposal(Iterable<ShowProposal> proposals) {
        System.out.println("\n=== ACCEPTED SHOW PROPOSALS ===");
        ShowProposalPrinter printer = new ShowProposalPrinter();
        final SelectWidget<ShowProposal> selector = new SelectWidget<>(
                "Select a show proposal:",
                proposals,
                printer::print
        );

        selector.show();
        return selector.selectedElement();
    }

    private void displayProposalDetails(ShowProposal proposal) {
        System.out.println("\n=== PROPOSAL DETAILS ===");
        System.out.println("ID: " + proposal.identity());
        System.out.println("Customer: " + proposal.getCustomerVat());
        System.out.println("Status: " + proposal.getStatus());
        System.out.println("Description: " + (proposal.getShowDescription() != null ? proposal.getShowDescription() : "N/A"));
        System.out.println("Total Drone Count: " + proposal.getTotalDroneCount());

        System.out.println("\nFigures in this proposal:");
        if (proposal.getFigures().isEmpty()) {
            System.out.println("  ⚠️  No figures found in this proposal!");
        } else {
            proposal.getFigures().stream()
                    .sorted(Comparator.comparingInt(ShowProposalFigure::getPosition))
                    .forEach(figure -> {
                        System.out.printf("  %d. %s (%s)%n",
                                figure.getPosition(),
                                figure.getFigure().code(),
                                figure.getFigure().description());

                        // Show drone type mappings
                        System.out.println("     Drone type mappings:");
                        figure.getDroneTypeToModelMapping().forEach((type, model) ->
                                System.out.printf("       - %s → %s%n", type, model));
                    });
        }

        System.out.println("\nDrone models in this proposal:");
        if (proposal.getProposalDrones().isEmpty()) {
            System.out.println("No drone models assigned to this proposal!");
        } else {
            proposal.getProposalDrones().forEach(drone ->
                    System.out.printf("  - %s: %d drones%n",
                            drone.getDroneModel().identity(),
                            drone.getQuantity()));
        }
        System.out.println("========================");
    }

    private void displayGeneratedDSL(String dsl) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("GENERATED SHOW DSL");
        System.out.println("=".repeat(80));
        System.out.println(dsl);
        System.out.println("=".repeat(80));
    }

    private void saveDSLToFile(String dsl, ShowProposal proposal) {
        try {
            // Create filename based on proposal ID and timestamp
            String timestamp = java.time.LocalDateTime.now()
                    .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String filename = String.format("show_proposal_%d_dsl_%s.txt",
                    proposal.identity(), timestamp);

            // Save to generated_shows directory
            Path outputDir = Paths.get("generated_shows");
            if (!outputDir.toFile().exists()) {
                outputDir.toFile().mkdirs();
            }

            Path outputFile = outputDir.resolve(filename);

            try (FileWriter writer = new FileWriter(outputFile.toFile())) {
                // Add header comment
                writer.write("// Generated Show DSL\n");
                writer.write("// Proposal ID: " + proposal.identity() + "\n");
                writer.write("// Customer: " + proposal.getCustomerVat() + "\n");
                writer.write("// Generated on: " + java.time.LocalDateTime.now() + "\n");
                writer.write("// Total Figures: " + proposal.getFigures().size() + "\n");
                writer.write("// Total Drone Count: " + proposal.getTotalDroneCount() + "\n");
                writer.write("//\n\n");

                writer.write(dsl);
            }

            System.out.println("DSL saved to: " + outputFile.toAbsolutePath());

        } catch (IOException e) {
            System.out.println("Error saving DSL to file: " + e.getMessage());
        }
    }

    @Override
    public String headline() {
        return "Generate Show DSL from Proposal (US348)";
    }

    /**
     * Printer for ShowProposal objects in the selection widget
     */
    private static class ShowProposalPrinter implements DTOPrinter<ShowProposal>{
        @Override
        public void print(ShowProposal proposal)
        {
            System.out.printf("ID: %d | Customer: %s | Figures: %d | Drones: %d | Status: %s\n",
                    proposal.identity(),
                    proposal.getCustomerVat(),
                    proposal.getFigures().size(),
                    proposal.getTotalDroneCount(),
                    proposal.getStatus());
        }
    }
}