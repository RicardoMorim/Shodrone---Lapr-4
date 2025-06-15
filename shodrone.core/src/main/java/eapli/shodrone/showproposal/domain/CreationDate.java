package eapli.shodrone.showproposal.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents the creation date and time of a show proposal.
 * Used for audit trail purposes.
 */
@Embeddable
@EqualsAndHashCode
public class CreationDate implements ValueObject, Comparable<CreationDate> {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Temporal(TemporalType.TIMESTAMP)
    private LocalDateTime creationDateTime;

    /**
     * Instantiates a new Creation date.
     */
    protected CreationDate() {
        // for JPA
    }

    private CreationDate(final LocalDateTime dateTime) {
        Preconditions.nonNull(dateTime, "Creation date and time cannot be null");
        this.creationDateTime = dateTime;
    }

    /**
     * Value of creation date.
     *
     * @param dateTime the date time
     * @return the creation date
     */
    public static CreationDate valueOf(final LocalDateTime dateTime) {
        return new CreationDate(dateTime);
    }

    /**
     * Creates a CreationDate with current timestamp.
     *
     * @return the creation date
     */
    public static CreationDate now() {
        return new CreationDate(LocalDateTime.now());
    }

    /**
     * Gets the date time value.
     *
     * @return the date time
     */
    public LocalDateTime value() {
        return creationDateTime;
    }

    @Override
    public String toString() {
        return creationDateTime.format(FORMATTER);
    }

    @Override
    public int compareTo(CreationDate other) {
        return this.creationDateTime.compareTo(other.creationDateTime);
    }

    /**
     * Is after boolean.
     *
     * @param other the other
     * @return the boolean
     */
    public boolean isAfter(CreationDate other) {
        return this.creationDateTime.isAfter(other.creationDateTime);
    }

    /**
     * Is before boolean.
     *
     * @param other the other
     * @return the boolean
     */
    public boolean isBefore(CreationDate other) {
        return this.creationDateTime.isBefore(other.creationDateTime);
    }
}