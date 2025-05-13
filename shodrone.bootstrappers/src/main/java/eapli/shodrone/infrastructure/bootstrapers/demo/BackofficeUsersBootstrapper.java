// filepath: c:\Users\Ricar\Desktop\sem4pi-2024-2025-sem4pi_2024_2025_g02\shodrone.bootstrappers\src\main\java\eapli\shodrone\infrastructure\bootstrapers\demo\BackofficeUsersBootstrapper.java
package eapli.shodrone.infrastructure.bootstrapers.demo;

import java.util.HashSet;
import java.util.Set;

import eapli.shodrone.infrastructure.bootstrapers.TestDataConstants;
import eapli.shodrone.infrastructure.bootstrapers.UsersBootstrapperBase;
import eapli.framework.actions.Action;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;


/**
 * Creates demo backoffice users (excluding admin and poweruser, which are handled elsewhere).
 * @author Paulo Gandra Sousa
 */
public class BackofficeUsersBootstrapper extends UsersBootstrapperBase implements Action {

    @Override
    public boolean execute() {
        // Register users for each specific role *except* admin and poweruser as they are being created in the MasterUsersBootstrapper
        registerCrmManager("crmmanager", TestDataConstants.PASSWORD1, "CRM", "Manager", "crm.manager@shodrone.org");
        registerCrmCollaborator("crmcollab", TestDataConstants.PASSWORD1, "CRM", "Collaborator", "crm.collab@shodrone.org");
        registerShowDesigner("showdesigner", TestDataConstants.PASSWORD1, "Show", "Designer", "show.designer@shodrone.org");
        registerDroneTech("dronetech", TestDataConstants.PASSWORD1, "Drone", "Technician", "drone.tech@shodrone.org");

        return true;
    }



    // Keep methods for other roles
    private void registerCrmManager(final String username, final String password,
                                    final String firstName, final String lastName, final String email) {
        final Set<Role> roles = new HashSet<>();
        roles.add(ShodroneRoles.CRM_MANAGER);
        registerUser(username, password, firstName, lastName, email, roles);
    }

    private void registerCrmCollaborator(final String username, final String password,
                                         final String firstName, final String lastName, final String email) {
        final Set<Role> roles = new HashSet<>();
        roles.add(ShodroneRoles.CRM_COLLABORATOR);
        registerUser(username, password, firstName, lastName, email, roles);
    }

    private void registerShowDesigner(final String username, final String password,
                                      final String firstName, final String lastName, final String email) {
        final Set<Role> roles = new HashSet<>();
        roles.add(ShodroneRoles.SHOW_DESIGNER);
        registerUser(username, password, firstName, lastName, email, roles);
    }

    private void registerDroneTech(final String username, final String password,
                                   final String firstName, final String lastName, final String email) {
        final Set<Role> roles = new HashSet<>();
        roles.add(ShodroneRoles.DRONE_TECH);
        registerUser(username, password, firstName, lastName, email, roles);
    }
}