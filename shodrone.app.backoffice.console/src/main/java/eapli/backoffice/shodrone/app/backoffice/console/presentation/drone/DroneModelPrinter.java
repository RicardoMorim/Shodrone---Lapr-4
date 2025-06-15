package eapli.backoffice.shodrone.app.backoffice.console.presentation.drone;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.util.DTOPrinter;
import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;

/**
 * The type Drone model printer.
 */
public class DroneModelPrinter implements DTOPrinter<DroneModel> {

    @Override
    public void print(DroneModel visitee) {
        // Robust handling of potential nulls to prevent NPEs during formatting
        if (visitee == null) {
            System.out.println("<null DroneModel>");
            return;
        }

        System.out.println("Drone Model: " + visitee.getModelName());
    }
}
