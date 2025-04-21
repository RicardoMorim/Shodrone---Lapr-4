package backoffice.infraestructure.authz;

import eapli.framework.infrastructure.authz.domain.model.Role;

public interface CredentialHandler {
    /**
     *
     * @param username
     * @param password
     * @param onlyWithThis
     * @return
     */
    boolean authenticate(String username, String password, Role onlyWithThis);
}
