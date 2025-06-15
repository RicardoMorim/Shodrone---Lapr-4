package eapli.shodrone.app.user.console.presentation.myshows;

import eapli.framework.actions.Action;

public class GetShowInformationAction implements Action {
    @Override
    public boolean execute() {
        return new GetShowInformationUI().show();
    }
}