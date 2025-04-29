
package eapli.backoffice.shodrone.app.backoffice.console.presentation.cafeteriauser;

import eapli.framework.actions.Action;


public class AcceptRefuseSignupRequestAction implements Action {

    @Override
    public boolean execute() {
        return new AcceptRefuseSignupRequestUI().show();
    }
}
