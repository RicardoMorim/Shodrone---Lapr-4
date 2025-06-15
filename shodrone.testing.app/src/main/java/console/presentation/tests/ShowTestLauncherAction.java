package console.presentation.tests;

import eapli.framework.actions.Action;

public class ShowTestLauncherAction implements Action {
    @Override
    public boolean execute() {
        return new ShowTestLauncherUI().show();
    }
}
