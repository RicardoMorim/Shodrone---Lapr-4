package eapli.shodrone.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

@Embeddable
@EqualsAndHashCode
public class Description implements ValueObject, Comparable<Description> {
    private String descriptionValue;

    protected Description() {
        // For JPA
    }

    public Description(final String DescriptionValue) {
        Preconditions.nonEmpty(DescriptionValue, "Keyword cannot be null or empty.");
        this.descriptionValue = DescriptionValue;
    }

    public static Description valueOf(final String keywordValue) {
        return new Description(keywordValue);
    }

    public String getValue() {
        return this.descriptionValue;
    }

    @Override
    public String toString() {
        return this.descriptionValue;
    }

    @Override
    public int compareTo(Description other) {
        return this.descriptionValue.compareTo(other.descriptionValue);
    }
}