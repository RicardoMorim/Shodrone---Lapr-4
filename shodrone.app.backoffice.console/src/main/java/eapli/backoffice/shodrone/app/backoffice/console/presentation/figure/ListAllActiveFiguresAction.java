package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure;

import eapli.framework.actions.Action;

public class ListAllActiveFiguresAction implements Action {

    @Override
    public boolean execute() {
        return new ListAllActiveFigureUI().show();
    }
}