package eapli.shodrone.drone.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Id;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class DroneType implements ValueObject, Serializable {

    @Column(unique = true, nullable = false)
    private String type;

    protected DroneType() {
        // for ORM
    }

    private DroneType(final String type) {
        Preconditions.nonEmpty(type, "Drone type cannot be empty");
        this.type = type;
    }

    public static DroneType valueOf(final String type) {
        return new DroneType(type);
    }

    public String type() {
        return type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DroneType)) return false;
        DroneType droneType = (DroneType) o;
        return Objects.equals(type, droneType.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type);
    }

    @Override
    public String toString() {
        return type;
    }
}