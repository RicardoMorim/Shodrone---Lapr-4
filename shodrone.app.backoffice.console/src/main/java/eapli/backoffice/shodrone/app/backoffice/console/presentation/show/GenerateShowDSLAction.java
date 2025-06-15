package eapli.backoffice.shodrone.app.backoffice.console.presentation.show;

import eapli.framework.actions.Action;

/**
 * The type Generate show dsl action.
 */
public class GenerateShowDSLAction implements Action {

    @Override
    public boolean execute() {
        return new GenerateShowDSLUI().show();
    }
}
