package eapli.shodrone.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

/**
 * The type Figure description.
 */
@Embeddable
@EqualsAndHashCode
public class FigureDescription implements ValueObject, Comparable<FigureDescription> {
    private String descriptionValue;

    /**
     * Instantiates a new Figure description.
     */
    protected FigureDescription() {
        // For JPA
    }

    /**
     * Instantiates a new Figure description.
     *
     * @param DescriptionValue the description value
     */
    public FigureDescription(final String DescriptionValue) {
        Preconditions.nonEmpty(DescriptionValue, "Keyword cannot be null or empty.");
        this.descriptionValue = DescriptionValue;
    }

    /**
     * Value of figure description.
     *
     * @param keywordValue the keyword value
     * @return the figure description
     */
    public static FigureDescription valueOf(final String keywordValue) {
        return new FigureDescription(keywordValue);
    }

    /**
     * Gets value.
     *
     * @return the value
     */
    public String getValue() {
        return this.descriptionValue;
    }

    @Override
    public String toString() {
        return this.descriptionValue;
    }

    @Override
    public int compareTo(FigureDescription other) {
        return this.descriptionValue.compareTo(other.descriptionValue);
    }
}