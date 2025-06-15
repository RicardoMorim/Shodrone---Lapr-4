package eapli.shodrone.showproposal.application;

import eapli.shodrone.showproposal.domain.CreatedBy;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;
import eapli.shodrone.showproposal.domain.dto.ShowProposalCreationDTO;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTO;

/**
 * Controller interface for US310 - Create Show Proposal.
 * Enhanced to support custom proposal values.
 */
public interface CreateShowProposalController {

    /**
     * Lists all show requests that are eligible for proposal creation.
     *
     * @return the iterable
     */
    Iterable<ShowRequestDTO> listEligibleShowRequests();

    /**
     * Creates a new show proposal with custom values for all fields.
     * Values not specified in proposalData will use the original show request values.
     *
     * @param showRequestId the show request id
     * @param createdBy     the created by
     * @param proposalData  the proposal data
     * @return the show proposal dto
     */
    ShowProposalDTO createShowProposal(Long showRequestId, CreatedBy createdBy, ShowProposalCreationDTO proposalData);

    /**
     * Creates a new show proposal based on the data from an existing show request.
     *
     * @param showRequestId The ID of the show request.
     * @param createdBy     The user creating the proposal.
     * @return A DTO representing the created show proposal.
     */
    ShowProposalDTO createShowProposalFromRequest(Long showRequestId, CreatedBy createdBy);

    /**
     * Validates that a show request is eligible for proposal creation.
     *
     * @param showRequestId the show request id
     * @return the boolean
     */
    boolean validateShowRequestEligibility(Long showRequestId);

    /**
     * Gets details of a specific show request for proposal creation.
     *
     * @param showRequestId the show request id
     * @return the show request details
     */
    ShowRequestDTO getShowRequestDetails(Long showRequestId);
}