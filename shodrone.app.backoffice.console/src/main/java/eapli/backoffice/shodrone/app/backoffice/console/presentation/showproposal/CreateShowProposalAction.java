package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.framework.actions.Action;

/**
 * Action for creating show proposals.
 * Used in menu system for US310.
 */
public class CreateShowProposalAction implements Action {

    @Override
    public boolean execute() {
        return new CreateShowProposalUI().show();
    }
}