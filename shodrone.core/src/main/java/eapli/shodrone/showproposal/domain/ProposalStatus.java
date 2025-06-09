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
     * Draft proposal status.
     */
    DRAFT,
    /**
     * Sent proposal status.
     */
    SENT,
    /**
     * Accepted proposal status.
     */
    ACCEPTED,
    /**
     * Rejected proposal status.
     */
    REJECTED,
    /**
     * Cancelled proposal status.
     */
    CANCELLED
}