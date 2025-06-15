package eapli.shodrone.app.user.console.presentation.myProposals;

import eapli.framework.actions.Action;

public class AnalyseShowProposalAction implements Action {
    @Override
    public boolean execute() {
        return new AnalyseShowProposalUI().show();
    }
}
