package eapli.shodrone.showproposal.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.strings.util.StringPredicates;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

/**
 * Represents the user who created a show proposal.
 * Used for audit trail purposes.
 */
@Embeddable
@EqualsAndHashCode
public class CreatedBy implements ValueObject, Comparable<CreatedBy> {
    private static final long serialVersionUID = 1L;

    private String username;

    /**
     * Instantiates a new Created by.
     */
    protected CreatedBy() {
        // for JPA
    }

    private CreatedBy(final String username) {
        Preconditions.ensure(!StringPredicates.isNullOrEmpty(username), "CreatedBy username cannot be null or empty");
        Preconditions.ensure(!StringPredicates.isNullOrWhiteSpace(username), "CreatedBy username cannot be blank");
        this.username = username.trim();
    }

    /**
     * Value of created by.
     *
     * @param username the username
     * @return the created by
     */
    public static CreatedBy valueOf(final String username) {
        return new CreatedBy(username);
    }

    /**
     * Gets the username value.
     *
     * @return the username
     */
    public String value() {
        return username;
    }

    @Override
    public String toString() {
        return username;
    }

    @Override
    public int compareTo(CreatedBy other) {
        return this.username.compareTo(other.username);
    }
}