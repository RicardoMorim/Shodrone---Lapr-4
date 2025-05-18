
package eapli.shodrone.app.common.console.presentation.authz;


import eapli.framework.actions.Action;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.shodrone.infraestructure.authz.AuthenticationCredentialHandler;

/**
 * Menu action for user login. Created by nuno on 20/03/16.
 */
public class LoginAction implements Action {

	private final Role onlyWithThis;

    /**
     * Instantiates a new Login action.
     */
    public LoginAction() {
		onlyWithThis = null;
	}

    /**
     * Instantiates a new Login action.
     *
     * @param onlyWithThis only if the user has this specific action right will be                     allowed to login
     */
    public LoginAction(final Role onlyWithThis) {
		this.onlyWithThis = onlyWithThis;
	}

	// TODO IMPORT THIS
	@Override
	public boolean execute() {
		return new LoginUI(new AuthenticationCredentialHandler(), onlyWithThis).show();
	}
}
