package eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory;

import eapli.framework.actions.Action;

/**
 * The type Add figure category action.
 */
public class AddFigureCategoryAction implements Action {
    @Override
    public boolean execute() {
        return new AddFigureCategoryUI().show();
    }
}