package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.framework.actions.Action;

/**
 * The type Accept show proposal action.
 */
public class AcceptShowProposalAction implements Action {
    @Override
    public boolean execute() {
        return new AcceptShowProposalUI().show();
    }
}
