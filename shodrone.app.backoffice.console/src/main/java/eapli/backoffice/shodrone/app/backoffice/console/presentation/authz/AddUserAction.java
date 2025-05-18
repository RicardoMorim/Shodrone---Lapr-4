
package eapli.backoffice.shodrone.app.backoffice.console.presentation.authz;

import eapli.framework.actions.Action;


/**
 * The type Add user action.
 */
public class AddUserAction implements Action {

    @Override
    public boolean execute() {
        return new AddUserUI().show();
    }
}
