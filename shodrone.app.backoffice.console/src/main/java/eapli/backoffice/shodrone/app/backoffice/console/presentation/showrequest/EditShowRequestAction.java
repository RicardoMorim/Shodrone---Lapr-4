package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest;

import eapli.framework.actions.Action;

/**
 * The type Edit show request action.
 */
public class EditShowRequestAction implements Action {

    @Override
    public boolean execute() {
        // Assuming EditShowRequestUI exists in the same package
        return new EditShowRequestUI().show();
    }
}