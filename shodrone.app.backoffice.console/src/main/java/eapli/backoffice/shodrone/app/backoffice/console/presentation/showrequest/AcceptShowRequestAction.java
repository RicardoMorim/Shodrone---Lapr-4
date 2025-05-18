package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest;

import eapli.framework.actions.Action;

/**
 * The type Accept show request action.
 */
public class AcceptShowRequestAction implements Action {

    @Override
    public boolean execute() {
        // Assuming AcceptShowRequestUI exists in the same package
        return new AcceptShowRequestUI().show();
    }
}