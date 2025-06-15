package console.presentation.tests;

import eapli.framework.actions.Action;

/**
 * The type Show test launcher action.
 */
public class ShowTestLauncherAction implements Action {
    @Override
    public boolean execute() {
        return new ShowTestLauncherUI().show();
    }
}
