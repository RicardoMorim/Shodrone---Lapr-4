package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.showrequest.domain.RequestStatus;
import eapli.shodrone.showrequest.domain.ShowRequest;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import jakarta.persistence.TypedQuery;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * JPA implementation of the ShowRequestRepository interface.
 */
public class JpaShowRequestRepository
        extends JpaAutoTxRepository<ShowRequest, Long, Long>
        implements ShowRequestRepository {

    /**
     * Creates a new JpaShowRequestRepository using the provided transactional context.
     *
     * @param autoTx The transactional context.
     */
    public JpaShowRequestRepository(final TransactionalContext autoTx) {
        super(autoTx, "id");
    }

    /**
     * Creates a new JpaShowRequestRepository using the persistence unit defined in settings.
     *
     * @param puname The name of the persistence unit.
     */
    public JpaShowRequestRepository(final String puname) {
        super(puname, Application.settings().extendedPersistenceProperties(), "id");
    }

    @Override
    public Optional<ShowRequest> ofIdentity(Long code) {
        final Map<String, Object> params = new HashMap<>();
        params.put("idParam", code);
        return matchOne("e.id=:idParam", params);
    }

    /**
     * Finds all show requests associated with a specific customer.
     *
     * @param customerVat The VAT number of the customer.
     * @return An iterable collection of show requests for the given customer.
     */
    @Override
    public Iterable<ShowRequest> findByCustomerVat(VATNumber customerVat) {
        final TypedQuery<ShowRequest> query = entityManager().createQuery(
                "SELECT sr FROM ShowRequest sr WHERE sr.customer.vatNumber = :vatNumberParam", ShowRequest.class);
        query.setParameter("vatNumberParam", customerVat);
        return query.getResultList();

    }

    @Override
    public Iterable<ShowRequest> findEditableByCustomerVat(VATNumber customerVat) {
        final TypedQuery<ShowRequest> query = entityManager().createQuery(
                "SELECT sr FROM ShowRequest sr WHERE sr.customer.vatNumber = :customerVat " +
                        "AND NOT EXISTS (SELECT sp FROM ShowProposal sp WHERE sp.originatingRequest = sr)", // Corrected to use the Java field name
                ShowRequest.class);
        query.setParameter("customerVat", customerVat);
        return query.getResultList();
    }


    /**
     * Finds all show requests currently in a PENDING status.
     *
     * @return An iterable collection of pending show requests.
     */
    @Override
    public Iterable<ShowRequest> findPendingRequests() {
        final TypedQuery<ShowRequest> query = entityManager().createQuery(
                "SELECT sr FROM ShowRequest sr WHERE sr.status = eapli.shodrone.showrequest.domain.RequestStatus.PENDING", ShowRequest.class);

        return query.getResultList();
    }


    /**
     * Saves a show request (either creating or updating).
     * Explicit override required because the interface declares it.
     *
     * @param entity the show request to save.
     * @return the saved show request.
     */
    @Override
    public ShowRequest save(ShowRequest entity) {
        // Delegate the actual saving logic to the superclass
        return super.save(entity);
    }

    @Override
    public Iterable<ShowRequest> findPendingByCustomerVat(VATNumber customerVat) {
        final TypedQuery<ShowRequest> query = entityManager().createQuery(
                "SELECT sr FROM ShowRequest sr WHERE sr.customer.vatNumber = :customerVat AND sr.status = :status",
                ShowRequest.class);
        query.setParameter("customerVat", customerVat);
        query.setParameter("status", RequestStatus.PENDING);
        return query.getResultList();
    }
}