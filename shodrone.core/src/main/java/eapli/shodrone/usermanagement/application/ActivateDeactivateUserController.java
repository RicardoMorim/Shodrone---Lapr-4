
package eapli.shodrone.usermanagement.application;


import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;


/**
 * The type Activate deactivate user controller.
 */
@UseCaseController
public class ActivateDeactivateUserController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userSvc = AuthzRegistry.userService();

    /**
     * Active users iterable.
     *
     * @return the iterable
     */
    public Iterable<SystemUser> activeUsers() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        return userSvc.activeUsers();
    }

    /**
     * All users iterable.
     *
     * @return the iterable
     */
    public Iterable<SystemUser> allUsers() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        return userSvc.allUsers();
    }

    /**
     * Deactivate user system user.
     *
     * @param user the user
     * @return the system user
     */
    public SystemUser deactivateUser(final SystemUser user) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        return userSvc.deactivateUser(user);
    }

    /**
     * Activate user system user.
     *
     * @param user the user
     * @return the system user
     */
    public SystemUser activateUser(final SystemUser user) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        return userSvc.activateUser(user);
    }

    /**
     * Deactivated users iterable.
     *
     * @return the iterable
     */
    public Iterable<SystemUser> deactivatedUsers() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        return userSvc.deactivatedUsers();
    }

    /**
     * Activated users iterable.
     *
     * @return the iterable
     */
    public Iterable<SystemUser> activatedUsers() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        return userSvc.activeUsers();
    }
}
