package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure;

import eapli.framework.actions.Action;

/**
 * The type Decommission figure action.
 */
public class DecommissionFigureAction implements Action {

    @Override
    public boolean execute() {
        return new DecommissionFigureUI().show();
    }
}