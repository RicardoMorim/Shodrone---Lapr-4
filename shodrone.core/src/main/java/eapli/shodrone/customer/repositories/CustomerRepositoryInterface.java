package eapli.shodrone.customer.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.CustomerStatus;
import eapli.shodrone.customer.domain.RepresentativeEmail;
import eapli.shodrone.customer.domain.VATNumber;

import java.util.Optional;

/**
 * Repository interface for Customer aggregate root.
 */
public interface CustomerRepositoryInterface extends DomainRepository<VATNumber, Customer> {

    /**
     * Finds a customer by its VAT number (identity).
     * This is equivalent to ofIdentity().
     *
     * @param vatNumber the VAT number to search for.
     * @return an Optional containing the customer if found, empty otherwise.
     */
    default Optional<Customer> findByVATNumber(final VATNumber vatNumber) {
        return ofIdentity(vatNumber);
    }

    /**
     * Returns all customers with a specific status.
     *
     * @param status The status to filter by.
     * @return an iterable collection of customers with the given status.
     */
    Iterable<Customer> findByStatus(CustomerStatus status);

    /**
     * Returns all customers that are not marked as DELETED or INFRINGEMENT.
     * (Adjust logic based on what "active" means in your context).
     *
     * @return an iterable collection of active customers.
     */
    Iterable<Customer> findAllActive();

    /**
     * Find by representative email optional.
     *
     * @param email the email
     * @return the optional
     */
    Optional<Customer> findByRepresentativeEmail(RepresentativeEmail email);
}