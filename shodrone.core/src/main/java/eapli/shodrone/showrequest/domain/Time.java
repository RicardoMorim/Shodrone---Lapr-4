package eapli.shodrone.showrequest.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents the requested date and time for a show.
 */
@Embeddable
@EqualsAndHashCode
public class Time implements ValueObject, Comparable<Time> {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @Temporal(TemporalType.TIMESTAMP)
    private LocalDateTime showDateTime;

    /**
     * Instantiates a new Time.
     */
    protected Time() {
        // for JPA
    }

    private Time(final LocalDateTime dateTime) {
        Preconditions.nonNull(dateTime, "Show date and time cannot be null");
        // Optional: Add validation to ensure the time is in the future
        // Preconditions.ensure(dateTime.isAfter(LocalDateTime.now()), "Show date and time must be in the future");
        this.showDateTime = dateTime;
    }

    /**
     * Value of time.
     *
     * @param dateTime the date time
     * @return the time
     */
    public static Time valueOf(final LocalDateTime dateTime) {
        return new Time(dateTime);
    }

    @Override
    public String toString() {
        return showDateTime.format(FORMATTER);
    }

    @Override
    public int compareTo(Time other) {
        return this.showDateTime.compareTo(other.showDateTime);
    }

    /**
     * Date time local date time.
     *
     * @return the local date time
     */
// Getter might be useful
    public LocalDateTime dateTime() {
        return showDateTime;
    }
}