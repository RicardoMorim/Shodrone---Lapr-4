package eapli.shodrone.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

@Embeddable
@EqualsAndHashCode
public class Keyword implements ValueObject, Comparable<Keyword> {
    private String keywordValue;

    protected Keyword() {
        // For JPA
    }

    public Keyword(final String keywordValue) {
        Preconditions.nonEmpty(keywordValue, "Keyword cannot be null or empty.");
        this.keywordValue = keywordValue.trim();
    }

    public static Keyword valueOf(final String keywordValue) {
        return new Keyword(keywordValue);
    }

    public String getValue() {
        return this.keywordValue;
    }

    @Override
    public String toString() {
        return this.keywordValue;
    }

    @Override
    public int compareTo(Keyword other) {
        return this.keywordValue.compareTo(other.keywordValue);
    }
}