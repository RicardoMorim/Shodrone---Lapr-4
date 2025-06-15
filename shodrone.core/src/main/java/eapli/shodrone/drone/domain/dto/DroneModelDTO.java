package eapli.shodrone.drone.domain.dto;

import eapli.shodrone.drone.domain.Drone;
import eapli.shodrone.drone.domain.DroneModel;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class DroneModelDTO {
    public final String name;
    public final Set<String> drones;

    public DroneModelDTO(String name, Set<String> drones) {
        this.name = name;
        this.drones = drones;
    }

    @Override
    public String toString() {
        return "DroneModelDTO [name=" + name + ", drones=" + drones + "]";
    }

    public static DroneModelDTO toDTO(DroneModel model) {
        return new DroneModelDTO(model.getModelName(), model.getDrones().stream().map(Drone::getSerialNumber).collect(Collectors.toSet()));
    }

    public static Set<DroneModelDTO> toDTOSet(Set<DroneModel> models) {
        return models.stream().map(DroneModelDTO::toDTO).collect(Collectors.toSet());
    }
}
