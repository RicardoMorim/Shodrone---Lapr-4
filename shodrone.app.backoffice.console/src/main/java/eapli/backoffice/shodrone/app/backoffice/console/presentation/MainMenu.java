package eapli.backoffice.shodrone.app.backoffice.console.presentation;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.AddUserAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.DeactivateUserAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.ListUsersAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.shodroneuser.AcceptRefuseSignupRequestAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.ListShowRequestsByClientAction; // Import the new action
import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.RegisterShowRequestAction;
import eapli.framework.actions.Actions;
import eapli.framework.actions.menu.Menu;
import eapli.framework.actions.menu.MenuItem;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ExitWithMessageAction;
import eapli.framework.presentation.console.ShowMessageAction;
import eapli.framework.presentation.console.menu.HorizontalMenuRenderer;
import eapli.framework.presentation.console.menu.MenuItemRenderer;
import eapli.framework.presentation.console.menu.MenuRenderer;
import eapli.framework.presentation.console.menu.VerticalMenuRenderer;
import eapli.shodrone.Application;
import eapli.shodrone.app.common.console.ShodroneBaseApplication;
import eapli.shodrone.app.common.console.presentation.authz.MyUserMenu;
import eapli.shodrone.app.common.console.presentation.customer.RegisterCustomerAction;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;


public class MainMenu extends AbstractUI {

    private static final String RETURN_LABEL = "Return ";

    private static final int EXIT_OPTION = 0;

    // USERS
    private static final int ADD_USER_OPTION = 1;
    private static final int LIST_USERS_OPTION = 2;
    private static final int DEACTIVATE_USER_OPTION = 3;
    private static final int ACCEPT_REFUSE_SIGNUP_REQUEST_OPTION = 4;

    // MAIN MENU
    private static final int MY_USER_OPTION = 1;
    private static final int USERS_OPTION = 2;
    private static final int SETTINGS_OPTION = 4;


    // CUSTOMERS MENU
    private static final int CUSTOMERS_OPTION = 3; // Assign a number
    private static final int REGISTER_CUSTOMER_OPTION = 1; // Option within Customers menu
    private static final int REGISTER_SHOW_REQUEST_OPTION = 2;
    private static final int LIST_SHOW_REQUESTS_BY_CLIENT_OPTION = 3; // New option


    private static final String SEPARATOR_LABEL = "--------------";

    private final AuthorizationService authz = AuthzRegistry.authorizationService();

    @Override
    public boolean show() {
        drawFormTitle();
        return doShow();
    }

    /**
     * @return true if the user selected the exit option
     */
    @Override
    public boolean doShow() {
        final Menu menu = buildMainMenu();
        final MenuRenderer renderer;
        if (Application.settings().isMenuLayoutHorizontal()) {
            renderer = new HorizontalMenuRenderer(menu, MenuItemRenderer.DEFAULT);
        } else {
            renderer = new VerticalMenuRenderer(menu, MenuItemRenderer.DEFAULT);
        }
        return renderer.render();
    }


    private Menu buildMainMenu() {
        final Menu mainMenu = new Menu();

        final Menu myUserMenu = new MyUserMenu();
        mainMenu.addSubMenu(MY_USER_OPTION, myUserMenu);

        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN)) {
            final Menu usersMenu = buildUsersMenu();
            mainMenu.addSubMenu(USERS_OPTION, usersMenu);
            final Menu customersMenu = buildCustomersMenu(); // Build customers menu
            mainMenu.addSubMenu(CUSTOMERS_OPTION, customersMenu); // Add customers menu
            final Menu settingsMenu = buildAdminSettingsMenu();
            mainMenu.addSubMenu(SETTINGS_OPTION, settingsMenu);
        } else if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_MANAGER, ShodroneRoles.CRM_COLLABORATOR)) {
            // If not ADMIN/POWER_USER, but CRM role, still show Customers Menu
            final Menu customersMenu = buildCustomersMenu();
            mainMenu.addSubMenu(CUSTOMERS_OPTION, customersMenu);
        }


        mainMenu.addItem(MenuItem.separator(SEPARATOR_LABEL));

        mainMenu.addItem(EXIT_OPTION, "Exit", new ExitWithMessageAction("Bye, Bye"));

        return mainMenu;
    }

    private Menu buildAdminSettingsMenu() {
        final Menu menu = new Menu("Settings >");

        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);

        return menu;
    }

    private Menu buildUsersMenu() {
        final Menu menu = new Menu("Users >");

        menu.addItem(ADD_USER_OPTION, "Add User", new AddUserAction());
        menu.addItem(LIST_USERS_OPTION, "List Users", new ListUsersAction());
        menu.addItem(DEACTIVATE_USER_OPTION, "Deactivate User", new DeactivateUserAction());
        menu.addItem(ACCEPT_REFUSE_SIGNUP_REQUEST_OPTION, "Accept/Refuse Signup Request",
                new AcceptRefuseSignupRequestAction());
        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);

        return menu;
    }

    // Method to build the Customers Menu
    private Menu buildCustomersMenu() {
        final Menu menu = new Menu("Customers & Show Requests >"); // Renamed for clarity

        // Only add options if the user has the required roles
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_MANAGER, ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN, ShodroneRoles.POWER_USER)) {
            menu.addItem(REGISTER_CUSTOMER_OPTION, "Register New Customer", new RegisterCustomerAction());
            menu.addItem(REGISTER_SHOW_REQUEST_OPTION, "Register New Show Request", new RegisterShowRequestAction());
            menu.addItem(LIST_SHOW_REQUESTS_BY_CLIENT_OPTION, "List Show Requests by Client", new ListShowRequestsByClientAction()); // Add new menu item
        } else {
            // Optionally, add a message or fewer options if roles are more granularly checked here
            menu.addItem(MenuItem.separator(" (No permissions for some actions) "));
        }
        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }


    @Override
    public String headline() {
        return "Shodrone Backoffice";
    }
}