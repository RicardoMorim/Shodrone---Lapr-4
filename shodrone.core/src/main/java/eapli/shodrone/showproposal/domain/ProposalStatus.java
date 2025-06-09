package eapli.shodrone.showproposal.domain;

/**
 * The enum Proposal status.
 */
public enum ProposalStatus {
    /**
     * Pending proposal status - initial status for new proposals.
     */
    PENDING,
    /**
     * Sent proposal status - the proposal was sent to a customer and is winting approval.
     */
    SENT,
    /**
     * Accepted proposal status - the customer accepted the proposal.
     */
    ACCEPTED,
    /**
     * Rejected proposal status - the customer rejected the proposal.
     */
    REJECTED,
    /**
     * Show created status - the proposal was accepted by the customer and the CRM.
     */
    SHOW_CREATED,
    /**
     * Cancelled proposal status - the show was canceled.
     */
    CANCELLED
}