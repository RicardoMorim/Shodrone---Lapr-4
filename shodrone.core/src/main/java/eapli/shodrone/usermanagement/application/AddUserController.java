
package eapli.shodrone.usermanagement.application;

import java.util.Calendar;
import java.util.Set;


import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.time.util.CurrentTimeCalendars;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneInternalEmailPolicy;
import eapli.shodrone.usermanagement.domain.EmailPolicy;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;


@UseCaseController
public class AddUserController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userSvc = AuthzRegistry.userService();
    private final EmailPolicy internalEmailPolicy = new ShodroneInternalEmailPolicy();

    public Role[] getRoleTypes() {
        return ShodroneRoles.nonUserValues();
    }

    public SystemUser addUser(final String username, final String password, final String firstName,
                              final String lastName,
                              final String email, final Set<Role> roles, final Calendar createdOn) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        // Validate email using the internal policy
        if (!internalEmailPolicy.isSatisfiedBy(email)) {
            throw new IllegalArgumentException("User email must belong to the @shodrone.com domain and be a valid format.");
        }

        return userSvc.registerNewUser(username, password, firstName, lastName, email, roles,
                createdOn);
    }

    public SystemUser addUser(final String username, final String password, final String firstName,
                              final String lastName,
                              final String email, final Set<Role> roles) {
        // Email validation will be done in the overloaded method
        return addUser(username, password, firstName, lastName, email, roles, CurrentTimeCalendars.now());
    }
}