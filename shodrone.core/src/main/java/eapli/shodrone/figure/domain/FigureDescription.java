package eapli.shodrone.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

@Embeddable
@EqualsAndHashCode
public class FigureDescription implements ValueObject, Comparable<FigureDescription> {
    private String descriptionValue;

    protected FigureDescription() {
        // For JPA
    }

    public FigureDescription(final String DescriptionValue) {
        Preconditions.nonEmpty(DescriptionValue, "Keyword cannot be null or empty.");
        this.descriptionValue = DescriptionValue;
    }

    public static FigureDescription valueOf(final String keywordValue) {
        return new FigureDescription(keywordValue);
    }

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