package eapli.shodrone.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Lob;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * The type Dsl code.
 */
@Embeddable
@EqualsAndHashCode
public class DSLCode implements ValueObject, Comparable<DSLCode> {
    @Serial
    private static final long serialVersionUID = 1L;

    @Lob
    private String code;

    /**
     * Instantiates a new Dsl code.
     */
    protected DSLCode() {
        // for JPA
    }

    private DSLCode(final String code) {
        // no need to validate as the controller will validate against the grammar and visitor
        // defensive check only if its empty
        Preconditions.nonEmpty(code, "DSL code cannot be null or empty");
        this.code = code;
    }

    /**
     * Value of dsl code.
     *
     * @param code the code
     * @return the dsl code
     */
    public static DSLCode valueOf(final String code) {
        return new DSLCode(code);
    }

    /**
     * Code string.
     *
     * @return the string
     */
    public String code() {
        return this.code;
    }

    @Override
    public String toString() {
        return this.code.toString();
    }

    @Override
    public int compareTo(DSLCode o) {
        return this.code.compareTo(o.code);
    }
}