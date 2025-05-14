package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.showrequest.domain.RequestStatus;
import eapli.shodrone.showrequest.domain.ShowRequest;
import eapli.shodrone.showrequest.domain.ShowRequestCode;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * JPA implementation of the ShowRequestRepository interface.
 */
public class JpaShowRequestRepository
        extends JpaAutoTxRepository<ShowRequest, ShowRequestCode, ShowRequestCode>
        implements ShowRequestRepository {

    /**
     * Creates a new JpaShowRequestRepository using the provided transactional context.
     *
     * @param autoTx The transactional context.
     */
    public JpaShowRequestRepository(final TransactionalContext autoTx) {
        super(autoTx, "id"); // "id" is the name of the primary key property in ShowRequest
    }

    /**
     * Creates a new JpaShowRequestRepository using the persistence unit defined in settings.
     *
     * @param puname The name of the persistence unit.
     */
    public JpaShowRequestRepository(final String puname) {
        super(puname, Application.settings().extendedPersistenceProperties(), "code");
    }

    /**
     * Finds a show request by its unique code.
     * (Implementation provided by JpaAutoTxRepository via ofIdentity)
     */
    @Override
    public Optional<ShowRequest> ofIdentity(ShowRequestCode code) {
        return super.ofIdentity(code);
    }


    /**
     * Finds all show requests associated with a specific customer.
     *
     * @param customerVat The VAT number of the customer.
     * @return An iterable collection of show requests for the given customer.
     */
    @Override
    public Iterable<ShowRequest> findByCustomer(VATNumber customerVat) {
        final Map<String, Object> params = new HashMap<>();
        params.put("vat", customerVat);
        return match("e.customer.vatNumber=:vat", params); // Assumes Customer has a vatNumber field
    }

    /**
     * Finds all show requests currently in a PENDING status.
     *
     * @return An iterable collection of pending show requests.
     */
    @Override
    public Iterable<ShowRequest> findPendingRequests() {
        final Map<String, Object> params = new HashMap<>();
        params.put("status", RequestStatus.PENDING);
        return match("e.status=:status", params);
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
}