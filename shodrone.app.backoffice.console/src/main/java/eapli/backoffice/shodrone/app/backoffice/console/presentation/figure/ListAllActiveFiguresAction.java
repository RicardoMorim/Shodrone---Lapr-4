package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure;

import eapli.framework.actions.Action;

/**
 * The type List all active figures action.
 */
public class ListAllActiveFiguresAction implements Action {

    @Override
    public boolean execute() {
        return new ListAllActiveFigureUI().show();
    }
}