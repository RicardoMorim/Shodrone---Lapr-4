
package eapli.backoffice.shodrone.app.backoffice.console.presentation.authz;

import java.util.HashSet;
import java.util.Set;


import eapli.framework.actions.Actions;
import eapli.framework.actions.menu.Menu;
import eapli.framework.actions.menu.MenuItem;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.menu.MenuItemRenderer;
import eapli.framework.presentation.console.menu.MenuRenderer;
import eapli.framework.presentation.console.menu.VerticalMenuRenderer;
import eapli.shodrone.usermanagement.application.AddUserController;

/**
 * UI for adding a user to the application.
 *
 */
@SuppressWarnings("java:S106")
public class AddUserUI extends AbstractUI {

    private final AddUserController theController = new AddUserController();

    @Override
    protected boolean doShow() {
        // UtenteApp
        final String username = Console.readLine("Username (this will be the login ID):");
        final String password = Console.readLine("Password:");
        final String firstName = Console.readLine("First Name:");
        final String lastName = Console.readLine("Last Name:");
        final String email = Console.readLine("E-Mail (e.g., user@shodrone.com):");
        final String phoneNumber = Console.readLine("Phone Number (e.g., +351912345678):");

        final Set<Role> roleTypes = new HashSet<>();
        boolean show;
        do {
            show = showRoles(roleTypes);
        } while (!show);

        try {
            this.theController.addUser(username, password, firstName, lastName, email, roleTypes, phoneNumber);
            System.out.println("User added successfully (SystemUser and ShodroneUser).");
        } catch (final IntegrityViolationException e) {
            System.out.println("That username or email is already in use, or another integrity issue occurred.");
        } catch (final IllegalArgumentException e) {
            System.out.println("Error: Invalid data provided. " + e.getMessage());
        } catch (final RuntimeException e) { // Catch the wrapper from controller if ShodroneUser fails
            System.out.println("Error during user creation: " + e.getMessage());
        }

        return false;
    }

    private boolean showRoles(final Set<Role> roleTypes) {
        final Menu rolesMenu = buildRolesMenu(roleTypes);
        final MenuRenderer renderer = new VerticalMenuRenderer(rolesMenu, MenuItemRenderer.DEFAULT);
        return renderer.render();
    }

    private Menu buildRolesMenu(final Set<Role> roleTypes) {
        final Menu rolesMenu = new Menu();
        int counter = 0;
        rolesMenu.addItem(MenuItem.of(counter++, "No Role", Actions.SUCCESS));
        for (final Role roleType : theController.getRoleTypes()) {
            rolesMenu.addItem(
                    MenuItem.of(counter++, roleType.toString(), () -> roleTypes.add(roleType)));
        }
        return rolesMenu;
    }

    @Override
    public String headline() {
        return "Add User";
    }
}
