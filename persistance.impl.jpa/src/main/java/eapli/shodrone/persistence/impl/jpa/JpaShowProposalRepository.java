package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.showproposal.domain.ProposalStatus;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import jakarta.persistence.TypedQuery;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * JPA implementation of the ShowProposalRepository interface.
 * Follows the established pattern from other JPA repositories in the project.
 */
class JpaShowProposalRepository
        extends JpaAutoTxRepository<ShowProposal, Long, Long>
        implements ShowProposalRepository {

    /**
     * Creates a new JpaShowProposalRepository using the provided transactional context.
     *
     * @param autoTx The transactional context.
     */
    public JpaShowProposalRepository(final TransactionalContext autoTx) {
        super(autoTx, "id");
    }

    /**
     * Creates a new JpaShowProposalRepository using the persistence unit defined in settings.
     *
     * @param puname The name of the persistence unit.
     */
    public JpaShowProposalRepository(final String puname) {
        super(puname, Application.settings().extendedPersistenceProperties(), "id");
    }

    @Override
    public Optional<ShowProposal> findByShowRequestId(Long showRequestId) {
        final Map<String, Object> params = new HashMap<>();
        params.put("showRequestId", showRequestId);
        return matchOne("e.showRequest.id = :showRequestId", params);
    }

    @Override
    public Iterable<ShowProposal> findByStatus(ProposalStatus status) {
        final Map<String, Object> params = new HashMap<>();
        params.put("status", status);
        return match("e.status = :status", params);
    }

    @Override
    public Iterable<ShowProposal> findByCustomerVat(VATNumber customerVat) {
        final TypedQuery<ShowProposal> query = entityManager().createQuery(
                "SELECT sp FROM ShowProposal sp WHERE sp.showRequest.customer.vatNumber = :customerVat ORDER BY sp.creationDate.creationDateTime DESC",
                ShowProposal.class);
        query.setParameter("customerVat", customerVat);
        return query.getResultList();
    }

    /**
     * Finds all proposals that are eligible for processing (PENDING status).
     *
     * @return An iterable collection of pending proposals.
     */
    public Iterable<ShowProposal> findEligibleForProcessing() {
        return findByStatus(ProposalStatus.PENDING);
    }

    /**
     * Finds all proposals that have been sent to customers and are awaiting response.
     *
     * @return An iterable collection of sent proposals.
     */
    public Iterable<ShowProposal> findAwaitingCustomerResponse() {
        return findByStatus(ProposalStatus.SENT);
    }

    /**
     * Finds proposals by creation date range for reporting purposes.
     *
     * @param startDate The start date (inclusive)
     * @param endDate   The end date (inclusive)
     * @return An iterable collection of proposals within the date range
     */
    public Iterable<ShowProposal> findByCreationDateRange(java.time.LocalDateTime startDate, java.time.LocalDateTime endDate) {
        final TypedQuery<ShowProposal> query = entityManager().createQuery(
                "SELECT sp FROM ShowProposal sp WHERE sp.creationDate.creationDateTime BETWEEN :startDate AND :endDate ORDER BY sp.creationDate.creationDateTime DESC",
                ShowProposal.class);
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        return query.getResultList();
    }

    /**
     * Counts proposals by status for dashboard/reporting.
     *
     * @param status The proposal status to count
     * @return The number of proposals with the given status
     */
    public long countByStatus(ProposalStatus status) {
        final TypedQuery<Long> query = entityManager().createQuery(
                "SELECT COUNT(sp) FROM ShowProposal sp WHERE sp.status = :status",
                Long.class);
        query.setParameter("status", status);
        return query.getSingleResult();
    }

    /**
     * Finds the most recent proposal for a given customer.
     *
     * @param customerVat The customer VAT number
     * @return Optional containing the most recent proposal if found
     */
    public Optional<ShowProposal> findMostRecentByCustomerVat(VATNumber customerVat) {
        final TypedQuery<ShowProposal> query = entityManager().createQuery(
                "SELECT sp FROM ShowProposal sp WHERE sp.showRequest.customer.vatNumber = :customerVat ORDER BY sp.creationDate.creationDateTime DESC",
                ShowProposal.class);
        query.setParameter("customerVat", customerVat);
        query.setMaxResults(1);

        final var results = query.getResultList();
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    /**
     * Explicit save method override to ensure proper persistence.
     * Required because the interface declares it.
     *
     * @param entity the show proposal to save.
     * @return the saved show proposal.
     */
    @Override
    public ShowProposal save(ShowProposal entity) {
        return super.save(entity);
    }

    @Override
    public Iterable<ShowProposal> findByAcceptedCustomerVat(VATNumber customerVat) {
        final TypedQuery<ShowProposal> query = entityManager().createQuery(
                "SELECT DISTINCT sp FROM ShowProposal sp " +
                        "WHERE sp.customerVat = :customerVat AND sp.status = :status " +
                        "ORDER BY sp.creationDate.creationDateTime DESC",
                ShowProposal.class);
        query.setParameter("customerVat", customerVat);
        query.setParameter("status", ProposalStatus.ACCEPTED);
        return query.getResultList();
    }
}