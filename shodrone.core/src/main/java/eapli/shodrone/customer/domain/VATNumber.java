package eapli.shodrone.customer.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

@Embeddable
@EqualsAndHashCode
public class VATNumber implements ValueObject, Comparable<VATNumber> {
    private static final long serialVersionUID = 1L;

    private String number;

    protected VATNumber(final String vatNumber) {
        Preconditions.nonEmpty(vatNumber, "VAT Number should not be empty");
        // Add more specific VAT validation if needed
        this.number = vatNumber;
    }

    protected VATNumber() {
        // for ORM
    }

    public static VATNumber valueOf(final String vatNumber) {
        return new VATNumber(vatNumber);
    }

    @Override
    public String toString() {
        return this.number;
    }

    @Override
    public int compareTo(final VATNumber o) {
        return number.compareTo(o.number);
    }
}