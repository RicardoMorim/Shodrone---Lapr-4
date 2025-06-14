package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.showproposal.application.ProposalDocumentController;
import eapli.shodrone.showproposal.application.ProposalDocumentControllerImpl;
import eapli.shodrone.showproposal.domain.dto.GeneratedDocumentDTO;
import eapli.shodrone.showproposaltemplate.domain.dto.ProposalTemplateDTO;

/**
 * UI for generating proposal documents from templates and show proposal data.
 */
public class GenerateProposalDocumentUI extends AbstractUI {

    private final ProposalDocumentController controller = new ProposalDocumentControllerImpl();

    @Override
    protected boolean doShow() {
        try {
            // Ask for proposal ID
            final Long proposalId = Console.readLong("\nEnter the Show Proposal ID: ");
            
            // Get available templates
            Iterable<ProposalTemplateDTO> templates = controller.listValidatedTemplates();
            
            // Check if there are any validated templates
            if (!templates.iterator().hasNext()) {
                System.out.println("No validated templates available for document generation.");
                return false;
            }
            
            // Let user select a template
            final SelectWidget<ProposalTemplateDTO> selector = new SelectWidget<>("Select a template:", templates,
                    new ShowProposalTemplateSelectPrinter());
            selector.show();
            final ProposalTemplateDTO selectedTemplate = selector.selectedElement();
            
            if (selectedTemplate == null) {
                System.out.println("No template selected. Operation cancelled.");
                return false;
            }
            

            // Generate the document
            System.out.println("\nGenerating proposal document...");

            GeneratedDocumentDTO generatedDocument = controller.generateProposalDocument(proposalId, selectedTemplate.getName());
            
            // Display the generated document
            displayGeneratedDocument(generatedDocument);
            
            return true;
            
        } catch (Exception e) {
            System.err.println("Error generating proposal document: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Displays the generated document to the user.
     */
    private void displayGeneratedDocument(GeneratedDocumentDTO document) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("GENERATED PROPOSAL DOCUMENT");
        System.out.println("=".repeat(80));
        System.out.printf("Template: %s%n", document.getTemplateName());
        System.out.printf("Proposal ID: %d%n", document.getProposalId());
        System.out.printf("Generated: %s%n", document.getGenerationTimestamp());
        System.out.printf("Document Type: %s%n", document.getDocumentType());
        System.out.printf("Size: %d characters%n", document.getDocumentSize());
        System.out.println("=".repeat(80));
        System.out.println();
        System.out.println(document.getContent());
        System.out.println();
        System.out.println("=".repeat(80));
        
        // Ask if user wants to save or copy the document
        final boolean saveDocument = Console.readBoolean("Would you like to save this document to a file? (y/n): ");
        if (saveDocument) {
            String filename = Console.readLine("Enter filename (without extension): ");
            saveDocumentToFile(document, filename);
        }
    }

    /**
     * Saves the document to a file (simple text file implementation).
     */
    private void saveDocumentToFile(GeneratedDocumentDTO document, String filename) {
        try {
            java.nio.file.Path path = java.nio.file.Paths.get(filename + ".txt");
            java.nio.file.Files.write(path, document.getContent().getBytes());
            System.out.printf("Document saved to: %s%n", path.toAbsolutePath());
        } catch (Exception e) {
            System.err.println("Error saving document: " + e.getMessage());
        }
    }

    @Override
    public String headline() {
        return "Generate Proposal Document";
    }
}
