package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest;

import eapli.framework.actions.Action;

public class EditShowRequestAction implements Action {

    @Override
    public boolean execute() {
        // Assuming EditShowRequestUI exists in the same package
        return new EditShowRequestUI().show();
    }
}