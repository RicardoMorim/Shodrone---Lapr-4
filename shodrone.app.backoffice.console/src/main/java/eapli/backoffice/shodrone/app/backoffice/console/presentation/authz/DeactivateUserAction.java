
package eapli.backoffice.shodrone.app.backoffice.console.presentation.authz;

import eapli.framework.actions.Action;


public class DeactivateUserAction implements Action {

    @Override
    public boolean execute() {
        return new DeactivateUserUI().show();
    }
}
