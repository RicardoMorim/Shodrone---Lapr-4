package eapli.backoffice.shodrone.app.backoffice.console.presentation;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.ActivateDeactivateUserAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.AddUserAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.authz.ListUsersAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.dronealaysisdslplugin.TestDroneDSLPluginAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figureanalysisdslplugin.TestDSLPluginAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.AddFigureAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.DecommissionFigureAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.ListAllActiveFiguresAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.SearchFiguresAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory.AddFigureCategoryAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory.ChangeStatusFigureCategoryUI;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory.EditFigureCategoryAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory.ListFigureCategoryAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.show.GenerateShowDSLAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.show.GenerateShowDSLUI;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal.SendProposalAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.proposaltemplate.RegisterProposalTemplateAction;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal.*;
import eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal.AddVideoToProposalAction;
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


/**
 * The type Main menu.
 */
public class MainMenu extends AbstractUI {

    private static final String RETURN_LABEL = "Return ";
    private static final int EXIT_OPTION = 0;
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

    private Menu buildMainMenu() {
        final Menu mainMenu = new Menu();
        int option = 1; // Start numbering from 1

        // My User Menu is always available to all users
        final Menu myUserMenu = new MyUserMenu();
        mainMenu.addSubMenu(option++, myUserMenu);

        if (!Application.settings().isMenuLayoutHorizontal()) {
            mainMenu.addItem(MenuItem.separator(SEPARATOR_LABEL));
        }

        // Admin User Management Menu
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.ADMIN)) {
            final Menu usersMenu = buildUsersMenu();
            mainMenu.addSubMenu(option++, usersMenu);
        }

        // Customer Management Menu - For CRM roles and Admin
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN)) {
            final Menu customersMenu = buildCustomersMenu();
            mainMenu.addSubMenu(option++, customersMenu);
        }

        // Figures Menu - Different options based on roles
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER,
                ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN)) {
            final Menu figuresMenu = buildFiguresMenu();
            mainMenu.addSubMenu(option++, figuresMenu);
        }

        // Figure Categories Menu - For Show Designer and Admin
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.CRM_COLLABORATOR,
                ShodroneRoles.ADMIN)) {
            final Menu categoriesMenu = buildFigureCategoriesMenu();
            mainMenu.addSubMenu(option++, categoriesMenu);
        }


        // Show Proposal Menu - For CRM roles and Admin
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.ADMIN, ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER)) {
            final Menu showProposalMenu = buildShowProposalMenu();
            mainMenu.addSubMenu(option++, showProposalMenu);
        }


        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.ADMIN, ShodroneRoles.DRONE_TECH)){
            final Menu pluginMenu = buildDSLPluginMenu();
            mainMenu.addSubMenu(option++, pluginMenu);
        }

        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.ADMIN, ShodroneRoles.DRONE_TECH, ShodroneRoles.SHOW_DESIGNER)) {
            final Menu dronesMenu = buildShowMenu();
            mainMenu.addSubMenu(option++, dronesMenu);
        }

        // Settings menu for admin only
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.ADMIN)) {
            final Menu settingsMenu = buildAdminSettingsMenu();
            mainMenu.addSubMenu(option++, settingsMenu);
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
        int option = 1; // Start numbering from 1

        menu.addItem(option++, "Register New Back-Office User", new AddUserAction()); // US211
        menu.addItem(option++, "List All Back-Office Users", new ListUsersAction()); // US213
        menu.addItem(option++, "Enable/Disable Back-Office User", new ActivateDeactivateUserAction()); // US212

        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }

    private Menu buildCustomersMenu() {
        final Menu menu = new Menu("Customer Management >");
        int option = 1; // Start numbering from 1

        // CRM Collaborator, CRM Manager, Admin
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN)) {
            menu.addItem(option++, "Register Customer with Representative", new RegisterCustomerAction()); // US220
            menu.addItem(option++, "Register Show Request", new RegisterShowRequestAction()); // US230
            menu.addItem(option++, "Edit Show Request", new EditShowRequestAction()); // US236
        }

        // Both CRM Collaborator and Manager can list client requests
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN)) {
            menu.addItem(option++, "List All Show Requests of a Client", new ListShowRequestsByClientAction()); // US235
        }


        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }

    private Menu buildFiguresMenu() {
        final Menu menu = new Menu("Figures Catalogue >");
        int option = 1; // Start numbering from 1

        // CRM Collaborator, CRM Manager, Admin
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER,
                ShodroneRoles.ADMIN)) {
            menu.addItem(option++, "List All Active Public Figures", new ListAllActiveFiguresAction()); // US231
            menu.addItem(option++, "Search Figures by Category/Keyword", new SearchFiguresAction()); // US232
        }

        // Only Show Designer and Admin can add figures
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN)) {
            menu.addItem(option++, "Add Figure to Public Catalogue", new AddFigureAction()); // US233
        }

        // Only CRM Manager and Admin can decommission figures
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN)) {
            menu.addItem(option++, "Decommission Figure from Catalogue", new DecommissionFigureAction()); // US234
        }

        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }


    private Menu buildFigureCategoriesMenu() {
        final Menu menu = new Menu("Figure Categories >");
        int option = 1; // Start numbering from 1

        // For CRM Collaborator and Show Designer and Admin
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.SHOW_DESIGNER,
                ShodroneRoles.ADMIN)) {
            menu.addItem(option++, "List All Figure Categories", new ListFigureCategoryAction());
        }

        // Only Show Designer and Admin
        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN)) {
            menu.addItem(option++, "Add Figure Category", new AddFigureCategoryAction());
            menu.addItem(option++, "Edit Figure Category", new EditFigureCategoryAction());
            menu.addItem(option++, "Activate/Inactivate Figure Category",
                    new ChangeStatusFigureCategoryUI()::show);
        }

        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }

    private Menu buildShowProposalMenu() {
        final Menu menu = new Menu("Show Proposal >");
        int option = 1;

        if (authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN)) {
            menu.addItem(option++, "Accept Show Request for Proposal", new CreateShowProposalAction()); // us 310
            menu.addItem(option++, "Add/ Remove drones from show proposal", new ManageDronesInProposalUIAction()); // us 311
            menu.addItem(option++, "Add Figure to Show Proposal", new AddFigureToProposalAction()); // us 312
            menu.addItem(option++, "Add Video to Show Proposal", new AddVideoToProposalAction()); // us 315
            menu.addItem(option++, "Send Show Proposal to Customer", new SendProposalAction()); // us 316
            menu.addItem(option++, "Accept Show Proposal for the creation of a show", new AcceptShowProposalAction()); // us 317
            menu.addItem(option++, "Create New Show Proposal Template", new RegisterProposalTemplateAction()); // us 318
            menu.addItem(option++, "Generate Show Proposal Document", new GenerateProposalDocumentAction());
        }

        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }

    private Menu buildDSLPluginMenu() {
        final Menu menu = new Menu("DSL Plugin Management");
        int option = 1;
        menu.addItem(option++, "Test Figure DSL Code", new TestDSLPluginAction());
        menu.addItem(option++, "Test Drone DSL code", new TestDroneDSLPluginAction());

        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);

        return menu;
    }

    private Menu buildShowMenu() {
        final Menu menu = new Menu("Show Management");
        int option = 1;
        menu.addItem(option++, "Test Show DSL code", new GenerateShowDSLAction());
        return menu;
    }

    @Override
    public String headline() {
        return "Shodrone Backoffice";
    }
}