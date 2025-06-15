package eapli.shodrone.app.user.console.presentation;


import eapli.shodrone.app.common.console.presentation.authz.MyUserMenu;
import eapli.framework.actions.menu.Menu;
import eapli.framework.actions.menu.MenuItem;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.presentation.console.ExitWithMessageAction;
import eapli.framework.presentation.console.menu.MenuItemRenderer;
import eapli.framework.presentation.console.menu.MenuRenderer;
import eapli.framework.presentation.console.menu.VerticalMenuRenderer;
import eapli.shodrone.app.user.console.presentation.myProposals.AcceptShowProposalAction;
import eapli.shodrone.app.user.console.presentation.myProposals.AnalyseShowProposalAction;
import eapli.shodrone.app.user.console.presentation.myProposals.RejectShowProposalAction;
import eapli.shodrone.app.user.console.presentation.myshows.CheckShowsDatesAction;
import eapli.shodrone.app.user.console.presentation.myshows.GetShowInformationAction;

/**
 * The type Main menu.
 *
 * @author Paulo Gandra Sousa
 */
public class MainMenu extends CustomerShodroneUI {

    private static final String SEPARATOR_LABEL = "--------------";

    private static final int EXIT_OPTION = 0;

    // MAIN MENU
    private static final int MY_USER_OPTION = 1;

    private static final int ANALYSE_PROPOSAL_OPTION = 2;

    private static final int ACCEPT_SHOW_PROPOSAL_OPTION = 3;

    private static final int REJECT_SHOW_PROPOSAL_OPTION = 4;

    private static final int CHECK_SHOWS_DATES_OPTION = 5;

    private static final int GET_SHOW_INFO_OPTION = 6;

    private final AuthorizationService authz = AuthzRegistry.authorizationService();

    @Override
    public boolean show() {
        drawFormTitle();
        while(doShow()) {}

        return false;
    }

    /**
     * @return true if the user selected the exit option
     */
    @Override
    public boolean doShow() {

        final Menu menu = buildMainMenu();
        final MenuRenderer renderer = new VerticalMenuRenderer(menu, MenuItemRenderer.DEFAULT);
        return renderer.render();
    }

    private Menu buildMainMenu() {
        final Menu mainMenu = new Menu();

        final Menu myUserMenu = new MyUserMenu();
        mainMenu.addSubMenu(MY_USER_OPTION, myUserMenu);

        mainMenu.addItem(MenuItem.separator(SEPARATOR_LABEL));

        mainMenu.addItem(ANALYSE_PROPOSAL_OPTION, "Analyse Show Proposal", new AnalyseShowProposalAction());

        mainMenu.addItem(ACCEPT_SHOW_PROPOSAL_OPTION, "Accept Show Proposal", new AcceptShowProposalAction());

        mainMenu.addItem(REJECT_SHOW_PROPOSAL_OPTION, "Reject Show Proposal", new RejectShowProposalAction());

        mainMenu.addItem(CHECK_SHOWS_DATES_OPTION, "Check My Show Dates", new CheckShowsDatesAction());

        mainMenu.addItem(GET_SHOW_INFO_OPTION, "Get Show Information", new GetShowInformationAction());

        mainMenu.addItem(EXIT_OPTION, "Exit", new ExitWithMessageAndExitAction("Bye, Bye"));

        return mainMenu;
    }

    private static class ExitWithMessageAndExitAction extends ExitWithMessageAction {
        /**
         * Instantiates a new Exit with message and exit action.
         *
         * @param message the message
         */
        public ExitWithMessageAndExitAction(final String message) {
            super(message);
        }

        @Override
        public boolean execute() {
            final boolean result = super.execute();
            if (result) {
                System.exit(0);
            }
            return result;
        }
    }
}

