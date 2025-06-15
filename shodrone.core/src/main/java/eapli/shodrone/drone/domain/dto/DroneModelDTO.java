package eapli.shodrone.drone.domain.dto;

import eapli.shodrone.drone.domain.Drone;
import eapli.shodrone.drone.domain.DroneModel;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * The type Drone model dto.
 */
public class DroneModelDTO {
    /**
     * The Name.
     */
    public final String name;
    /**
     * The Drones.
     */
    public final Set<String> drones;

    /**
     * Instantiates a new Drone model dto.
     *
     * @param name   the name
     * @param drones the drones
     */
    public DroneModelDTO(String name, Set<String> drones) {
        this.name = name;
        this.drones = drones;
    }

    @Override
    public String toString() {
        return "DroneModelDTO [name=" + name + ", drones=" + drones + "]";
    }

    /**
     * To dto drone model dto.
     *
     * @param model the model
     * @return the drone model dto
     */
    public static DroneModelDTO toDTO(DroneModel model) {
        return new DroneModelDTO(model.getModelName(), model.getDrones().stream().map(Drone::getSerialNumber).collect(Collectors.toSet()));
    }

    /**
     * To dto set set.
     *
     * @param models the models
     * @return the set
     */
    public static Set<DroneModelDTO> toDTOSet(Set<DroneModel> models) {
        return models.stream().map(DroneModelDTO::toDTO).collect(Collectors.toSet());
    }
}
