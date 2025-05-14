package eapli.shodrone.showrequest.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.EqualsAndHashCode;
import jakarta.persistence.Column;

import java.io.Serializable;


@Embeddable
@EqualsAndHashCode
public class ShowRequestCode implements ValueObject, Comparable<ShowRequestCode>, Serializable {
    private static final long serialVersionUID = 1L;
  

    private long code;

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
     * @param code The numeric code.
     * @return A new ShowRequestCode instance.
     */
    public static ShowRequestCode valueOf(long codeValue) {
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

    // Getter might be needed depending on usage
    public long getCodeValue() {
        return code;
    }
}