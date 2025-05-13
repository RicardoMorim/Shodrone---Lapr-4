package eapli.shodrone.customer.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

@Embeddable
@EqualsAndHashCode
public class Position implements ValueObject {
    private static final long serialVersionUID = 1L;

    private String positionTitle;

    protected Position(final String positionTitle) {
        Preconditions.nonEmpty(positionTitle, "Position title should not be empty");
        this.positionTitle = positionTitle;
    }

    protected Position() {
        // for ORM
    }

    public static Position valueOf(final String positionTitle) {
        return new Position(positionTitle);
    }

    @Override
    public String toString() {
        return this.positionTitle;
    }
}