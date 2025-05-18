package eapli.shodrone.showrequest.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

/**
 * Represents the number of drones requested for a show.
 */
@Embeddable
@EqualsAndHashCode
public class RequestedDroneCount implements ValueObject, Comparable<RequestedDroneCount> {
    private static final long serialVersionUID = 1L;

    private int count;

    /**
     * Instantiates a new Requested drone count.
     */
    protected RequestedDroneCount() {
        // for JPA
    }

    private RequestedDroneCount(final int count) {
        Preconditions.ensure(count > 0, "Requested drone count must be positive");
        // Optional: Add a reasonable upper limit if necessary
        // Preconditions.ensure(count <= MAX_DRONES, "Requested drone count exceeds maximum limit");
        this.count = count;
    }

    /**
     * Value of requested drone count.
     *
     * @param count the count
     * @return the requested drone count
     */
    public static RequestedDroneCount valueOf(final int count) {
        return new RequestedDroneCount(count);
    }

    @Override
    public String toString() {
        return String.valueOf(count);
    }

    @Override
    public int compareTo(RequestedDroneCount other) {
        return Integer.compare(this.count, other.count);
    }

    /**
     * Value int.
     *
     * @return the int
     */
// Getter might be useful
    public int value() {
        return count;
    }
}