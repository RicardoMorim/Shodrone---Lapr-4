package eapli.shodrone.figurecategory.domain;

import java.util.Calendar;
import java.util.Objects;
import eapli.framework.domain.model.ValueObject;
import eapli.framework.time.util.CurrentTimeCalendars;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Embeddable
public class StatusAlterationTimestamp implements ValueObject, Comparable<StatusAlterationTimestamp> {

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "statusAlterationDate", nullable = false)
    private Calendar timestamp;

    protected StatusAlterationTimestamp() {
        // for JPA
    }

    private StatusAlterationTimestamp(final Calendar timestamp) {
        Objects.requireNonNull(timestamp, "timestamp cannot be null");
        this.timestamp = (Calendar) timestamp.clone();
    }

    public static StatusAlterationTimestamp now() {
        return new StatusAlterationTimestamp(CurrentTimeCalendars.now());
    }

    public static StatusAlterationTimestamp fromCalendar(final Calendar calendar) {
        return new StatusAlterationTimestamp(calendar);
    }

    public Calendar asCalendar() {
        return (Calendar) this.timestamp.clone();
    }

    @Override
    public int compareTo(final StatusAlterationTimestamp other) {
        return this.timestamp.compareTo(other.timestamp);
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (!(o instanceof StatusAlterationTimestamp)) return false;
        final StatusAlterationTimestamp that = (StatusAlterationTimestamp) o;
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