package eapli.shodrone.figurecategory.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.strings.util.StringPredicates;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

@Embeddable
@EqualsAndHashCode
public class CategoryCode implements ValueObject, Comparable<CategoryCode> {
    private static final long serialVersionUID = 1L;
    private String code;

    protected CategoryCode() { /* for ORM */ }

    private CategoryCode(String code) {
        if (StringPredicates.isNullOrEmpty(code) || !code.matches("^[A-Z0-9\\-]{3,20}$")) { // Example validation
            throw new IllegalArgumentException("Category Code must be 3-20 alphanumeric characters or hyphens and not empty.");
        }
        this.code = code;
    }

    public static CategoryCode valueOf(String code) {
        return new CategoryCode(code);
    }

    @Override
    public String toString() {
        return this.code;
    }

    @Override
    public int compareTo(CategoryCode o) {
        return this.code.compareTo(o.code);
    }
}