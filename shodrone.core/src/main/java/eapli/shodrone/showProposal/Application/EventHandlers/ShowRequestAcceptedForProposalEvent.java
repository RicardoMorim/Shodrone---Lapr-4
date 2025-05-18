package eapli.shodrone.showProposal.Application.EventHandlers;

import eapli.framework.domain.events.DomainEventBase;
import eapli.shodrone.showProposal.domain.ExclusivityContract;

/**
 * The type Show request accepted for proposal event.
 */
public class ShowRequestAcceptedForProposalEvent extends DomainEventBase {
    private static final long serialVersionUID = 1L;

    private final Long showRequestId; // Assuming ShowRequest ID is Long
    private final ExclusivityContract exclusivityContract;

    /**
     * Instantiates a new Show request accepted for proposal event.
     *
     * @param showRequestId       the show request id
     * @param exclusivityContract the exclusivity contract
     */
    public ShowRequestAcceptedForProposalEvent(final Long showRequestId, final ExclusivityContract exclusivityContract) {
        if (showRequestId == null || exclusivityContract == null) {
            throw new IllegalArgumentException("ShowRequest ID and ExclusivityContract cannot be null for the event.");
        }
        this.showRequestId = showRequestId;
        this.exclusivityContract = exclusivityContract;
    }

    /**
     * Show request id long.
     *
     * @return the long
     */
    public Long showRequestId() {
        return showRequestId;
    }

    /**
     * Exclusivity contract exclusivity contract.
     *
     * @return the exclusivity contract
     */
    public ExclusivityContract exclusivityContract() {
        return exclusivityContract;
    }

    @Override
    public String toString() {
        return "ShowRequestAcceptedForProposalEvent{" +
                "showRequestId=" + showRequestId +
                ", exclusivityContract=" + exclusivityContract.value() + // Example
                '}';
    }
}