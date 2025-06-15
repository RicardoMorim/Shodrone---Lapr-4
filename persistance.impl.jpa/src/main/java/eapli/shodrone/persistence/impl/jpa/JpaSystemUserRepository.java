package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.customer.repositories.SystemUserRepository;

import javax.swing.text.html.Option;
import java.util.Optional;

/**
 * The type Jpa system user repository.
 */
public class JpaSystemUserRepository
        extends JpaAutoTxRepository<SystemUser, Username, Username> implements SystemUserRepository {

    /**
     * Instantiates a new Jpa system user repository.
     *
     * @param autoTx the auto tx
     */
    public JpaSystemUserRepository(final TransactionalContext autoTx) {
        super(autoTx, "username");
    }

    /**
     * Instantiates a new Jpa system user repository.
     *
     * @param puname the puname
     */
    public JpaSystemUserRepository(final String puname) {
        super(puname, Application.settings().extendedPersistenceProperties(), "username");
    }

    @Override
    public Iterable<SystemUser> findAllActive() {
        return match("e.active = true");
    }

    @Override
    public Optional<SystemUser> findByUsername(Username username) {
        return ofIdentity(username);
    }
}
