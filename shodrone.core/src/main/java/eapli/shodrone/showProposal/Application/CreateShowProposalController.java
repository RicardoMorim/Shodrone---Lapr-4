package eapli.shodrone.showproposal.Application;

import eapli.shodrone.showproposal.domain.CreatedBy;
import eapli.shodrone.showproposal.domain.TotalDroneCount;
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
     */
    Iterable<ShowRequestDTO> listEligibleShowRequests();

    /**
     * Creates a new show proposal with custom values for all fields.
     * Values not specified in proposalData will use the original show request values.
     */
    ShowProposalDTO createShowProposal(Long showRequestId, TotalDroneCount totalDroneCount, CreatedBy createdBy, ShowProposalCreationDTO proposalData);

    /**
     * Validates that a show request is eligible for proposal creation.
     */
    boolean validateShowRequestEligibility(Long showRequestId);

    /**
     * Gets details of a specific show request for proposal creation.
     */
    ShowRequestDTO getShowRequestDetails(Long showRequestId);
}