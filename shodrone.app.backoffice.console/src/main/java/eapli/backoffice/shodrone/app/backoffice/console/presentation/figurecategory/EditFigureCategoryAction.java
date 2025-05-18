package eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory;

import eapli.framework.actions.Action;

/**
 * The type Edit figure category action.
 */
public class EditFigureCategoryAction implements Action {
    @Override
    public boolean execute() {
        return new EditFigureCategoryUI().show();
    }
}