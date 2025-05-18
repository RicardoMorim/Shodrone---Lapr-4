package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest;

import eapli.framework.actions.Action;

/**
 * The type List show requests by client action.
 */
public class ListShowRequestsByClientAction implements Action {

    @Override
    public boolean execute() {
        return new ListShowRequestsByClientUI().show();
    }
}