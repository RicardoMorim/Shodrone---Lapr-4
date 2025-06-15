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
public class CustomerName implements ValueObject {
    private static final long serialVersionUID = 1L;

    private String name;

    /**
     * Instantiates a new Representative name.
     *
     * @param firstName the first name
     */
    protected CustomerName(final String firstName) {
        Preconditions.nonEmpty(firstName, "name should not be empty");
        this.name = firstName;
    }

    /**
     * Instantiates a new Representative name.
     */
    protected CustomerName() {
        // for ORM
    }

    /**
     * Value of representative name.
     *
     * @param firstName the first name
     * @return the representative name
     */
    public static CustomerName valueOf(final String firstName) {
        return new CustomerName(firstName);
    }

    /**
     * First name string.
     *
     * @return the string
     */
    public String firstName() {
        return this.name;
    }

    /**
     * Last name string.
     *
     * @return the string
     */

    @Override
    public String toString() {
        return this.name;
    }
}