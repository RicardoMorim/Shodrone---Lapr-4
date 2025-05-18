package eapli.shodrone.figurecategory.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.time.util.CurrentTimeCalendars;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

import java.util.Calendar;
import java.util.Objects;

/**
 * The type Creation timestamp.
 */
@Embeddable
public class CreationTimestamp implements ValueObject, Comparable<CreationTimestamp> {

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "creationDate", nullable = false, updatable = false)
    private Calendar timestamp;

    /**
     * Instantiates a new Creation timestamp.
     */
    protected CreationTimestamp() {
        // for JPA
    }

    private CreationTimestamp(final Calendar timestamp) {
        Objects.requireNonNull(timestamp, "timestamp cannot be null");
        this.timestamp = (Calendar) timestamp.clone();
    }

    /**
     * Now creation timestamp.
     *
     * @return the creation timestamp
     */
    public static CreationTimestamp now() {
        return new CreationTimestamp(CurrentTimeCalendars.now());
    }

    /**
     * From calendar creation timestamp.
     *
     * @param calendar the calendar
     * @return the creation timestamp
     */
    public static CreationTimestamp fromCalendar(final Calendar calendar) {
        return new CreationTimestamp(calendar);
    }

    /**
     * As calendar calendar.
     *
     * @return the calendar
     */
    public Calendar asCalendar() {
        return (Calendar) this.timestamp.clone();
    }

    @Override
    public int compareTo(final CreationTimestamp other) {
        return this.timestamp.compareTo(other.timestamp);
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (!(o instanceof CreationTimestamp)) return false;
        final CreationTimestamp that = (CreationTimestamp) o;
        return timestamp.equals(that.timestamp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(timestamp);
    }

    @Override
    public String toString() {
        return timestamp.getTime().toString();
    }
}