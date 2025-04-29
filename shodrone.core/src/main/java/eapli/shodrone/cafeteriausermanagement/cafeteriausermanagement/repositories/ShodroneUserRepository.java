package eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.domain.MecanographicNumber;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.domain.ShodroneUser;

import java.util.Optional;

public interface ShodroneUserRepository extends DomainRepository<MecanographicNumber, ShodroneUser> {

    /**
     * Returns the cafeteria user (utente) whose username is given.
     *
     * @param name
     *            the username to search for
     * @return
     */
    Optional<ShodroneUser> findByUsername(Username name);

    /**
     * Returns the cafeteria user (utente) with the given mecanographic number.
     *
     * @param number
     * @return
     */
    default Optional<ShodroneUser> findByMecanographicNumber(
            final MecanographicNumber number) {
        return ofIdentity(number);
    }

    /**
     *
     * @return
     */
    Iterable<ShodroneUser> findAllActive();
}
