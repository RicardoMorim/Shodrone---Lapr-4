package eapli.shodrone.showrequest.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.strings.util.StringPredicates;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Lob;
import lombok.EqualsAndHashCode;

/**
 * Represents the textual figureDescription of the requested show.
 */
@Embeddable
@EqualsAndHashCode
public class ShowDescription implements ValueObject {
    private static final long serialVersionUID = 1L;

    @Lob // Good practice for potentially long text fields
    private String description;

    protected ShowDescription() {
        // for JPA
    }

    private ShowDescription(final String description) {
        Preconditions.ensure(!StringPredicates.isNullOrEmpty(description), "Show figureDescription cannot be empty");
        // Optional: Add length validation if needed
        // Preconditions.ensure(figureDescription.length() <= MAX_DESCRIPTION_LENGTH, "FigureDescription exceeds maximum length");
        this.description = description;
    }

    public static ShowDescription valueOf(final String description) {
        if (StringPredicates.isNullOrWhiteSpace(description)) {
            throw new IllegalArgumentException("Show figureDescription cannot be null or empty");
        }

        return new ShowDescription(description);
    }

    @Override
    public String toString() {
        return description;
    }

    // Getter might be useful
    public String value() {
        return description;
    }
}