package eapli.shodrone.showproposal.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.showproposal.domain.ProposalStatus;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showrequest.domain.ShowRequest;

import java.util.Optional;

/**
 * The interface Show proposal repository.
 */
public interface ShowProposalRepository extends DomainRepository<Long, ShowProposal> {


    /**
     * Finds a show proposal by its associated show request ID.
     *
     * @param showRequestId the show request ID
     * @return optional containing the proposal if found
     */
    Optional<ShowProposal> findByShowRequestId(Long showRequestId);

    /**
     * Finds all show proposals with the specified status.
     *
     * @param status the proposal status
     * @return iterable of proposals with the given status
     */
    Iterable<ShowProposal> findByStatus(ProposalStatus status);

    /**
     * Finds all show proposals for a specific customer.
     *
     * @param customerVat the customer VAT number
     * @return iterable of proposals for the customer
     */
    Iterable<ShowProposal> findByCustomerVat(VATNumber customerVat);

    /**
     * Checks if a proposal already exists for the given show request.
     *
     * @param showRequestId the show request ID
     * @return true if a proposal exists, false otherwise
     */
    default boolean existsByShowRequestId(Long showRequestId) {
        return findByShowRequestId(showRequestId).isPresent();
    }

    /**
     * Finds all pending proposals that can be processed.
     *
     * @return iterable of pending proposals
     */
    default Iterable<ShowProposal> findPendingProposals() {
        return findByStatus(ProposalStatus.PENDING);
    }

    /**
     * Finds all sent proposals awaiting customer response.
     *
     * @return iterable of sent proposals
     */
    default Iterable<ShowProposal> findSentProposals() {
        return findByStatus(ProposalStatus.SENT);
    }

    /**
     * Find by show proposal id optional.
     *
     * @param id the id
     * @return the optional
     */
    default Optional<ShowProposal> findByShowProposalId(Long id) {
        return ofIdentity(id);
    }

    /**
     * Find by accepted customer vat iterable.
     *
     * @param customerVat the customer vat
     * @return the iterable
     */
    Iterable<ShowProposal> findByAcceptedCustomerVat(VATNumber customerVat);


}