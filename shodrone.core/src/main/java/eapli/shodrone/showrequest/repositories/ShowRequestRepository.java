package eapli.shodrone.showrequest.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.showrequest.domain.ShowRequest;
import eapli.shodrone.showrequest.domain.ShowRequestCode;

import java.util.Optional;

/**
 * Repository interface for managing ShowRequest aggregates.
 */
public interface ShowRequestRepository extends DomainRepository<Long, ShowRequest> {

    /**
     * Finds a show request by its unique code.
     * Provided by DomainRepository.
     *
     * @param code the unique code (identity) of the show request.
     * @return an Optional containing the ShowRequest if found, otherwise empty.
     */
    @Override
    Optional<ShowRequest> ofIdentity(Long code);

    /**
     * Saves a show request (either creating or updating).
     * Provided by DomainRepository.
     *
     * @param entity the show request to save.
     * @return the saved show request.
     */
    @Override
    ShowRequest save(ShowRequest entity);

    /**
     * Returns all show requests. Use with caution in large datasets.
     * Provided by DomainRepository.
     *
     * @return an iterable collection of all show requests.
     */
    @Override
    Iterable<ShowRequest> findAll();

    /**
     * Finds all show requests associated with a specific customer.
     *
     * @param customerVat The VAT number of the customer.
     * @return An iterable collection of show requests for the given customer.
     */
    Iterable<ShowRequest> findByCustomerVat(VATNumber customerVat);

    /**
     * Finds all show requests currently in a PENDING status.
     *
     * @return An iterable collection of pending show requests.
     */
    Iterable<ShowRequest> findPendingRequests();

    /**
     * Finds all show requests for a given client that are eligible for editing.
     * A show request is eligible if it has no associated show proposals.
     *
     * @param customerVat the VAT number of the customer.
     * @return an iterable of editable show requests.
     */
    Iterable<ShowRequest> findEditableByCustomerVat(VATNumber customerVat);


    /**
     * Finds all PENDING show requests for a given customer VAT.
     *
     * @param customerVat the customer's VAT number
     * @return an iterable collection of PENDING show requests for that customer
     */
    Iterable<ShowRequest> findPendingByCustomerVat(VATNumber customerVat);
}