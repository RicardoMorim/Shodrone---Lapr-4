package eapli.shodrone.showrequest.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

/**
 * Represents the requested duration of a show in minutes.
 */
@Embeddable
@EqualsAndHashCode
public class Duration implements ValueObject, Comparable<Duration> {
    private static final long serialVersionUID = 1L;

    private int minutes;

    /**
     * Instantiates a new Duration.
     */
    protected Duration() {
        // for JPA
    }

    private Duration(final int minutes) {
        Preconditions.ensure(minutes > 0, "Duration must be positive");
        // Optional: Add a reasonable upper limit if necessary
        // Preconditions.ensure(minutes <= MAX_DURATION_MINUTES, "Duration exceeds maximum limit");
        this.minutes = minutes;
    }

    /**
     * Value of duration.
     *
     * @param minutes the minutes
     * @return the duration
     */
    public static Duration valueOf(final int minutes) {
        return new Duration(minutes);
    }

    @Override
    public String toString() {
        return minutes + " minutes";
    }

    @Override
    public int compareTo(Duration other) {
        return Integer.compare(this.minutes, other.minutes);
    }

    /**
     * Minutes int.
     *
     * @return the int
     */
// Getter might be useful
    public int minutes() {
        return minutes;
    }
}