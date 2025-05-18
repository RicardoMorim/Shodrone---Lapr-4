package eapli.shodrone.showrequest.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Lob;
import lombok.EqualsAndHashCode;

/**
 * Represents any exclusivity requirements for the requested show.
 * Can be empty if there are none.
 */
@Embeddable
@EqualsAndHashCode
public class ExclusivityRequirements implements ValueObject {
    private static final long serialVersionUID = 1L;

    @Lob
    private String requirements; // Can be null or empty

    /**
     * Instantiates a new Exclusivity requirements.
     */
    protected ExclusivityRequirements() {
        // for JPA
    }

    private ExclusivityRequirements(final String requirements) {
        // Optional: Add length validation if needed
        this.requirements = requirements; // Allow null or empty
    }

    /**
     * Value of exclusivity requirements.
     *
     * @param requirements the requirements
     * @return the exclusivity requirements
     */
    public static ExclusivityRequirements valueOf(final String requirements) {
        return new ExclusivityRequirements(requirements);
    }

    @Override
    public String toString() {
        return requirements == null ? "" : requirements;
    }

    /**
     * Value string.
     *
     * @return the string
     */
// Getter might be useful
    public String value() {
        return requirements;
    }

    /**
     * Has requirements boolean.
     *
     * @return the boolean
     */
    public boolean hasRequirements() {
        return requirements != null && !requirements.trim().isEmpty();
    }
}