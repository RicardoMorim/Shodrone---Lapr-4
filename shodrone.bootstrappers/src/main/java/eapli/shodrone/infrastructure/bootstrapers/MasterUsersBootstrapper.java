
package eapli.shodrone.infrastructure.bootstrapers;

import java.util.HashSet;
import java.util.Set;


import eapli.framework.actions.Action;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

public class MasterUsersBootstrapper extends UsersBootstrapperBase implements Action {

    @Override
    public boolean execute() {
        registerAdmin("admin", TestDataConstants.PASSWORD1, "Jane", "Doe Admin",
                "jane.admin@shodrone.com");
        return true;
    }

    /**
     *
     */
    private void registerAdmin(final String username, final String password, final String firstName,
                               final String lastName, final String email) {
        final Set<Role> roles = new HashSet<>();
        roles.add(ShodroneRoles.ADMIN);

        registerUser(username, password, firstName, lastName, email, roles);
    }
}
