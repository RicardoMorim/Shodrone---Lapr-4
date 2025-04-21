package backoffice.app.components.authz.console.presentation;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.presentation.console.AbstractUI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LogoutUI extends AbstractUI {
    @Autowired
    private AuthorizationService authz;

    @Override
    public String headline() {
        return "Logout sucessful!!\n Make a new Login";
    }

    @Override
    protected boolean doShow() {
        authz.clearSession();
        return true;
    }
}
