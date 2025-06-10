package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.framework.actions.Action;

/**
 * The type Add figure to proposal action.
 */
public class AddFigureToProposalAction implements Action {

    @Override
    public boolean execute() {
        return new AddFigureToProposalUI().show();
    }
}