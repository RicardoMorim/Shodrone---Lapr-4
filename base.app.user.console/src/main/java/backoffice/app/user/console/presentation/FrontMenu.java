package backoffice.app.user.console.presentation;

import backoffice.infraestructure.authz.BackofficeRoles;
import eapli.framework.actions.ChainedAction;
import eapli.framework.actions.menu.Menu;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ExitWithMessageAction;
import eapli.framework.presentation.console.menu.MenuItemRenderer;
import eapli.framework.presentation.console.menu.MenuRenderer;
import eapli.framework.presentation.console.menu.VerticalMenuRenderer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FrontMenu extends AbstractUI {

    private static final int EXIT_OPTION = 0;

    private static final int LOGIN_OPTION = 1;
    private static final int SIGNUP_OPTION = 2;

    @Autowired
    private LoginUI loginUI;

    @Autowired
    private SignupRequestUI signupRequestUI;

    @Autowired
    private MainMenu mainMenu;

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
        final var menu = new Menu();
        menu.addItem(LOGIN_OPTION, "Login",
                new ChainedAction(loginUI.withRole(BackofficeRoles.Customer)::show, () -> {
                    mainMenu.mainLoop();
                    return true;
                }));
        menu.addItem(SIGNUP_OPTION, "Sign up", signupRequestUI::show);
        menu.addItem(EXIT_OPTION, "Exit", new ExitWithMessageAction("Bye, Bye"));

        final MenuRenderer renderer = new VerticalMenuRenderer(menu, MenuItemRenderer.DEFAULT);
        return renderer.render();
    }

    @Override
    public String headline() {
        return "eCAFETERIA";
    }
}
