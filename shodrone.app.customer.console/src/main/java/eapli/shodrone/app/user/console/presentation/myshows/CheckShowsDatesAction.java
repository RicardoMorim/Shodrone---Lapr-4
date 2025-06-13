package eapli.shodrone.app.user.console.presentation.myshows;

import eapli.framework.actions.Action;
import eapli.shodrone.app.user.console.presentation.myshows.CheckShowsDatesUI;

/**
 * The type Check shows dates action.
 */
public class CheckShowsDatesAction implements Action {
    @Override
    public boolean execute() {
        return new CheckShowsDatesUI().show();
    }
}