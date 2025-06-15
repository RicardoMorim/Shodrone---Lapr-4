package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.framework.visitor.Visitor;
import eapli.shodrone.showproposaltemplate.domain.dto.ProposalTemplateDTO;

/**
 * Printer for ProposalTemplateDTO selection widget.
 */
public class ShowProposalTemplateSelectPrinter implements Visitor<ProposalTemplateDTO> {

    @Override
    public void visit(ProposalTemplateDTO template) {
        System.out.printf("%-20s | %-30s | %-10s | %s%n", 
            template.getName(), 
            template.getDescription(), 
            template.getLanguage(),
            template.getType());
    }
}
