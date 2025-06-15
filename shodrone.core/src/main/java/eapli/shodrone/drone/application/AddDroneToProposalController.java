package eapli.shodrone.drone.application;

import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;

import java.util.Map;

/**
 * The interface Add drone to proposal controller.
 */
public interface AddDroneToProposalController {

    /**
     * Lists all proposals that can have drones added (PENDING status)
     *
     * @return the iterable
     */
    Iterable<ShowProposalDTO> listProposalsForDroneAddition();

    /**
     * Lists all available drone models in the inventory
     *
     * @return the iterable
     */
    Iterable<DroneModel> listAvailableDroneModels();

    /**
     * Gets the current inventory count for each drone model
     *
     * @return the inventory count
     */
    Map<DroneModel, Integer> getInventoryCount();

    /**
     * Adds a specified quantity of a drone model to a proposal
     *
     * @param proposalId     the proposal id
     * @param droneModelName the drone model name
     * @param quantity       the quantity
     * @return the show proposal dto
     * @throws IllegalArgumentException the illegal argument exception
     * @throws IllegalStateException    the illegal state exception
     */
    ShowProposalDTO addDroneModelToProposal(Long proposalId, String droneModelName, int quantity)
            throws IllegalArgumentException, IllegalStateException;

}