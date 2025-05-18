package eapli.shodrone.showProposal.Application;


import eapli.shodrone.showProposal.domain.ExclusivityContract;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTO;

/**
 * The interface Accept show request controller.
 */
public interface AcceptShowRequestController {
    /**
     * Lists all show requests that are pending and eligible for proposal creation.
     *
     * @return an iterable of pending show requests (as DTOs).
     */
    Iterable<ShowRequestDTO> listPendingShowRequests();


    /**
     * Validates a show request, marks it for proposal creation, and publishes an event
     * to trigger the actual proposal generation.
     *
     * @param showRequestId The ID of the ShowRequest to accept.
     * @param contract      The exclusivity contract details for the proposal.
     * @throws IllegalArgumentException if inputs are invalid, request not found/not pending, etc.
     * @throws IllegalStateException    if the request is not in a valid state or a proposal already exists.
     */
    void initiateProposalCreationForShowRequest(Long showRequestId, ExclusivityContract contract);

    /**
     * Lists pending show requests for a specific customer.
     *
     * @param customerVat The VAT number of the customer.
     * @return An iterable of ShowRequestDTOs.
     */
    Iterable<ShowRequestDTO> listPendingShowRequestsByClient(String customerVat);


}