package eapli.shodrone.showproposal.services;

import eapli.shodrone.showproposal.domain.GeneratedProposalDocument;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposaltemplate.domain.ProposalTemplate;

/**
 * The interface Proposal document generator.
 */
public interface ProposalDocumentGenerator {

    /**
     * Generate and save document generated proposal document.
     *
     * @param showProposal the show proposal
     * @param template     the template
     * @return the generated proposal document
     */
    GeneratedProposalDocument generateAndSaveDocument(ShowProposal showProposal, ProposalTemplate template);

    /**
     * Generates PDF content from text content.
     *
     * @param textContent the text content
     * @param fileName    the file name
     * @return the byte [ ]
     */
    byte[] generatePDF(String textContent, String fileName);

    /**
     * Resolves template placeholders with show proposal data.
     *
     * @param templateContent the template content
     * @param showProposal    the show proposal
     * @return the string
     */
    String resolvePlaceholders(String templateContent, ShowProposal showProposal);
}