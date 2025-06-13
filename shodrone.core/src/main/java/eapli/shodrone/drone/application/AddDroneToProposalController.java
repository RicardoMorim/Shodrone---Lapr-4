package eapli.shodrone.drone.application;

import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;

import java.util.Map;

public interface AddDroneToProposalController {

    /**
     * Lists all proposals that can have drones added (PENDING status)
     */
    Iterable<ShowProposalDTO> listProposalsForDroneAddition();

    /**
     * Lists all available drone models in the inventory
     */
    Iterable<DroneModel> listAvailableDroneModels();

    /**
     * Gets the current inventory count for each drone model
     */
    Map<DroneModel, Integer> getInventoryCount();

    /**
     * Adds a specified quantity of a drone model to a proposal
     */
    ShowProposalDTO addDroneModelToProposal(Long proposalId, String droneModelName, int quantity)
            throws IllegalArgumentException, IllegalStateException;

}