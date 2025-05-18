package eapli.shodrone.infraestructure.authz;

import eapli.framework.infrastructure.authz.domain.model.Role;

/**
 * The interface Credential handler.
 */
public interface CredentialHandler {
    /**
     * Authenticated boolean.
     *
     * @param username     the username
     * @param password     the password
     * @param onlyWithThis the only with this
     * @return the boolean
     */
    boolean authenticated(String username, String password, Role onlyWithThis);
}
