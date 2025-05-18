package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.util.FigureDTOPrinter;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ListWidget;
import eapli.shodrone.figure.application.ListActivePublicFiguresController;
import eapli.shodrone.figure.application.ListActivePublicFiguresControllerImpl;
import eapli.shodrone.figure.domain.DTO.FigureDTO;

/**
 * The type List all active figure ui.
 */
public class ListAllActiveFigureUI extends AbstractUI {

    private final ListActivePublicFiguresController controller = new ListActivePublicFiguresControllerImpl();
    private final FigureDTOPrinter printer = new FigureDTOPrinter();

    @Override
    protected boolean doShow() {
        System.out.println(headline());
        System.out.println("----------------------------------");

        try {
            final Iterable<FigureDTO> activeFigures = this.controller.listActivePublicFigures();

            if (!activeFigures.iterator().hasNext()) {
                System.out.println("\nNo active public figures found.");
            } else {
                System.out.println("\nActive Public Figures:");
                // Using ListWidget to display the figures
                ListWidget<FigureDTO> listWidget = new ListWidget<>(printer.getHeader(), activeFigures, printer);
                listWidget.show();
            }
        } catch (Exception e) {
            System.err.println("\nAn unexpected error occurred: " + e.getMessage());
            // Consider logging the stack trace for debugging: e.printStackTrace();
        }

        Console.readLine("\nPress Enter to continue...");
        return false; // Keeps the user in the current menu
    }

    @Override
    public String headline() {
        return "List All Active Public Figures";
    }
}
