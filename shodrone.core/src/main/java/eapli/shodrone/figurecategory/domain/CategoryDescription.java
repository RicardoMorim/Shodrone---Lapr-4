package eapli.shodrone.figurecategory.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

/**
 * The type Category description.
 */
@Embeddable
@EqualsAndHashCode
public class CategoryDescription implements ValueObject {
    private static final long serialVersionUID = 1L;
    private String description;

    /**
     * Instantiates a new Category description.
     */
    protected CategoryDescription() { /* for ORM */ }

    private CategoryDescription(String description) {
        if (description != null && description.length() > 255) { // Example validation
            throw new IllegalArgumentException("Category FigureDescription must be less than 255 characters.");
        }
        this.description = description; // Allow null or empty if optional
    }

    /**
     * Value of category description.
     *
     * @param description the description
     * @return the category description
     */
    public static CategoryDescription valueOf(String description) {
        return new CategoryDescription(description);
    }

    @Override
    public String toString() {
        return this.description;
    }
}