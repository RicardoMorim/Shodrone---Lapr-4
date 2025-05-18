package eapli.backoffice.shodrone.app.backoffice.console.presentation.figure;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.figure.util.FigureDTOPrinter;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.figure.application.DecommissionFigureController;
import eapli.shodrone.figure.application.DecommissionFigureControllerImpl;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.FigureCode;

import java.util.NoSuchElementException;

/**
 * The type Decommission figure ui.
 */
public class DecommissionFigureUI extends AbstractUI {

    private final DecommissionFigureController controller = new DecommissionFigureControllerImpl();
    private final FigureDTOPrinter printer = new FigureDTOPrinter(); // To display figure details

    @Override
    protected boolean doShow() {
        System.out.println("Decommission Figure from Catalogue");
        System.out.println("----------------------------------");

        final Iterable<FigureDTO> activeFigures = controller.listActiveFigures();
        if (!activeFigures.iterator().hasNext()) {
            System.out.println("There are no active figures to decommission.");
            Console.readLine("\nPress Enter to continue...");
            return false;
        }

        final SelectWidget<FigureDTO> selector = new SelectWidget<>("Select an active figure to decommission:",
                activeFigures, printer);
        selector.show();

        final FigureDTO selectedFigure = selector.selectedElement();

        if (selectedFigure == null) {
            System.out.println("No figure selected. Aborting.");
            Console.readLine("\nPress Enter to continue...");
            return false;
        }

        System.out.println("\nYou selected:");
        printer.visit(selectedFigure);

        final boolean confirm = Console.readBoolean("\nAre you sure you want to decommission this figure? (y/N):");

        if (!confirm) {
            System.out.println("Decommissioning cancelled by user.");
            Console.readLine("\nPress Enter to continue...");
            return false;
        }

        try {
            FigureCode figureCodeToDecommission = FigureCode.valueOf(String.valueOf(selectedFigure.code)); // Assuming FigureDTO has a 'code' field as String
            FigureDTO decommissionedFigure = controller.decommissionFigure(figureCodeToDecommission);
            System.out.println("\nFigure decommissioned successfully:");
            printer.visit(decommissionedFigure);
        } catch (IllegalArgumentException | NoSuchElementException | IllegalStateException e) {
            System.err.println("\nError: " + e.getMessage());
        } catch (ConcurrencyException e) {
            System.err.println("\nError: The figure data has been modified by another user. Please try again.");
        } catch (Exception e) {
            System.err.println("\nAn unexpected error occurred: " + e.getMessage());
            // For debugging: e.printStackTrace();
        }

        Console.readLine("\nPress Enter to continue...");
        return false;
    }

    @Override
    public String headline() {
        return "Decommission Figure";
    }
}