package eapli.shodrone.customer.repositories;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.Username;

import java.util.Optional;

/**
 * The interface System user repository.
 */
public interface SystemUserRepository {
    /**
     * Find all active system users.
     *
     * @return an iterable of active system users
     */
    Iterable<SystemUser> findAllActive();

    /**
     * Find a system user by username.
     *
     * @param username the username to search for
     * @return an optional containing the system user if found
     */
    Optional<SystemUser> findByUsername(Username username);
}
