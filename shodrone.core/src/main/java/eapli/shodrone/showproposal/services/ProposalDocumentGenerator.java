package eapli.shodrone.showproposal.services;

import eapli.shodrone.showproposal.domain.GeneratedProposalDocument;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposaltemplate.domain.ProposalTemplate;

public interface ProposalDocumentGenerator {

    GeneratedProposalDocument generateAndSaveDocument(ShowProposal showProposal, ProposalTemplate template);

    /**
     * Generates PDF content from text content.
     */
    byte[] generatePDF(String textContent, String fileName);

    /**
     * Resolves template placeholders with show proposal data.
     */
    String resolvePlaceholders(String templateContent, ShowProposal showProposal);
}