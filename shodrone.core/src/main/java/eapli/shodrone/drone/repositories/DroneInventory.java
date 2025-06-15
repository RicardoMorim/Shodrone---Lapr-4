package eapli.shodrone.drone.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.drone.domain.Drone;
import eapli.shodrone.drone.domain.DroneModel;

import java.util.Optional;

/**
 * The interface Drone inventory.
 */
public interface DroneInventory extends DomainRepository<String, Drone> {

    /**
     * Finds a drone model by its name.
     *
     * @param modelName the name of the model to find.
     * @return an Optional containing the DroneModel if found, otherwise empty.
     */
    Optional<DroneModel> findModelByName(String modelName);

    /**
     * Counts the number of active drones for a given model.
     *
     * @param model the drone model.
     * @return the count of active drones for the specified model.
     */
    int countActiveDronesByModel(DroneModel model);

    /**
     * Finds all available drone models.
     * "Available" might mean models that have active drones or are generally in the system.
     *
     * @return an iterable of all available drone models.
     */
    Iterable<DroneModel> findAllAvailableModels();

    /**
     * Finds all active drones.
     *
     * @return an iterable of all active drones.
     */
    Iterable<Drone> findAllActive();
}
