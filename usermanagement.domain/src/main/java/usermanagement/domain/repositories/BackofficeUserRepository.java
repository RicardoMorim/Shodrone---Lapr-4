package usermanagement.domain.repositories;

import java.util.Optional;


import eapli.framework.domain.repositories.DomainRepository;
import eapli.framework.infrastructure.authz.domain.model.Username;
import usermanagement.domain.model.CafeteriaUser;
import usermanagement.domain.model.MecanographicNumber;


public interface BackofficeUserRepository extends DomainRepository<MecanographicNumber, CafeteriaUser> {

    /**
     * returns the cafeteria user (utente) whose username is given
     *
     * @param name
     *             the username to search for
     * @return the cafeteria user (utente) whose username is given
     */
    Optional<CafeteriaUser> findByUsername(Username name);

    /**
     * Returns all active users.
     *
     * @return all active users
     */
    Iterable<CafeteriaUser> findAllActive();
}
