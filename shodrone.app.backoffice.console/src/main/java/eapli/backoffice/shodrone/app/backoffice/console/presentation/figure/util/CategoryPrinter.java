package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.util;

import eapli.framework.visitor.Visitor;
import eapli.shodrone.figurecategory.domain.FigureCategory;

/**
 * The type Category printer.
 */
@SuppressWarnings("squid:S106")
public class CategoryPrinter implements Visitor<FigureCategory> {

    @Override
    public void visit(final FigureCategory visitee) {
        System.out.printf("%-15s%-25s%-50s%n",
                visitee.identity(),
                visitee.name(),
                visitee.description() != null ? visitee.description() : ""
        );
    }

    /**
     * Gets header.
     *
     * @return the header
     */
    public String getHeader() {
        return String.format("%-15s%-25s%-50s%n",
                "CODE", "NAME", "DESCRIPTION");
    }

    /**
     * Imprime o cabeçalho para a lista de categorias.
     */
    public static void printHeader() {
        System.out.printf("%-15s%-25s%-50s%n",
                "CODE", "NAME", "DESCRIPTION");
        System.out.println(new String(new char[90]).replace('\0', '-'));
    }
}