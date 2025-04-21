package backoffice.app.components.authz.console.presentation;

import eapli.framework.actions.Actions;
import eapli.framework.actions.menu.Menu;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.domain.model.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MyUserMenuBuilder {

    private static final String MENU_TITLE = "My account >";

    private static final int EXIT_OPTION = 0;

    // MY USER
    private static final int CHANGE_PASSWORD_OPTION = 1;
    private static final int LOGIN_OPTION = 2;
    private static final int LOGOUT_OPTION = 3;

    @Autowired
    private AuthorizationService authz;

    @Autowired
    private ChangePasswordUI changePasswordUI;

    @Autowired
    private LogoutUI logoutUI;

    @Autowired
    private LoginUI loginUI;

    /**
     *
     * @param onlyWithThis
     * @return
     */
    public Menu withRole(final Role onlyWithThis) {
        final Menu myUserMenu = new Menu(MENU_TITLE);
        if (authz.hasSession()) {
            myUserMenu.addItem(CHANGE_PASSWORD_OPTION, "Change password", changePasswordUI::show);
            myUserMenu.addItem(LOGIN_OPTION, "Change user", loginUI.withRole(onlyWithThis)::show);
            myUserMenu.addItem(LOGOUT_OPTION, "Logout", logoutUI::show);
        } else {
            myUserMenu.addItem(LOGIN_OPTION, "Login", loginUI.withRole(onlyWithThis)::show);
        }

        myUserMenu.addItem(EXIT_OPTION, "Return ", Actions.SUCCESS);

        return myUserMenu;
    }
}
