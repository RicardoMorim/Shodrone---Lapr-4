
package eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.application;

import java.util.Optional;


import eapli.framework.application.ApplicationService;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.domain.ShodroneUser;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.domain.MecanographicNumber;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

/**
 * @author mcn
 */
@ApplicationService
public class ShodroneUserService {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ShodroneUserRepository repo = PersistenceContext.repositories().shodroneUsers();


    public Optional<ShodroneUser> findShodroneUserByMecNumber(final String mecNumber) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);
        return repo.ofIdentity(MecanographicNumber.valueOf(mecNumber));
    }

    public Optional<ShodroneUser> findCafeteriaUserByUsername(final Username user) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);
        return repo.findByUsername(user);
    }

}
