package eapli.shodrone.showproposal.application;

import eapli.shodrone.showproposal.domain.ShowProposal;

public interface SendProposalController {
    Iterable<ShowProposal> listPendingProposals();
    ShowProposal getProposalByIndex(Iterable<ShowProposal> proposals, int index);
    void sendProposalToCustomer(ShowProposal proposal);
}

