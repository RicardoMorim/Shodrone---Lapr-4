package eapli.shodrone.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * The type Dsl version.
 */
@Embeddable
@EqualsAndHashCode
public class DSLVersion implements ValueObject, Comparable<DSLVersion> {
    @Serial
    private static final long serialVersionUID = 1L;

    private String version;

    /**
     * Instantiates a new Dsl version.
     */
    protected DSLVersion() {
        // for JPA
    }

    private DSLVersion(final String version) {
        Preconditions.ensure(version != null && !version.isBlank() && version.matches("\\d+(\\.\\d+)*"),
                "DSL version cannot be null, blank, and must be in the format 'x', 'x.y', or 'x.y.z' (digits and dots)");
        this.version = version;
    }

    /**
     * Value of dsl version.
     *
     * @param version the version
     * @return the dsl version
     */
    public static DSLVersion valueOf(final String version) {
        return new DSLVersion(version);
    }

    /**
     * Version string.
     *
     * @return the string
     */
    public String version() {
        return this.version;
    }

    @Override
    public String toString() {
        return this.version;
    }

    @Override
    public int compareTo(DSLVersion o) {
        String[] thisParts = this.version.split("\\.");
        String[] otherParts = o.version.split("\\.");
        int length = Math.max(thisParts.length, otherParts.length);
        for (int i = 0; i < length; i++) {
            int thisPart = i < thisParts.length ? Integer.parseInt(thisParts[i]) : 0;
            int otherPart = i < otherParts.length ? Integer.parseInt(otherParts[i]) : 0;
            if (thisPart != otherPart) {
                return thisPart - otherPart;
            }
        }
        return 0;
    }
}
