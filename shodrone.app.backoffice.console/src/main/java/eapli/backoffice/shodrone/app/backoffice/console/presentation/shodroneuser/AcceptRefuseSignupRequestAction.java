
package eapli.backoffice.shodrone.app.backoffice.console.presentation.shodroneuser;

import eapli.framework.actions.Action;


public class AcceptRefuseSignupRequestAction implements Action {

    @Override
    public boolean execute() {
        return new AcceptRefuseSignupRequestUI().show();
    }
}
