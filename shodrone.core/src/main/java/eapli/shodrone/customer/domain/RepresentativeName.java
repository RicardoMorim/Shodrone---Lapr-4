package eapli.shodrone.customer.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

@Embeddable
@EqualsAndHashCode
public class RepresentativeName implements ValueObject {
    private static final long serialVersionUID = 1L;

    private String firstName;
    private String lastName;

    protected RepresentativeName(final String firstName, final String lastName) {
        Preconditions.nonEmpty(firstName, "First name should not be empty");
        Preconditions.nonEmpty(lastName, "Last name should not be empty");
        this.firstName = firstName;
        this.lastName = lastName;
    }

    protected RepresentativeName() {
        // for ORM
    }

    public static RepresentativeName valueOf(final String firstName, final String lastName) {
        return new RepresentativeName(firstName, lastName);
    }

    public String firstName() {
        return this.firstName;
    }

    public String lastName() {
        return this.lastName;
    }

    @Override
    public String toString() {
        return this.firstName + " " + this.lastName;
    }
}