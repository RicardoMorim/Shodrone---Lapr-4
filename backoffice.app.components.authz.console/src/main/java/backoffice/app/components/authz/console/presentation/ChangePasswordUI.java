package backoffice.app.components.authz.console.presentation;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.application.AuthenticationService;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@SuppressWarnings("squid:S106")
public class ChangePasswordUI extends AbstractUI {
    private static final Logger LOGGER = LogManager.getLogger(ChangePasswordUI.class);

    @Autowired
    private AuthenticationService authz;

    @Override
    protected boolean doShow() {
        final String oldPassword = Console.readLine("Old Password:");
        final String newPassword = Console.readLine("New Password:");

        try {
            if (authz.changePassword(oldPassword, newPassword)) {
                System.out.println("Password Successfuly changed");
                return true;
            } else {
                System.out.println("Invalid authentication");
                return false;
            }
        } catch (final ConcurrencyException e) {
            System.out.println("The user data has been changed or deleted by other user. Please try again.");
            return false;
        } catch (final IntegrityViolationException e) {
            LOGGER.error("This should never happen", e);
            System.out.println(
                    "Unfortunatelly there was an unexpected error in the application. Please try again and if the problem persists, contact your system admnistrator.");
            return false;
        }
    }

    @Override
    public String headline() {
        return "Change Password";
    }
}
