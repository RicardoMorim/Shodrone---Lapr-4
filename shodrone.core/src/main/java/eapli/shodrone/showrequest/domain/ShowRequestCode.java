package eapli.shodrone.showrequest.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

import java.io.Serializable;


/**
 * The type Show request code.
 */
@Embeddable
@EqualsAndHashCode
public class ShowRequestCode implements ValueObject, Comparable<ShowRequestCode>, Serializable {
    private static final long serialVersionUID = 1L;


    private long code;

    /**
     * Instantiates a new Show request code.
     */
// Constructor for JPA
    protected ShowRequestCode() {
    }

    // Private constructor for factory method
    private ShowRequestCode(final long code) {
        Preconditions.ensure(code > 0, "Show Request Code must be positive");
        this.code = code;
    }

    /**
     * Factory method to create a ShowRequestCode.
     *
     * @param codeValue The numeric code.
     * @return A new ShowRequestCode instance.
     */
    public static ShowRequestCode valueOf(Long codeValue) {
        if (codeValue == null)
            throw new IllegalArgumentException("Show Request Code cannot be null");
        if (codeValue <= 0)
            throw new IllegalArgumentException("Show Request Code must be positive");


        return new ShowRequestCode(codeValue);
    }


    @Override
    public String toString() {
        return String.format("SR-%06d", code);
    }

    @Override
    public int compareTo(ShowRequestCode other) {
        return Long.compare(this.code, other.code);
    }

    /**
     * Gets code value.
     *
     * @return the code value
     */
// Getter might be needed depending on usage
    public long getCodeValue() {
        return code;
    }
}