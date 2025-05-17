package eapli.shodrone.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Embeddable
@EqualsAndHashCode
@Getter
public class Category implements ValueObject, Comparable<Category> {
    private String categoryValue;

    protected Category() {
        // For JPA
    }

    public Category(final String CategoryValue) {
        Preconditions.nonEmpty(CategoryValue, "Keyword cannot be null or empty.");
        this.categoryValue = CategoryValue;
    }

    public static Category valueOf(final String keywordValue) {
        return new Category(keywordValue);
    }

    public String value() {
        return this.categoryValue;
    }

    @Override
    public String toString() {
        return this.categoryValue;
    }

    @Override
    public int compareTo(Category other) {
        return this.categoryValue.compareTo(other.categoryValue);
    }
}