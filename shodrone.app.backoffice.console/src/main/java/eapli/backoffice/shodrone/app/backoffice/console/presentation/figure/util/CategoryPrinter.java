package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.util;

import eapli.framework.visitor.Visitor;
import eapli.shodrone.figure.domain.Category;

@SuppressWarnings("squid:S106")
public class CategoryPrinter implements Visitor<Category> {

    @Override
    public void visit(final Category visitee) {
        System.out.printf("%-15s%n",
                visitee.getCategoryValue()
        );
    }

    public String getHeader() {
        return String.format("%-15s%n",
                "CODE");
    }

    /**
     * Imprime o cabeçalho para a lista de categorias.
     */
    public static void printHeader() {
        System.out.printf("%-15s%n",
                "CODE");
        System.out.println(new String(new char[16]).replace('\0', '-'));
    }
}
