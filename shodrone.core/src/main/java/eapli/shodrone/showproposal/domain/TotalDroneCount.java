package eapli.shodrone.showproposal.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

/**
 * Represents the total number of drones to be used in a show proposal.
 * Following the business rule that all figures must use all drones (no subsets).
 */
@Embeddable
@EqualsAndHashCode
public class TotalDroneCount implements ValueObject, Comparable<TotalDroneCount> {
    private static final long serialVersionUID = 1L;

    private int count;

    /**
     * Instantiates a new Total drone count.
     */
    protected TotalDroneCount() {
        // for JPA
    }

    private TotalDroneCount(final int count) {
        Preconditions.ensure(count > 0, "Total drone count must be positive");
        this.count = count;
    }

    /**
     * Value of total drone count.
     *
     * @param count the count
     * @return the total drone count
     */
    public static TotalDroneCount valueOf(final int count) {
        return new TotalDroneCount(count);
    }

    /**
     * Gets the count value.
     *
     * @return the count
     */
    public int value() {
        return count;
    }

    @Override
    public String toString() {
        return String.valueOf(count);
    }

    @Override
    public int compareTo(TotalDroneCount other) {
        return Integer.compare(this.count, other.count);
    }
}