package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure;

import eapli.framework.visitor.Visitor;
import eapli.shodrone.figure.domain.DTO.FigureDTO;

@SuppressWarnings("squid:S106")
public class FigureDTOPrinter implements Visitor<FigureDTO> {

    @Override
    public void visit(final FigureDTO visitee) {
        if (visitee == null) {
            System.out.printf("%-10s | %-30s | %-15s | %-6s | %-6s%n",
                    "<NULL>", "<N/A>", "<N/A>", "<N/A>", "<N/A>");
            return;
        }
        // Adjust formatting as needed for your console width and desired appearance
        System.out.printf("%-10s | %-30.30s | %-15s | %-6b | %-6b",
                visitee.code.toString(),
                visitee.description,
                visitee.type.toString(),
                visitee.isActive,
                visitee.isPublic);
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