
package eapli.backoffice.shodrone.app.backoffice.console.presentation.authz;

import eapli.framework.actions.Action;


/**
 * The type Activate deactivate user action.
 */
public class ActivateDeactivateUserAction implements Action {

    @Override
    public boolean execute() {
        return new ActivateDeactivateUserUI().show();
    }
}
