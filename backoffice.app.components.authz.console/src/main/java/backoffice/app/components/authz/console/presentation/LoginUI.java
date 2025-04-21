package backoffice.app.components.authz.console.presentation;

import backoffice.infraestructure.authz.CredentialHandler;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@SuppressWarnings({ "squid:S106" })
public class LoginUI extends AbstractUI {

    @Autowired
    private CredentialHandler credentialHandler;

    private Role requiredRole;
    private static final int DEFAULT_MAX_ATTEMPTS = 3;
    private final int maxAttempts;

    public LoginUI() {
        maxAttempts = DEFAULT_MAX_ATTEMPTS;
    }

    public LoginUI(final Role onlyWithThis) {
        requiredRole = onlyWithThis;
        maxAttempts = DEFAULT_MAX_ATTEMPTS;
    }

    public LoginUI(final Role onlyWithThis, final int maxAttempts) {
        requiredRole = onlyWithThis;
        this.maxAttempts = maxAttempts;
    }

    public LoginUI(final int maxAttempts) {
        this.maxAttempts = maxAttempts;
    }

    @Override
    protected boolean doShow() {
        var attempt = 1;
        while (attempt <= maxAttempts) {
            final var userName = Console.readLine("Username:");
            final var password = Console.readLine("Password:");

            if (login(userName, password)) {
                return true;
            }
            System.out.printf(
                    "Wrong username or password or invalid access rights. You have %d attempts left.%n%n»»»»»»»»»%n",
                    maxAttempts - attempt);
            attempt++;
        }
        System.out.println("Sorry, we are unable to authenticate you. Please contact your system admnistrator.");
        return false;
    }

    private boolean login(final String userName, final String rawPassword) {
        try {
            return credentialHandler.authenticate(userName, rawPassword, requiredRole);
        } catch (final IllegalArgumentException e) {
            return false;
        }
    }

    @Override
    public String headline() {
        return "Login";
    }

    // FIXME this doesn't smell good. we are actually changing the singleton...
    public LoginUI withRole(final Role requiredRole) {
        this.requiredRole = requiredRole;
        return this;
    }
}
