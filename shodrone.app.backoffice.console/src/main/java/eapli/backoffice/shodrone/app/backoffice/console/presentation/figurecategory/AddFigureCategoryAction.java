package eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory;

import eapli.framework.actions.Action;

public class AddFigureCategoryAction implements Action {
    @Override
    public boolean execute() {
        return new AddFigureCategoryUI().show();
    }
}