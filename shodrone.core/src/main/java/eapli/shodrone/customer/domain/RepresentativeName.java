package eapli.shodrone.customer.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

/**
 * The type Representative name.
 */
@Embeddable
@EqualsAndHashCode
public class RepresentativeName implements ValueObject {
    private static final long serialVersionUID = 1L;

    private String firstName;
    private String lastName;

    /**
     * Instantiates a new Representative name.
     *
     * @param firstName the first name
     * @param lastName  the last name
     */
    protected RepresentativeName(final String firstName, final String lastName) {
        Preconditions.nonEmpty(firstName, "First name should not be empty");
        Preconditions.nonEmpty(lastName, "Last name should not be empty");
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Instantiates a new Representative name.
     */
    protected RepresentativeName() {
        // for ORM
    }

    /**
     * Value of representative name.
     *
     * @param firstName the first name
     * @param lastName  the last name
     * @return the representative name
     */
    public static RepresentativeName valueOf(final String firstName, final String lastName) {
        return new RepresentativeName(firstName, lastName);
    }

    /**
     * First name string.
     *
     * @return the string
     */
    public String firstName() {
        return this.firstName;
    }

    /**
     * Last name string.
     *
     * @return the string
     */
    public String lastName() {
        return this.lastName;
    }

    @Override
    public String toString() {
        return this.firstName + " " + this.lastName;
    }
}