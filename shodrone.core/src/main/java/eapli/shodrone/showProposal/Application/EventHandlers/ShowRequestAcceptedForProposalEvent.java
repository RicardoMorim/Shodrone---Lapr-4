package eapli.shodrone.showProposal.Application.EventHandlers;

import eapli.framework.domain.events.DomainEventBase;
import eapli.shodrone.showProposal.domain.ExclusivityContract;
import eapli.shodrone.showrequest.domain.ShowRequestCode; // Or Long, if that's your ShowRequest ID type

public class ShowRequestAcceptedForProposalEvent extends DomainEventBase {
    private static final long serialVersionUID = 1L;

    private final Long showRequestId; // Assuming ShowRequest ID is Long
    private final ExclusivityContract exclusivityContract;

    public ShowRequestAcceptedForProposalEvent(final Long showRequestId, final ExclusivityContract exclusivityContract) {
        if (showRequestId == null || exclusivityContract == null) {
            throw new IllegalArgumentException("ShowRequest ID and ExclusivityContract cannot be null for the event.");
        }
        this.showRequestId = showRequestId;
        this.exclusivityContract = exclusivityContract;
    }

    public Long showRequestId() {
        return showRequestId;
    }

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