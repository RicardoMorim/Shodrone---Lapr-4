package eapli.shodrone.drone.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import lombok.Getter;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * The type Drone model.
 */
@Entity
@Getter
public class DroneModel implements AggregateRoot<String> {

    @Id
    @Column(unique = true, nullable = false)
    private String modelName;


    @OneToMany(mappedBy = "droneModel", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Drone> drones = new HashSet<>();

    /**
     * Instantiates a new Drone model.
     */
    protected DroneModel() {
        // for JPA
    }

    /**
     * Instantiates a new Drone model.
     *
     * @param modelName the model name
     */
    public DroneModel(final String modelName) {
        Preconditions.nonEmpty(modelName, "Model Name cannot be null or empty");
        this.modelName = modelName;
    }


    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof DroneModel)) {
            return false;
        }

        final DroneModel that = (DroneModel) other;
        if (this == that) {
            return true;
        }

        return Objects.equals(this.modelName, that.modelName);
    }

    @Override
    public String identity() {
        return this.modelName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DroneModel that = (DroneModel) o;
        return Objects.equals(modelName, that.modelName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(modelName);
    }
}
