package eapli.shodrone.app.user.console.presentation.myProposals;

import eapli.framework.actions.Action;

public class AcceptShowProposalAction implements Action {
    @Override
    public boolean execute() {
        return new AcceptShowProposalUI().show();
    }
}
