package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.shodrone.infrastructure.bootstrapers.TestDataConstants;
import eapli.shodrone.infrastructure.bootstrapers.UsersBootstrapperBase;
import eapli.shodrone.usermanagement.domain.PhoneNumber;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;


/**
 * Creates demo backoffice users (excluding admin and poweruser, which are handled elsewhere).
 *
 * @author Paulo Gandra Sousa
 */
public class BackofficeUsersBootstrapper extends UsersBootstrapperBase implements Action {

    @Override
    public boolean execute() {
        Calendar createdOn = Calendar.getInstance();
        // Register users for each specific role except admin and poweruser as they are being created in the MasterUsersBootstrapper
        registerCrmManager("crmmanager", TestDataConstants.PASSWORD1, "CRM", "Manager", "crm.manager@shodrone.com", PhoneNumber.valueOf(TestDataConstants.DEFAULT_PHONE));
        registerCrmCollaborator("crmcollab", TestDataConstants.PASSWORD1, "CRM", "Collaborator", "crm.collab@shodrone.com", PhoneNumber.valueOf(TestDataConstants.DEFAULT_PHONE));
        registerShowDesigner("showdesigner", TestDataConstants.PASSWORD1, "Show", "Designer", "show.designer@shodrone.com", PhoneNumber.valueOf(TestDataConstants.DEFAULT_PHONE));
        registerDroneTech("dronetech", TestDataConstants.PASSWORD1, "Drone", "Technician", "drone.tech@shodrone.com", PhoneNumber.valueOf(TestDataConstants.DEFAULT_PHONE));

        return true;
    }


    // Keep methods for other roles
    private void registerCrmManager(final String username, final String password,
                                    final String firstName, final String lastName, final String email, PhoneNumber number) {
        final Set<Role> roles = new HashSet<>();
        roles.add(ShodroneRoles.CRM_MANAGER);
        registerUser(username, password, firstName, lastName, email, roles, number.number());
    }

    private void registerCrmCollaborator(final String username, final String password,
                                         final String firstName, final String lastName, final String email, PhoneNumber number) {
        final Set<Role> roles = new HashSet<>();
        roles.add(ShodroneRoles.CRM_COLLABORATOR);
        registerUser(username, password, firstName, lastName, email, roles, number.number());
    }

    private void registerShowDesigner(final String username, final String password,
                                      final String firstName, final String lastName, final String email, PhoneNumber number) {
        final Set<Role> roles = new HashSet<>();
        roles.add(ShodroneRoles.SHOW_DESIGNER);
        registerUser(username, password, firstName, lastName, email, roles, number.number());
    }

    private void registerDroneTech(final String username, final String password,
                                   final String firstName, final String lastName, final String email, PhoneNumber number) {
        final Set<Role> roles = new HashSet<>();
        roles.add(ShodroneRoles.DRONE_TECH);
        registerUser(username, password, firstName, lastName, email, roles, number.number());
    }
}