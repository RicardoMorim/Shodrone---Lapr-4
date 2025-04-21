package console.presentation.authz;

import eapli.framework.actions.Actions;
import eapli.framework.actions.menu.Menu;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.menu.MenuItemRenderer;
import eapli.framework.presentation.console.menu.MenuRenderer;
import eapli.framework.presentation.console.menu.VerticalMenuRenderer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import usermanagement.application.AddUserController;


import java.util.HashSet;
import java.util.Set;

public class AddUserUI extends AbstractUI {
    private static final Logger LOGGER = LogManager.getLogger(AddUserUI.class);
    private AddUserController theController;

    /**
     * @return
     */
    @Override
    protected boolean doShow() {
        final String username = Console.readLine("Username: ");
        final String password = Console.readLine("Password: ");
        final String email = Console.readLine("Email: ");
        final String firstName = Console.readLine("First Name: ");
        final String lastName = Console.readLine("Last Name: ");

        final Set<Role> roleTypes = new HashSet<>();

        boolean show;
        do {
            show = showRoles(roleTypes);
        } while (!show);

        try {
            theController.addUser(username, password, email, firstName, lastName, roleTypes);
        } catch (final IntegrityViolationException e) {
            System.out.println("User already exists");
        }catch (final ConcurrencyException e){
            LOGGER.error("This shouldn't happen", e);
            System.out.println("There was an unexpected error. Please try again later.");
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
        rolesMenu.addItem(counter++, "No Role", Actions.SUCCESS);
        for (final Role roleType : theController.getRoleTypes()) {
            rolesMenu.addItem(counter++, roleType.toString(), () -> roleTypes.add(roleType));
        }
        return rolesMenu;
    }

    /**
     * @return
     */
    @Override
    public String headline() {
        return "Add User";
    }
}
