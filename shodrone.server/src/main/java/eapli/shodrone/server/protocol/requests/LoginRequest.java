package eapli.shodrone.server.protocol.requests;

import eapli.framework.infrastructure.authz.application.AuthenticationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.framework.infrastructure.authz.domain.model.Password;
import eapli.shodrone.usermanagement.domain.ShodronePasswordPolicy;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.Map;

/**
 * The type Login request.
 */
public class LoginRequest extends ShodroneProtocolRequest {
    private final Map<String, String> params;

    /**
     * Instantiates a new Login request.
     *
     * @param params the params
     */
    public LoginRequest(Map<String, String> params) {
        super("LOGIN");
        this.params = params;
    }

    @Override
    public String execute() {
        String username = params.get("username");
        String password = params.get("password");

        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            System.out.println("[SERVER] [LoginRequest] Missing username or password parameter");
            return buildBadRequest("Missing username or password parameter");
        }

        try {
            System.out.println("[SERVER] [LoginRequest] Attempting login for username: " + username);

            AuthenticationService authService = AuthzRegistry.authenticationService();

            // Attempt authentication
            boolean authenticated = authService.authenticate(
                    username,
                    password,
                    ShodroneRoles.Customer
            ).isPresent();

            if (authenticated) {
                System.out.println("[SERVER] [LoginRequest] Login successful for username: " + username);
                return "LOGIN_SUCCESS;username=" + username;
            } else {
                System.out.println("[SERVER] [LoginRequest] Login failed for username: " + username);
                return "LOGIN_FAILED;Invalid username or password";
            }

        } catch (Exception e) {
            System.err.println("[SERVER] [LoginRequest] Error during login for username " + username + ": " + e.getMessage());
            e.printStackTrace();
            return buildServerError("Error during authentication: " + e.getMessage());
        }
    }
}