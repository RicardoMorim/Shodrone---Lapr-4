package eapli.shodrone.showproposal.application;

import eapli.framework.application.UseCaseController;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.showproposal.domain.ProposalStatus;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;

import java.util.ArrayList;
import java.util.List;

/**
 * The type List proposals controller.
 */
@UseCaseController
public class ListProposalsControllerImpl implements ListProposalsController {

    private final ShowProposalRepository proposalRepository = PersistenceContext.repositories().showProposals();

    @Override
    public List<ShowProposal> getProposalsForUser(String vatString) {
        if (vatString == null || vatString.trim().isEmpty()) {
            throw new IllegalArgumentException("VAT string cannot be null or empty");
        }
        
        try {
            VATNumber customerVat = VATNumber.valueOf(vatString.trim());
            return getSentProposalsForCustomer(customerVat);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid VAT number format: " + vatString, e);
        }
    }

    @Override
    public List<ShowProposal> getSentProposalsForCustomer(VATNumber customerVat) {
        if (customerVat == null) {
            throw new IllegalArgumentException("Customer VAT cannot be null");
        }
        
        Iterable<ShowProposal> proposals = proposalRepository.findByCustomerVat(customerVat);
        List<ShowProposal> sentProposals = new ArrayList<>();
        for (ShowProposal proposal : proposals) {
            if (ProposalStatus.SENT.equals(proposal.getStatus())) {
                sentProposals.add(proposal);
            }
        }
        return sentProposals;
    }
}