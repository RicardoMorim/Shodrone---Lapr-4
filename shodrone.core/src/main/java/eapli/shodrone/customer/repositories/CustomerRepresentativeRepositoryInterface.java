package eapli.shodrone.customer.repositories;

import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.CustomerRepresentative;
import eapli.shodrone.customer.domain.RepresentativeEmail;
import eapli.shodrone.customer.domain.VATNumber;

import java.util.Optional;

/**
 * Repository interface for querying CustomerRepresentative entities directly.
 * Note: CustomerRepresentative is NOT an Aggregate Root. This repository
 * provides specific query capabilities beyond accessing through the Customer aggregate.
 * It does NOT extend DomainRepository.
 */
public interface CustomerRepresentativeRepositoryInterface {

    /**
     * Finds all representatives associated with a specific customer.
     *
     * @param customer The customer entity.
     * @return an iterable collection of representatives for the given customer.
     */
    Iterable<CustomerRepresentative> findByCustomer(Customer customer);

    /**
     * Finds all representatives associated with a specific customer identified by VAT number.
     *
     * @param vatNumber The VAT number of the customer.
     * @return an iterable collection of representatives for the given customer.
     */
    Iterable<CustomerRepresentative> findByCustomerVAT(VATNumber vatNumber);

    /**
     * Finds a representative by their unique email address.
     *
     * @param email The email address to search for.
     * @return an Optional containing the representative if found, empty otherwise.
     */
    Optional<CustomerRepresentative> findByEmail(RepresentativeEmail email);

    /**
     * Finds a representative by their associated system user's username.
     * (Requires CustomerRepresentative to store the Username).
     *
     * @param username The username to search for.
     * @return an Optional containing the representative if found, empty otherwise.
     */
    Optional<CustomerRepresentative> findBySystemUser(Username username);

    // You might need save/delete methods here if you intend to manage
    // representatives somewhat independently, but this deviates from strict DDD.
    // If you only manage them via the Customer aggregate, you don't need save/delete here.
    // Example (use with caution):
    // CustomerRepresentative save(CustomerRepresentative entity);
}