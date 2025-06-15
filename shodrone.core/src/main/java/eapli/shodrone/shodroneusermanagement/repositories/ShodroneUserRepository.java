package eapli.shodrone.shodroneusermanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;

import java.util.Optional;

/**
 * The interface Shodrone user repository.
 */
public interface ShodroneUserRepository extends DomainRepository<Username, ShodroneUser> {

    /**
     * Returns the Shodrone user whose username is given.
     * This is equivalent to ofIdentity(name) now that Username is the PK.
     * It can be kept for semantic clarity or removed.
     *
     * @param name the username to search for
     * @return an Optional containing the ShodroneUser if found
     */
    default Optional<ShodroneUser> findByUsername(Username name) {
        return ofIdentity(name);
    }


    /**
     * Find all active iterable.
     *
     * @return iterable iterable
     */
    Iterable<ShodroneUser> findAllActive();
}
