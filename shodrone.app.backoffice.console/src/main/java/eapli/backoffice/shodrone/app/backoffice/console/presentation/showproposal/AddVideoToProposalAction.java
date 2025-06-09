package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.framework.actions.Action;

/**
 * Action for adding videos to show proposals.
 * Used in menu system for US315.
 */
public class AddVideoToProposalAction implements Action {

    @Override
    public boolean execute() {
        return new AddVideoToProposalUI().show();
    }
}
