package eapli.shodrone.app.user.console.presentation.myProposals;

import eapli.framework.actions.Action;

public class RejectShowProposalAction implements Action {

    @Override
    public boolean execute() {
        return new RejectShowProposalUI().show();
    }
}
