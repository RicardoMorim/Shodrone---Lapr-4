
package eapli.shodrone.shodroneusermanagement.application;


import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

/**
 * The type List cafeteria users controller.
 *
 * @author losa
 */
public class ListCafeteriaUsersController {
    private final AuthorizationService authz = AuthzRegistry.authorizationService();

    private final ShodroneUserRepository repo = PersistenceContext.repositories().shodroneUsers();

    /**
     * Active cafeteria users iterable.
     *
     * @return the iterable
     */
    public Iterable<ShodroneUser> activeCafeteriaUsers() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        return this.repo.findAllActive();
    }
}
