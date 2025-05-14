package eapli.backoffice.shodrone.app.backoffice.console.presentation;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.AddUserUI;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.DeactivateUserAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.ListUsersAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.shodroneuser.AcceptRefuseSignupRequestAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.RegisterShowRequestAction;
import eapli.framework.actions.Actions;
import eapli.framework.actions.menu.Menu;
import eapli.framework.actions.menu.MenuItem;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.presentation.console.ExitWithMessageAction;
import eapli.framework.presentation.console.menu.HorizontalMenuRenderer;
import eapli.framework.presentation.console.menu.MenuItemRenderer;
import eapli.framework.presentation.console.menu.MenuRenderer;
import eapli.framework.presentation.console.menu.VerticalMenuRenderer;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.app.common.console.presentation.authz.MyUserMenu;
import eapli.shodrone.app.common.console.presentation.customer.RegisterCustomerAction;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import eapli.shodrone.Application;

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
    private static final int REGISTER_SHOW_REQUEST_OPTION = 2; // New option for Show Request


    private static final String SEPARATOR_LABEL = "--------------";


    private final AuthorizationService authz = AuthzRegistry.authorizationService();

    @Override
    public boolean show() {
        drawFormTitle();
        return doShow();
    }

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

    @Override
    public String headline() {
        return authz.session().map(s -> "SHODRONE [ @" + s.authenticatedUser().identity() + " ]")
                .orElse("SHODRONE [ ==Anonymous== ]");
    }

    private Menu buildMainMenu() {
        final Menu mainMenu = new Menu();

        final Menu myUserMenu = new MyUserMenu();
        mainMenu.addSubMenu(MY_USER_OPTION, myUserMenu);

        if (!Application.settings().isMenuLayoutHorizontal()) {
            mainMenu.addItem(MenuItem.separator(SEPARATOR_LABEL));
        }

        // User management options for POWER_USER or ADMIN
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN)) {
            final Menu usersMenu = buildUsersMenu();
            mainMenu.addSubMenu(USERS_OPTION, usersMenu);
        }

        // Customer and Show Request management for CRM_COLLABORATOR or ADMIN
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN)) {
            final Menu customersMenu = buildCustomersMenu();
            mainMenu.addSubMenu(CUSTOMERS_OPTION, customersMenu);
        }

        // Settings menu for POWER_USER or ADMIN (should come after Customers if both are present)
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN)) {
            final Menu settingsMenu = buildAdminSettingsMenu();
            mainMenu.addSubMenu(SETTINGS_OPTION, settingsMenu);
        }


        if (!Application.settings().isMenuLayoutHorizontal()) {
            mainMenu.addItem(MenuItem.separator(SEPARATOR_LABEL));
        }

        mainMenu.addItem(EXIT_OPTION, "Exit", new ExitWithMessageAction("Bye, Bye"));

        return mainMenu;
    }

    private Menu buildAdminSettingsMenu() {
        final Menu menu = new Menu("Settings >");
        // Add settings options here if any
        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }

    private Menu buildUsersMenu() {
        final Menu menu = new Menu("Users >");
        menu.addItem(ADD_USER_OPTION, "Add User", new AddUserUI()::show);
        menu.addItem(LIST_USERS_OPTION, "List all Users", new ListUsersAction());
        menu.addItem(DEACTIVATE_USER_OPTION, "Deactivate User", new DeactivateUserAction());
        menu.addItem(ACCEPT_REFUSE_SIGNUP_REQUEST_OPTION, "Accept/Refuse Signup Request",
                new AcceptRefuseSignupRequestAction());
        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }

    private Menu buildCustomersMenu() {
        final Menu menu = new Menu("Customers >");
        menu.addItem(REGISTER_CUSTOMER_OPTION, "Register Customer", new RegisterCustomerAction());
        menu.addItem(REGISTER_SHOW_REQUEST_OPTION, "Register Show Request", new RegisterShowRequestAction());
        // Add other customer-related actions here later
        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }
}
