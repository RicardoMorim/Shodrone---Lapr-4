
package eapli.shodrone.shodroneusermanagement.application;

import eapli.framework.application.ApplicationService;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.Optional;

/**
 * The type Shodrone user service.
 *
 * @author mcn
 */
@ApplicationService
public class ShodroneUserService {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ShodroneUserRepository repo = PersistenceContext.repositories().shodroneUsers();


    /**
     * Find cafeteria user by username optional.
     *
     * @param user the user
     * @return the optional
     */
    public Optional<ShodroneUser> findCafeteriaUserByUsername(final Username user) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);
        return repo.findByUsername(user);
    }

}
