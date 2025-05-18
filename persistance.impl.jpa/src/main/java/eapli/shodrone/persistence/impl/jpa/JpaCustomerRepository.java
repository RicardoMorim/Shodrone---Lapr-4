package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.CustomerStatus;
import eapli.shodrone.customer.domain.RepresentativeEmail;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * JPA implementation of the CustomerRepositoryInterface.
 */
class JpaCustomerRepository
        extends JpaAutoTxRepository<Customer, VATNumber, VATNumber>
        implements CustomerRepositoryInterface {

    /**
     * Instantiates a new Jpa customer repository.
     *
     * @param autoTx the auto tx
     */
    public JpaCustomerRepository(final TransactionalContext autoTx) {
        super(autoTx, "vatNumber"); // "vatNumber" is the identity field name in Customer
    }

    /**
     * Instantiates a new Jpa customer repository.
     *
     * @param puname the puname
     */
    public JpaCustomerRepository(final String puname) {
        super(puname, Application.settings().extendedPersistenceProperties(), "vatNumber");
    }

    /**
     * Finds a customer by its VAT number (identity).
     * This is equivalent to ofIdentity().
     *
     * @param vatNumber the VAT number to search for.
     * @return an Optional containing the customer if found, empty otherwise.
     */
    @Override
    public Optional<Customer> findByVATNumber(VATNumber vatNumber) {
        // The default implementation in the interface is sufficient
        return CustomerRepositoryInterface.super.findByVATNumber(vatNumber);
    }

    @Override
    public Iterable<Customer> findByStatus(CustomerStatus status) {
        final Map<String, Object> params = new HashMap<>();
        params.put("status", status);
        return match("e.status = :status", params);
    }

    @Override
    public Iterable<Customer> findAllActive() {
        // Assuming 'active' means not DELETED and not INFRINGEMENT
        // This implementation is correct based on the provided logic.
        return match("e.status <> :deletedStatus AND e.status <> :infringementStatus",
                "deletedStatus", CustomerStatus.DELETED,
                "infringementStatus", CustomerStatus.INFRINGEMENT);
    }


    /**
     * Finds a customer by the email address of one of its representatives.
     * Note: This assumes representative emails are unique across the system or
     * returns the first customer found associated with that email.
     *
     * @param email The RepresentativeEmail to search for.
     * @return An Optional containing the Customer if found, empty otherwise.
     */
    @Override
    public Optional<Customer> findByRepresentativeEmail(RepresentativeEmail email) {
        final Map<String, Object> params = new HashMap<>();
        params.put("repEmail", email);
        // JPQL query: Select the customer 'c' by joining its representatives 'r'
        // and filtering by the representative's email.
        return matchOne("SELECT c FROM Customer c JOIN c.representatives r WHERE r.email = :repEmail", params);
    }

}