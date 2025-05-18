package eapli.shodrone.customer.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

/**
 * The type Position.
 */
@Embeddable
@EqualsAndHashCode
public class Position implements ValueObject {
    private static final long serialVersionUID = 1L;

    private String positionTitle;

    /**
     * Instantiates a new Position.
     *
     * @param positionTitle the position title
     */
    protected Position(final String positionTitle) {
        Preconditions.nonEmpty(positionTitle, "Position title should not be empty");
        this.positionTitle = positionTitle;
    }

    /**
     * Instantiates a new Position.
     */
    protected Position() {
        // for ORM
    }

    /**
     * Value of position.
     *
     * @param positionTitle the position title
     * @return the position
     */
    public static Position valueOf(final String positionTitle) {
        return new Position(positionTitle);
    }

    @Override
    public String toString() {
        return this.positionTitle;
    }
}