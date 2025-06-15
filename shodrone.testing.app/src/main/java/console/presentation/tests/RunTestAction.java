package console.presentation.tests;

import eapli.framework.actions.Action;

/**
 * The type Run test action.
 */
public class RunTestAction implements Action {

    @Override
    public boolean execute() {
        return new RunTestUI().show();
    }

}
