package eapli.shodrone.showproposal.application;

import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;

/**
 * The interface Accept show proposal controller.
 */
public interface AcceptShowProposalController {

    /**
     * Lists all proposals that are currently in the ACCEPTED status.
     * Requires authentication and authorization for CRM_COLLABORATOR or ADMIN roles.
     *
     * @return an iterable collection of {@link ShowProposalDTO} representing accepted proposals.
     */
    Iterable<ShowProposalDTO> listAcceptedProposals();

    /**
     * Lists all accepted show proposals for a specific client, identified by their VAT number.
     * Requires authentication and authorization for CRM_COLLABORATOR or ADMIN roles.
     *
     * @param number the VAT number of the client.
     * @return an iterable collection of {@link ShowProposalDTO} for the specified client.
     */
    Iterable<ShowProposalDTO> listAcceptedShowRequestsByClient(String number);

    /**
     * Initiates the creation of a Show from an accepted ShowProposal.
     * This method will mark the proposal as SHOW_CREATED and publish an event.
     * Requires authentication and authorization for CRM_COLLABORATOR or ADMIN roles.
     *
     * @param showProposalDTO the DTO of the show proposal to be processed.
     * @throws IllegalArgumentException if the show proposal is not found.
     * @throws IllegalStateException    if the show proposal is not in the ACCEPTED state.
     * @throws RuntimeException         if there is an error during the transaction.
     */
    void initiateShowCreationFromShowPoposal(ShowProposalDTO showProposalDTO);
}