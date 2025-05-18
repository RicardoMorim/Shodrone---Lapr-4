package eapli.backoffice.shodrone.app.backoffice.console.presentation;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.AddUserAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.ActivateDeactivateUserAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.ListUsersAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.AddFigureAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.DecommissionFigureAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.ListAllActiveFiguresAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.SearchFiguresAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory.AddFigureCategoryAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory.ChangeFigureCategoryStatusUI;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory.EditFigureCategoryAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory.ListAllFigureCategoryAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.AcceptShowRequestAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.EditShowRequestAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.ListShowRequestsByClientAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.RegisterShowRequestAction;
import eapli.framework.actions.Actions;
import eapli.framework.actions.menu.Menu;
import eapli.framework.actions.menu.MenuItem;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ExitWithMessageAction;
import eapli.framework.presentation.console.menu.HorizontalMenuRenderer;
import eapli.framework.presentation.console.menu.MenuItemRenderer;
import eapli.framework.presentation.console.menu.MenuRenderer;
import eapli.framework.presentation.console.menu.VerticalMenuRenderer;
import eapli.shodrone.Application;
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

    // MAIN MENU
    private static final int MY_USER_OPTION = 1;
    private static final int USERS_OPTION = 2;
    private static final int CUSTOMERS_OPTION = 3;
    private static final int FIGURES_OPTION = 4;
    private static final int FIGURE_CATEGORIES_OPTION = 5;
    private static final int SETTINGS_OPTION = 6;

    // CUSTOMERS AND SHOW REQUESTS
    private static final int REGISTER_CUSTOMER_OPTION = 1;
    private static final int REGISTER_SHOW_REQUEST_OPTION = 2;
    private static final int LIST_SHOW_REQUESTS_BY_CLIENT_OPTION = 3;
    private static final int EDIT_SHOW_REQUEST_OPTION = 4;
    private static final int ACCEPT_SHOW_REQUEST_FOR_PROPOSAL_OPTION = 5;

    // FIGURES
    private static final int LIST_ALL_ACTIVE_FIGURES_OPTION = 1;
    private static final int SEARCH_FIGURES_OPTION = 2;
    private static final int ADD_FIGURE_OPTION = 3;
    private static final int DECOMMISSION_FIGURE_OPTION = 4;

    // FIGURE CATEGORIES
    private static final int ADD_FIGURE_CATEGORY_OPTION = 1;
    private static final int EDIT_FIGURE_CATEGORY_OPTION = 2;
    private static final int LIST_ALL_FIGURE_CATEGORY_OPTION = 3;
    private static final int CHANGE_FIGURE_CATEGORY_STATUS_OPTION = 4;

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

        if (!Application.settings().isMenuLayoutHorizontal()) {
            mainMenu.addItem(MenuItem.separator(SEPARATOR_LABEL));
        }

        // Admin User Management Menu
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.ADMIN)) {
            final Menu usersMenu = buildUsersMenu();
            mainMenu.addSubMenu(USERS_OPTION, usersMenu);
        }

        // Customer Management Menu - For CRM roles and Admin
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN)) {
            final Menu customersMenu = buildCustomersMenu();
            mainMenu.addSubMenu(CUSTOMERS_OPTION, customersMenu);
        }

        // Figures Menu - Different options based on roles
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER,
                ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN)) {
            final Menu figuresMenu = buildFiguresMenu();
            mainMenu.addSubMenu(FIGURES_OPTION, figuresMenu);
        }

        // Figure Categories Menu - For Show Designer and Admin
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.CRM_COLLABORATOR,
                ShodroneRoles.ADMIN)) {
            final Menu categoriesMenu = buildFigureCategoriesMenu();
            mainMenu.addSubMenu(FIGURE_CATEGORIES_OPTION, categoriesMenu);
        }

        // Settings menu for admin only
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.ADMIN)) {
            final Menu settingsMenu = buildAdminSettingsMenu();
            mainMenu.addSubMenu(SETTINGS_OPTION, settingsMenu);
        }

        if (!Application.settings().isMenuLayoutHorizontal()) {
            mainMenu.addItem(MenuItem.separator(SEPARATOR_LABEL));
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

        menu.addItem(ADD_USER_OPTION, "Register New Back-Office User", new AddUserAction()); // US211
        menu.addItem(LIST_USERS_OPTION, "List All Back-Office Users", new ListUsersAction()); // US213
        menu.addItem(DEACTIVATE_USER_OPTION, "Enable/Disable Back-Office User", new ActivateDeactivateUserAction()); // US212

        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }

    private Menu buildCustomersMenu() {
        final Menu menu = new Menu("Customer Management >");

        // CRM Collaborator, CRM Manager, Admin
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN)) {
            menu.addItem(REGISTER_CUSTOMER_OPTION, "Register Customer with Representative", new RegisterCustomerAction()); // US220
            menu.addItem(REGISTER_SHOW_REQUEST_OPTION, "Register Show Request", new RegisterShowRequestAction()); // US230
            menu.addItem(EDIT_SHOW_REQUEST_OPTION, "Edit Show Request", new EditShowRequestAction()); // US236
        }

        // Both CRM Collaborator and Manager can list client requests
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN)) {
            menu.addItem(LIST_SHOW_REQUESTS_BY_CLIENT_OPTION, "List All Show Requests of a Client", new ListShowRequestsByClientAction()); // US235
        }

        // Option for handling show requests
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN)) {
            menu.addItem(ACCEPT_SHOW_REQUEST_FOR_PROPOSAL_OPTION, "Accept Show Request for Proposal", new AcceptShowRequestAction());
        }

        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }

    private Menu buildFiguresMenu() {
        final Menu menu = new Menu("Figures Catalogue >");

        // CRM Collaborator, CRM Manager, Admin
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER,
                ShodroneRoles.ADMIN)) {
            menu.addItem(LIST_ALL_ACTIVE_FIGURES_OPTION, "List All Active Public Figures", new ListAllActiveFiguresAction()); // US231
            menu.addItem(SEARCH_FIGURES_OPTION, "Search Figures by Category/Keyword", new SearchFiguresAction()); // US232
        }

        // Only Show Designer and Admin can add figures
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN)) {
            menu.addItem(ADD_FIGURE_OPTION, "Add Figure to Public Catalogue", new AddFigureAction()); // US233
        }

        // Only CRM Manager and Admin can decommission figures
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN)) {
            menu.addItem(DECOMMISSION_FIGURE_OPTION, "Decommission Figure from Catalogue", new DecommissionFigureAction()); // US234
        }

        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }

    private Menu buildFigureCategoriesMenu() {
        final Menu menu = new Menu("Figure Categories >");

        // For CRM Collaborator and Show Designer and Admin
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.SHOW_DESIGNER,
                ShodroneRoles.ADMIN)) {
            menu.addItem(LIST_ALL_FIGURE_CATEGORY_OPTION, "List All Figure Categories", new ListAllFigureCategoryAction()); // US247
        }

        // Only Show Designer and Admin
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN)) {
            menu.addItem(ADD_FIGURE_CATEGORY_OPTION, "Add Figure Category", new AddFigureCategoryAction()); // US245
            menu.addItem(EDIT_FIGURE_CATEGORY_OPTION, "Edit Figure Category", new EditFigureCategoryAction()); // US246
            menu.addItem(CHANGE_FIGURE_CATEGORY_STATUS_OPTION, "Activate/Inactivate Figure Category",
                    new ChangeFigureCategoryStatusUI()::show); // US248
        }

        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }

    @Override
    public String headline() {
        return "Shodrone Backoffice";
    }
}