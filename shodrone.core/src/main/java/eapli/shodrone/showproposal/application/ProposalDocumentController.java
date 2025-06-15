package eapli.shodrone.showproposal.application;

import eapli.shodrone.showproposal.domain.dto.GeneratedDocumentDTO;
import eapli.shodrone.showproposaltemplate.domain.dto.ProposalTemplateDTO;

/**
 * Controller interface for generating proposal documents from templates and show proposal data.
 */
public interface ProposalDocumentController {

    /**
     * Lists all validated templates available for document generation.
     *
     * @return iterable of validated template DTOs
     */
    Iterable<ProposalTemplateDTO> listValidatedTemplates();

    /**
     * Generates a proposal document using the specified template and show proposal.
     *
     * @param proposalId   the ID of the show proposal
     * @param templateName the name of the template to use
     * @return the generated document as a DTO
     * @throws IllegalArgumentException if proposal or template not found, or template is invalid
     */
    GeneratedDocumentDTO generateProposalDocument(Long proposalId, String templateName);

    /**
     * Generates a proposal document with custom formatting options.
     *
     * @param proposalId        the ID of the show proposal
     * @param templateName      the name of the template to use
     * @param includePageBreaks whether to include page breaks in the output
     * @return the generated document as a DTO
     * @throws IllegalArgumentException if proposal or template not found, or template is invalid
     */
    GeneratedDocumentDTO generateProposalDocument(Long proposalId, String templateName, boolean includePageBreaks);

    /**
     * Previews a generated document without saving it.
     *
     * @param proposalId   the ID of the show proposal
     * @param templateName the name of the template to use
     * @return the generated document preview as a DTO
     */
    GeneratedDocumentDTO previewProposalDocument(Long proposalId, String templateName);
}
