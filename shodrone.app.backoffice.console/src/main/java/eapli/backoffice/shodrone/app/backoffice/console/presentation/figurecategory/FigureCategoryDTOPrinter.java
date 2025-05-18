package eapli.backoffice.shodrone.app.backoffice.console.presentation.figurecategory;

import eapli.framework.visitor.Visitor;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;

/**
 * The type Figure category dto printer.
 */
@SuppressWarnings("squid:S106")
public class FigureCategoryDTOPrinter implements Visitor<FigureCategoryDTO> {
    @Override
    public void visit(FigureCategoryDTO visitee) {
        System.out.printf("%-15s | %-30s | %-10s | %-50s%n",
                visitee.code,
                visitee.name,
                visitee.status,
                visitee.description);
    }

    /**
     * Gets header.
     *
     * @return the header
     */
    public String getHeader() {
        return String.format("#  %-15s | %-30s | %-10s | %-50s%n%s",
                "CODE", "NAME", "STATUS", "DESCRIPTION",
                "--------------------------------------------------------------------------------------------------------------------");
    }
}