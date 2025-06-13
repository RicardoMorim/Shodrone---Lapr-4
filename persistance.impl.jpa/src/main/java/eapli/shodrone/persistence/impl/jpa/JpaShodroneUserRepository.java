package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * The type Jpa shodrone user repository.
 */
class JpaShodroneUserRepository
        extends JpaAutoTxRepository<ShodroneUser, Username, Username>
        implements ShodroneUserRepository {

    /**
     * Instantiates a new Jpa shodrone user repository.
     *
     * @param autoTx the auto tx
     */
    public JpaShodroneUserRepository(final TransactionalContext autoTx) {
        super(autoTx, "username");
    }

    /**
     * Instantiates a new Jpa shodrone user repository.
     *
     * @param puname the puname
     */
    public JpaShodroneUserRepository(final String puname) {
        super(puname, Application.settings().extendedPersistenceProperties(), "username");
    }


    @Override
    public Iterable<ShodroneUser> findAllActive() {
        return match("e.systemUser.active = true");
    }

}
