
package eapli.backoffice.shodrone.app.backoffice.console.presentation.shodroneuser;

import eapli.framework.actions.Action;


/**
 * The type Accept refuse signup request action.
 */
public class AcceptRefuseSignupRequestAction implements Action {

    @Override
    public boolean execute() {
        return new AcceptRefuseSignupRequestUI().show();
    }
}
