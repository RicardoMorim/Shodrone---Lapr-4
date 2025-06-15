package eapli.shodrone.show.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.show.domain.Show;

import java.util.Optional;

/**
 * The interface Show repository.
 */
public interface ShowRepository extends DomainRepository<Long, Show> {
    /**
     * Finds a show request by its unique code.
     * Provided by DomainRepository.
     *
     * @param code the unique code (identity) of the show request.
     * @return an Optional containing the ShowRequest if found, otherwise empty.
     */
    @Override
    Optional<Show> ofIdentity(Long code);

    /**
     * Saves a show (either creating or updating).
     * Provided by DomainRepository.
     *
     * @param entity the show to save.
     * @return the saved show.
     */
    @Override
    Show save(Show entity);

    /**
     * Returns all shows. Use with caution in large datasets.
     * Provided by DomainRepository.
     *
     * @return an iterable collection of all show requests.
     */
    @Override
    Iterable<Show> findAll();

    /**
     * Finds all shows associated with a specific customer.
     *
     * @param customerVat The VAT number of the customer.
     * @return An iterable collection of shows for the given customer.
     */
    Iterable<Show> findByCustomerVat(VATNumber customerVat);

}
