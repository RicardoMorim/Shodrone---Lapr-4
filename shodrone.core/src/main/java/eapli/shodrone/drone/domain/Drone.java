package eapli.shodrone.drone.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import lombok.Getter;

import java.util.Objects;

/**
 * The type Drone.
 */
@Entity
@Getter
public class Drone implements AggregateRoot<String> {

    @Id
    @Column(unique = true, nullable = false)
    private String serialNumber;

    // ...
    @ManyToOne(optional = false, cascade = {CascadeType.PERSIST, CascadeType.MERGE}) // Adicionado cascade
    @JoinColumn(name = "drone_model_id", nullable = false)
    private DroneModel droneModel;

    /**
     * Instantiates a new Drone.
     */
    protected Drone() {
        // for JPA
    }

    /**
     * Instantiates a new Drone.
     *
     * @param serialNumber the serial number
     * @param droneModel   the drone model
     */
    public Drone(final String serialNumber, final DroneModel droneModel) {
        Preconditions.nonEmpty(serialNumber, "Serial Number cannot be null or empty");
        Preconditions.noneNull(droneModel, "DroneModel cannot be null");

        this.serialNumber = serialNumber;
        this.droneModel = droneModel;
    }

    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof Drone)) {
            return false;
        }

        final Drone that = (Drone) other;
        if (this == that) {
            return true;
        }

        return Objects.equals(this.serialNumber, that.serialNumber) &&
                Objects.equals(this.droneModel, that.droneModel);
    }

    @Override
    public String identity() {
        return this.serialNumber;
    }
}