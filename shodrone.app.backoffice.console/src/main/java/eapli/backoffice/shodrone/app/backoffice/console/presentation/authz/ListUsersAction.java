
package eapli.backoffice.shodrone.app.backoffice.console.presentation.authz;

import eapli.framework.actions.Action;


/**
 * The type List users action.
 */
public class ListUsersAction implements Action {

    @Override
    public boolean execute() {
        return new ListUsersUI().show();
    }
}
