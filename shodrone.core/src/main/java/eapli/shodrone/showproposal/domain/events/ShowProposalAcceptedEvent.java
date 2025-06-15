package eapli.shodrone.showproposal.domain.events;

import eapli.framework.domain.events.DomainEvent;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;


import java.util.Calendar;

/**
 * The type Show proposal accepted event.
 */
public class ShowProposalAcceptedEvent implements DomainEvent {
    private final ShowProposalDTO showProposal;

    /**
     * Instantiates a new Show proposal accepted event.
     *
     * @param showProposal the show proposal
     */
    public ShowProposalAcceptedEvent(ShowProposalDTO showProposal) {
        this.showProposal = showProposal;
    }

    /**
     * Gets show proposal.
     *
     * @return the show proposal
     */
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
