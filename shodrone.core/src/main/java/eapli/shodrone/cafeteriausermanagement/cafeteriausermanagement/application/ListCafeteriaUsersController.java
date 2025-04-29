
package eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.application;



import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.domain.ShodroneUser;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

/**
 *
 * @author losa
 */
public class ListCafeteriaUsersController {
    private final AuthorizationService authz = AuthzRegistry.authorizationService();

    private final ShodroneUserRepository repo = PersistenceContext.repositories().shodroneUsers();

    public Iterable<ShodroneUser> activeCafeteriaUsers() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        return this.repo.findAllActive();
    }
}
