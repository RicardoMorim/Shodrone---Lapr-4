package eapli.shodrone.app.user.console.presentation.myuser;

import eapli.framework.actions.Action;

/**
 * The type Signup request action.
 *
 * @author Jorge Santos ajs@isep.ipp.pt
 */
public class SignupRequestAction implements Action {

    @Override
    public boolean execute() {
        return new SignupRequestUI().show();
    }
}
