package eapli.shodrone.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

import java.io.Serial;

@Embeddable
@EqualsAndHashCode
public class FigureCode implements ValueObject, Comparable<FigureCode> {
    @Serial
    private static final long serialVersionUID = 1L;

    private String code;

    protected FigureCode() {
        // for JPA
    }

    private FigureCode(final String code) {
        Preconditions.ensure(code != null && !code.isBlank() && code.matches("[A-Za-z0-9_-]+"),
                "Figure code cannot be null, blank, and must be alphanumeric (can include _ and -)");
        this.code = code;
    }

    public static FigureCode valueOf(final String code) {
        return new FigureCode(code);
    }

    public String code() {
        return this.code;
    }

    @Override
    public String toString() {
        return this.code;
    }

    @Override
    public int compareTo(FigureCode o) {
        return this.code.compareTo(o.code);
    }
}