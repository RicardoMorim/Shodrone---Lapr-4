package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure;

import eapli.framework.actions.Action;

/**
 * The type Search figures action.
 */
public class SearchFiguresAction implements Action {

    @Override
    public boolean execute() {
        return new SearchFiguresUI().show();
    }
}