package eapli.backoffice.shodrone.app.backoffice.console.presentation;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.AddUserAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.DeactivateUserAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.ListUsersAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.AddFigureAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.DecommissionFigureAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.ListAllActiveFiguresAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.SearchFiguresAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory.AddFigureCategoryAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory.ChangeFigureCategoryStatusUI;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory.EditFigureCategoryAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory.ListAllFigureCategoryAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.shodroneuser.AcceptRefuseSignupRequestAction;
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
    private static final int ACCEPT_REFUSE_SIGNUP_REQUEST_OPTION = 4;

    // MAIN MENU
    private static final int MY_USER_OPTION = 1;
    private static final int USERS_OPTION = 2;
    private static final int CUSTOMERS_OPTION = 3;
    private static final int SETTINGS_OPTION = 4;

    // CUSTOMERS AND SHOW REQUESTS
    private static final int REGISTER_CUSTOMER_OPTION = 1;
    private static final int REGISTER_SHOW_REQUEST_OPTION = 2;
    private static final int LIST_SHOW_REQUESTS_BY_CLIENT_OPTION = 3;
    private static final int EDIT_SHOW_REQUEST_OPTION = 4;
    private static final int ACCEPT_SHOW_REQUEST_FOR_PROPOSAL_OPTION = 5;
    private static final int SEARCH_FIGURES_OPTION = 6;
    private static final int ADD_FIGURE_OPTION = 7;
    private static final int DECOMMISSION_FIGURE_OPTION = 8;
    private static final int LIST_ALL_ACTIVE_FIGURES_OPTION = 9;
    private static final int ADD_FIGURE_CATEGORY_OPTION = 9;
    private static final int EDIT_FIGURE_CATEGORY_OPTION = 10;
    private static final int LIST_ALL_FIGURE_CATEGORY_OPTION = 11;
    private static final int CHANGE_FIGURE_CATEGORY_STATUS_OPTION = 12;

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

        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN)) {
            final Menu usersMenu = buildUsersMenu();
            mainMenu.addSubMenu(USERS_OPTION, usersMenu);
            // Settings menu for admin/power users
            final Menu settingsMenu = buildAdminSettingsMenu();
            mainMenu.addSubMenu(SETTINGS_OPTION, settingsMenu);
        }

        // Show Customers menu for CRM_COLLABORATOR, CRM_MANAGER, and ADMIN
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN)) {
            final Menu customersMenu = buildCustomersMenu();
            mainMenu.addSubMenu(CUSTOMERS_OPTION, customersMenu);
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
        final Menu menu = new Menu("Customers, Requests & Figures >"); // Updated menu title
        boolean crmOptionsAdded = false;
        // Options for CRM roles (and Admin)
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN)) {
            menu.addItem(REGISTER_CUSTOMER_OPTION, "Register Customer", new RegisterCustomerAction());
            menu.addItem(REGISTER_SHOW_REQUEST_OPTION, "Register Show Request", new RegisterShowRequestAction());
            if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN)) { // CRM Manager specific
                menu.addItem(LIST_SHOW_REQUESTS_BY_CLIENT_OPTION, "List Show Requests by Client", new ListShowRequestsByClientAction());
            }
            menu.addItem(EDIT_SHOW_REQUEST_OPTION, "Edit Show Request", new EditShowRequestAction());
            menu.addItem(ACCEPT_SHOW_REQUEST_FOR_PROPOSAL_OPTION, "Accept Show Request for Proposal", new AcceptShowRequestAction());
            menu.addItem(SEARCH_FIGURES_OPTION, "Search Figure Catalogue", new SearchFiguresAction());
            // Option for CRM Manager & Admin to Decommission Figure
            if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN)) {
                menu.addItem(DECOMMISSION_FIGURE_OPTION, "Decommission Figure", new DecommissionFigureAction());
            }

            menu.addItem(LIST_ALL_ACTIVE_FIGURES_OPTION, "List All Active Figures", new ListAllActiveFiguresAction());
            crmOptionsAdded = true;
        }

        // Options for SHOW_DESIGNER (and Admin) - kept separate for clarity if logic diverges further
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN)) {
            if (crmOptionsAdded) { // Add separator only if CRM options were actually added and Show Designer options are next
                menu.addItem(MenuItem.separator(SEPARATOR_LABEL));
            }
            menu.addItem(ADD_FIGURE_OPTION, "Add New Figure", new AddFigureAction());
        }

        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN)) {
            // Consider adding a separator if it makes sense visually
            // menu.addItem(MenuItem.separator(SEPARATOR_LABEL));
            menu.addItem(ADD_FIGURE_CATEGORY_OPTION, "Add Figure Category", new AddFigureCategoryAction());
            menu.addItem(EDIT_FIGURE_CATEGORY_OPTION, "Edit Figure Category", new EditFigureCategoryAction());
            menu.addItem(LIST_ALL_FIGURE_CATEGORY_OPTION, "List All Figure Categories", new ListAllFigureCategoryAction());
            menu.addItem(CHANGE_FIGURE_CATEGORY_STATUS_OPTION, "Change Figure Category Status", new ChangeFigureCategoryStatusUI()::show);



        }

        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS); // Add Exit option at the end of this submenu

        return menu;
    }


    @Override
    public String headline() {
        return "Shodrone Backoffice";
    }
}