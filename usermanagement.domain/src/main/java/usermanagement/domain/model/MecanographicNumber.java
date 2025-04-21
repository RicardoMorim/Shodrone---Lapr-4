package usermanagement.domain.model;

import jakarta.persistence.Embeddable;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import lombok.EqualsAndHashCode;



@Embeddable
@EqualsAndHashCode
public class MecanographicNumber implements ValueObject, Comparable<MecanographicNumber> {

    private static final long serialVersionUID = 1L;

    private final String number;

    protected MecanographicNumber(final String mecanographicNumber) {
        Preconditions.nonEmpty(mecanographicNumber,
                "Mecanographic Number should neither be null nor empty");

        // TODO validate invariants, i.e., mecanographic number regular
        // expression

        number = mecanographicNumber;
    }

    protected MecanographicNumber() {
        // for ORM
        number = null;
    }

    public static MecanographicNumber valueOf(final String mecanographicNumber) {
        return new MecanographicNumber(mecanographicNumber);
    }

    @Override
    public String toString() {
        return number;
    }

    @Override
    public int compareTo(final MecanographicNumber o) {
        return number.compareTo(o.number);
    }
}
