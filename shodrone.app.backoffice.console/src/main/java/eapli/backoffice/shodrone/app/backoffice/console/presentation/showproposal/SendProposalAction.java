package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.framework.actions.Action;

/**
 * Action for sending show proposals to customers.
 * Used in menu system for US316.
 */
public class SendProposalAction implements Action {
    @Override
    public boolean execute() { return new SendProposalUI().show();
    }
}


