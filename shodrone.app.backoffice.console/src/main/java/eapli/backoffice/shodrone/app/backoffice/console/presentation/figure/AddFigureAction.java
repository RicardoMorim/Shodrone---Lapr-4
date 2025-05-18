package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure;

import eapli.framework.actions.Action;

/**
 * The type Add figure action.
 */
public class AddFigureAction implements Action {

    @Override
    public boolean execute() {
        return new AddFigureUI().show();
    }
}