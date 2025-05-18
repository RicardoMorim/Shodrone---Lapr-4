package eapli.shodrone.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

/**
 * The type Keyword.
 */
@Embeddable
@EqualsAndHashCode
public class Keyword implements ValueObject, Comparable<Keyword> {
    private String keywordValue;

    /**
     * Instantiates a new Keyword.
     */
    protected Keyword() {
        // For JPA
    }

    /**
     * Instantiates a new Keyword.
     *
     * @param keywordValue the keyword value
     */
    public Keyword(final String keywordValue) {
        Preconditions.nonEmpty(keywordValue, "Keyword cannot be null or empty.");
        this.keywordValue = keywordValue.trim();
    }

    /**
     * Value of keyword.
     *
     * @param keywordValue the keyword value
     * @return the keyword
     */
    public static Keyword valueOf(final String keywordValue) {
        return new Keyword(keywordValue);
    }

    /**
     * Gets value.
     *
     * @return the value
     */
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