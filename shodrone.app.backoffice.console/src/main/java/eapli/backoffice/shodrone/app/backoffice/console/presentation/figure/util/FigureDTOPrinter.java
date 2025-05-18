package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.util;

import eapli.framework.visitor.Visitor;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.Keyword;

import java.util.stream.Collectors;

/**
 * The type Figure dto printer.
 */
@SuppressWarnings("squid:S106")
public class FigureDTOPrinter implements Visitor<FigureDTO> {

    @Override
    public void visit(final FigureDTO visitee) {
        String keywordsStr = visitee.keywords.stream()
                .map(Keyword::toString)
                .collect(Collectors.joining(", "));

        String exclusiveTo = visitee.isPublic ? "Public" : (visitee.exclusiveCustomer != null ? "Customer VAT: " + visitee.exclusiveCustomer.identity().toString() : "Exclusive (Customer N/A)");
        String designerUsername = visitee.designer != null ? visitee.designer.identity().toString() : "N/A";

        System.out.printf("%-15s | %-30.30s | %-10s | %-10s | %-20s | %-15s | Designer: %-15s | Keywords: %s",
                visitee.code.toString(),
                visitee.figureDescription.toString(),
                visitee.category.toString(),
                visitee.status.toString(),
                exclusiveTo,
                visitee.type.toString(),
                designerUsername,
                keywordsStr
        );
    }

    /**
     * Gets header.
     *
     * @return the header
     */
    public String getHeader() {
        return String.format("#%-15s | %-30s | %-10s | %-10s | %-20s | %-15s | %-25s | %s",
                "CODE", "DESCRIPTION", "CATEGORY", "STATUS", "AVAILABILITY", "TYPE", "DESIGNER", "KEYWORDS");
    }

    /**
     * Prints a header for the list of figures.
     * Call this before listing multiple figures.
     */
    public static void printHeader() {
        System.out.printf("%-10s | %-30s | %-15s | %-6s | %-6s%n",
                "CODE", "DESCRIPTION", "TYPE", "ACTIVE", "PUBLIC");
        System.out.println(new String(new char[75]).replace('\0', '-')); // Adjust width of separator
    }
}