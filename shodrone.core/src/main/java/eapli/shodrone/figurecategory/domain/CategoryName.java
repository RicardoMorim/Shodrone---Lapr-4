package eapli.shodrone.figurecategory.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.strings.util.StringPredicates;
import jakarta.persistence.Embeddable;


/**
 * The type Category name.
 */
@Embeddable
public class CategoryName implements ValueObject, Comparable<CategoryName> {
    private static final long serialVersionUID = 1L;
    private String name;

    /**
     * Instantiates a new Category name.
     */
    protected CategoryName() { /* for ORM */ }

    private CategoryName(String name) {
        if (StringPredicates.isNullOrEmpty(name) || name.length() > 50) { // Example validation
            throw new IllegalArgumentException("Category Name cannot be empty and must be less than 50 characters.");
        }
        this.name = name;
    }

    /**
     * Value of category name.
     *
     * @param name the name
     * @return the category name
     */
    public static CategoryName valueOf(String name) {
        if (StringPredicates.isNullOrEmpty(name)) {
            throw new IllegalArgumentException("Category Name cannot be null or empty.");
        }
        if (StringPredicates.isNullOrWhiteSpace(name)) {
            throw new IllegalArgumentException("Category Name cannot be blank.");
        }
        if (name.length() > 50) {
            throw new IllegalArgumentException("Category Name cannot exceed 50 characters.");
        }
        return new CategoryName(name);
    }

    /**
     * Value string.
     *
     * @return the string
     */
    public String value() {
        return this.name;
    }

    @Override
    public String toString() {
        return this.name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CategoryName that = (CategoryName) o;
        return name != null ? name.equalsIgnoreCase(that.name) : that.name == null;
    }

    @Override
    public int hashCode() {
        return name != null ? name.toLowerCase().hashCode() : 0;
    }

    @Override
    public int compareTo(CategoryName o) {
        return this.name.compareToIgnoreCase(o.name);
    }
}