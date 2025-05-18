package eapli.shodrone.app.common.console.presentation.customer;

import eapli.framework.actions.Action;

/**
 * The type Register customer action.
 */
public class RegisterCustomerAction implements Action {

    @Override
    public boolean execute() {
        return new RegisterCustomerUI().show();
    }
}