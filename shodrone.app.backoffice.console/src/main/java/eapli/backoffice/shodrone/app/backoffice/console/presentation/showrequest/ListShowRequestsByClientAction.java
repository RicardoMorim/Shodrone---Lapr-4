package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest;

import eapli.framework.actions.Action;

public class ListShowRequestsByClientAction implements Action {

    @Override
    public boolean execute() {
        return new ListShowRequestsByClientUI().show();
    }
}