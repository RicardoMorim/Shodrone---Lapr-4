package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.shodrone.drone.domain.Drone;
import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.drone.repositories.DroneInventory;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Optional;

/**
 * The type Drone bootstrapper.
 */
public class DroneBootstrapper implements Action {

    private static final Logger LOGGER = LogManager.getLogger(DroneBootstrapper.class);
    private final DroneInventory droneInventory = PersistenceContext.repositories().drone();

    @Override
    public boolean execute() {
        LOGGER.info("Starting Drone and Drone Model Bootstrapping...");
        bootstrapDroneModelsAndDrones();
        LOGGER.info("Drone and Drone Model Bootstrapping finished.");
        return true;
    }

    private void bootstrapDroneModelsAndDrones() {
        LOGGER.info("Bootstrapping Drone Models and Drones...");

        try {
            // Modelo 1: FalconX
            DroneModel modelFalconX = saveDroneModelIfNotExists("FalconX");
            saveDroneIfNotExists("SN001FX", modelFalconX);
            saveDroneIfNotExists("SN002FX", modelFalconX);
            saveDroneIfNotExists("SN003FX", modelFalconX);
            saveDroneIfNotExists("SN004FX", modelFalconX);
            saveDroneIfNotExists("SN005FX", modelFalconX);
            saveDroneIfNotExists("SN006FX", modelFalconX);
            saveDroneIfNotExists("SN007FX", modelFalconX);
            saveDroneIfNotExists("SN008FX", modelFalconX);
            saveDroneIfNotExists("SN009FX", modelFalconX);
            saveDroneIfNotExists("SN010FX", modelFalconX);

            // Modelo 2: SkyRanger
            DroneModel modelSkyRanger = saveDroneModelIfNotExists("SkyRanger");
            saveDroneIfNotExists("SN001SR", modelSkyRanger);
            saveDroneIfNotExists("SN002SR", modelSkyRanger);
            saveDroneIfNotExists("SN003SR", modelSkyRanger);
            saveDroneIfNotExists("SN004SR", modelSkyRanger);
            saveDroneIfNotExists("SN005SR", modelSkyRanger);
            saveDroneIfNotExists("SN006SR", modelSkyRanger);
            saveDroneIfNotExists("SN007SR", modelSkyRanger);
            saveDroneIfNotExists("SN008SR", modelSkyRanger);
            saveDroneIfNotExists("SN009SR", modelSkyRanger);
            saveDroneIfNotExists("SN010SR", modelSkyRanger);
            saveDroneIfNotExists("SN011SR", modelSkyRanger);
            saveDroneIfNotExists("SN012SR", modelSkyRanger);

            // Modelo 3: Phantom DJI
            DroneModel modelPhantom = saveDroneModelIfNotExists("Phantom DJI");
            saveDroneIfNotExists("SN001PD", modelPhantom);
            saveDroneIfNotExists("SN002PD", modelPhantom);
            saveDroneIfNotExists("SN003PD", modelPhantom);
            saveDroneIfNotExists("SN004PD", modelPhantom);
            saveDroneIfNotExists("SN005PD", modelPhantom);
            saveDroneIfNotExists("SN006PD", modelPhantom);
            saveDroneIfNotExists("SN007PD", modelPhantom);
            saveDroneIfNotExists("SN008PD", modelPhantom);
            saveDroneIfNotExists("SN009PD", modelPhantom);
            saveDroneIfNotExists("SN010PD", modelPhantom);
            saveDroneIfNotExists("SN011PD", modelPhantom);
            saveDroneIfNotExists("SN012PD", modelPhantom);
            saveDroneIfNotExists("SN013PD", modelPhantom);
            saveDroneIfNotExists("SN014PD", modelPhantom);
            saveDroneIfNotExists("SN015PD", modelPhantom);

            LOGGER.info("Successfully bootstrapped Drone Models and Drones.");

        } catch (Exception e) {
            LOGGER.error("Error during Drone and Drone Model bootstrapping: {}", e.getMessage(), e);
        }
    }

    /**
     * Retrieves an existing DroneModel by name or creates a new one if it doesn't exist.
     * The new DroneModel instance is not persisted here but is expected to be persisted
     * via cascade when a Drone referencing it is saved.
     *
     * @param modelName            the name of the drone model
     * @return the existing or newly created DroneModel
     */
    private DroneModel saveDroneModelIfNotExists(String modelName) {
        Optional<DroneModel> existingModelOpt = droneInventory.findModelByName(modelName);

        if (existingModelOpt.isPresent()) {
            LOGGER.debug("DroneModel {} already exists. Using existing.", modelName);
            return existingModelOpt.get();
        } else {
            LOGGER.debug("DroneModel {} does not exist. Creating new instance.", modelName);
            DroneModel newModel = new DroneModel(modelName);

            return newModel;
        }
    }

    /**
     * Saves a new Drone if one with the same serial number doesn't already exist.
     *
     * @param serialNumber the serial number of the drone
     * @param model        the DroneModel of the drone
     */
    private void saveDroneIfNotExists(String serialNumber, DroneModel model) {
        if (model == null) {
            LOGGER.warn("Cannot save drone {} as its model is null. Skipping.", serialNumber);
            return;
        }

        // Check if the drone already exists by its serialNumber (ID)
        if (droneInventory.ofIdentity(serialNumber).isEmpty()) {
            try {
                Drone drone = new Drone(serialNumber, model); // Drone constructor takes serialNumber and DroneModel
                droneInventory.save(drone); // This should persist the DroneModel by cascade if it's new and not yet managed
                LOGGER.debug("Saved Drone: {} with Model: {}", serialNumber, model.identity());
            } catch (final IntegrityViolationException | ConcurrencyException e) {
                // Log specific JPA/framework exceptions
                LOGGER.warn("Could not save drone {}: {}", serialNumber, e.getMessage());
            } catch (Exception e) { // Catch other potential errors during Drone instantiation or saving
                LOGGER.error("Error creating or saving drone {}: {}", serialNumber, e.getMessage(), e);
            }
        } else {
            LOGGER.debug("Drone {} already exists. Skipping.", serialNumber);
        }
    }
}