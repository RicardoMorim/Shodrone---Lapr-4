package eapli.shodrone.showProposal.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.showProposal.domain.ShowProposal;

/**
 * The interface Show proposal repository.
 */
public interface ShowProposalRepository extends DomainRepository<Long, ShowProposal> {

    /**
     * Checks if any ShowProposal exists for a given ShowRequest identity.
     *
     * @param showRequestId the identity of the ShowRequest.
     * @return true if at least one proposal exists, false otherwise.
     */
    boolean existsByShowRequestIdentity(Long showRequestId);

    // If you have a ShowRequestIdentity class:
    // boolean existsByShowRequestIdentity(ShowRequestIdentity showRequestId);
}