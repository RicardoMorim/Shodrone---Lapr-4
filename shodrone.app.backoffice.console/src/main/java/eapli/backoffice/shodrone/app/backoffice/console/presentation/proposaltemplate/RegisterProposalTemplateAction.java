
package eapli.backoffice.shodrone.app.backoffice.console.presentation.proposaltemplate;

import eapli.framework.actions.Action;


/**
 * The type Accept refuse signup request action.
 */
public class RegisterProposalTemplateAction implements Action {

    @Override
    public boolean execute() {
        return new RegisterProposalTemplateUI().show();
    }
}
