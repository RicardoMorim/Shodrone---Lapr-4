package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.framework.actions.Action;

/**
 * The type Manage drones in proposal ui action.
 */
public class ManageDronesInProposalUIAction implements Action {
    @Override
    public boolean execute() {
        return new ManageDronesInProposalUI().show();
    }
}
