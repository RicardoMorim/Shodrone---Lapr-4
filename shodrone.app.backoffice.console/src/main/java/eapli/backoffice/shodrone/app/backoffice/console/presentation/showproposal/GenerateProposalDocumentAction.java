package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.framework.actions.Action;

/**
 * Action to generate and display proposal documents from templates.
 */
public class GenerateProposalDocumentAction implements Action {
    
    @Override
    public boolean execute() {
        return new GenerateProposalDocumentUI().show();
    }
}
