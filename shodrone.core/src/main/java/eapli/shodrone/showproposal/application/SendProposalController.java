package eapli.shodrone.showproposal.application;

import eapli.shodrone.showproposal.domain.ShowProposal;

/**
 * The interface Send proposal controller.
 */
public interface SendProposalController {
    /**
     * List pending proposals iterable.
     *
     * @return the iterable
     */
    Iterable<ShowProposal> listPendingProposals();

    /**
     * Gets proposal by index.
     *
     * @param proposals the proposals
     * @param index     the index
     * @return the proposal by index
     */
    ShowProposal getProposalByIndex(Iterable<ShowProposal> proposals, int index);

    /**
     * Send proposal to customer.
     *
     * @param proposal the proposal
     */
    void sendProposalToCustomer(ShowProposal proposal);
}

