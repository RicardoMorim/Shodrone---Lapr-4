package eapli.shodrone.showproposal.domain.events;

import eapli.framework.domain.events.DomainEvent;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;


import java.util.Calendar;

public class ShowProposalAcceptedEvent implements DomainEvent {
    private final ShowProposalDTO showProposal;

    public ShowProposalAcceptedEvent(ShowProposalDTO showProposal) {
        this.showProposal = showProposal;
    }

    public ShowProposalDTO getShowProposal() {
        return showProposal;
    }

    @Override
    public Calendar occurredAt() {
        return Calendar.getInstance();
    }

    @Override
    public Calendar registeredAt() {
        return Calendar.getInstance();
    }


}
