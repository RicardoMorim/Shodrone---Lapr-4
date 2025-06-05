package eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory;

import eapli.framework.actions.Action;

/**
 * The type Change status figure category action.
 */
public class ChangeStatusFigureCategoryAction implements Action {
    @Override
    public boolean execute() {
        return new ChangeStatusFigureCategoryUI().show();
    }
}
