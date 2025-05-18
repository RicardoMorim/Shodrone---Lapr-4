
package eapli.shodrone.infrastructure.bootstrapers;

import eapli.framework.actions.Action;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.HashSet;
import java.util.Set;

/**
 * The type Master users bootstrapper.
 */
public class MasterUsersBootstrapper extends UsersBootstrapperBase implements Action {

    @Override
    public boolean execute() {
        // Register Admin user - this is a "normal user"
        registerAdmin(TestDataConstants.ADMIN_USERNAME,
                TestDataConstants.PASSWORD1,
                "Jane", "Doe Admin",
                TestDataConstants.ADMIN_EMAIL,
                TestDataConstants.ADMIN_PHONE);
        return true;
    }

    /**
     * Registers the main administrator user.
     * This user will have both a SystemUser and a ShodroneUser.
     */
    private void registerAdmin(final String username, final String password, final String firstName,
                               final String lastName, final String email, final String phoneNumberStr) { // Added phoneNumberStr
        final Set<Role> roles = new HashSet<>();
        roles.add(ShodroneRoles.ADMIN);
        // Call the registerUser method from UsersBootstrapperBase that handles ShodroneUser creation
        registerUser(username, password, firstName, lastName, email, roles, phoneNumberStr);
    }
}
