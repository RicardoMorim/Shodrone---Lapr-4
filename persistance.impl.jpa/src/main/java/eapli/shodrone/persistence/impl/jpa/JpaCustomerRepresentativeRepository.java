package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.CustomerRepresentative;
import eapli.shodrone.customer.domain.RepresentativeEmail;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.customer.repositories.CustomerRepresentativeRepositoryInterface;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * JPA implementation of the JpaCustomerRepresentativeRepository.
 */
class JpaCustomerRepresentativeRepository
        extends JpaAutoTxRepository<CustomerRepresentative, Long, Long>
        implements CustomerRepresentativeRepositoryInterface {

    /**
     * Instantiates a new Jpa customer representative repository.
     *
     * @param autoTx the auto tx
     */
    public JpaCustomerRepresentativeRepository(final TransactionalContext autoTx) {
        super(autoTx, "id"); // "id" is the identity field name in CustomerRepresentative
    }

    /**
     * Instantiates a new Jpa customer representative repository.
     *
     * @param puname the puname
     */
    public JpaCustomerRepresentativeRepository(final String puname) {
        super(puname, Application.settings().extendedPersistenceProperties(), "id");
    }

    @Override
    public Iterable<CustomerRepresentative> findByCustomer(Customer customer) {
        final Map<String, Object> params = new HashMap<>();
        params.put("customer", customer);
        return match("e.customer = :customer", params);
    }

    @Override
    public Iterable<CustomerRepresentative> findByCustomerVAT(VATNumber vatNumber) {
        final Map<String, Object> params = new HashMap<>();
        params.put("vat", vatNumber);
        // JPQL query joining CustomerRepresentative (e) with Customer (c)
        return match("e.customer.vatNumber = :vat", params);
    }

    @Override
    public Optional<CustomerRepresentative> findByEmail(RepresentativeEmail email) {
        final Map<String, Object> params = new HashMap<>();
        params.put("email", email);
        return matchOne("e.email = :email", params);
    }

    @Override
    public Optional<CustomerRepresentative> findBySystemUser(Username username) {
        final Map<String, Object> params = new HashMap<>();
        params.put("username", username);
        // Assumes CustomerRepresentative has a 'systemUsername' field of type Username
        return matchOne("e.systemUsername = :username", params);
    }

}