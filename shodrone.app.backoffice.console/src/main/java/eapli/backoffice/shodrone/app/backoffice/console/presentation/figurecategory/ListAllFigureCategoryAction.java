package eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory;

import eapli.framework.actions.Action;

/**
 * The type List all figure category action.
 */
public class ListAllFigureCategoryAction implements Action {
    @Override
    public boolean execute() {
        return new ListAllFigureCategoriesUI().show();
    }
}