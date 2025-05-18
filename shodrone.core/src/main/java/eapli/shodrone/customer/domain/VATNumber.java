package eapli.shodrone.customer.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

/**
 * The type Vat number.
 */
@Embeddable
public class VATNumber implements ValueObject, Comparable<VATNumber> {
    private static final long serialVersionUID = 1L;

    private String number;

    /**
     * Instantiates a new Vat number.
     *
     * @param vatNumber the vat number
     */
    protected VATNumber(final String vatNumber) {
        Preconditions.nonEmpty(vatNumber, "VAT Number should not be empty");
        // Add more specific VAT validation if needed
        this.number = vatNumber;
    }

    /**
     * Instantiates a new Vat number.
     */
    protected VATNumber() {
        // for ORM
    }

    /**
     * Value of vat number.
     *
     * @param vatNumber the vat number
     * @return the vat number
     */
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


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VATNumber that = (VATNumber) o;
        return java.util.Objects.equals(this.number, that.number);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.number);
    }
}