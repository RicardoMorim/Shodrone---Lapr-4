package eapli.shodrone.figure.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.customer.domain.Customer;
import jakarta.persistence.*;
import lombok.Getter;

import java.io.Serial;
import java.util.Objects;

@Entity
@Table(name = "FIGURE")
public class Figure implements AggregateRoot<FigureCode> {

    @Serial
    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private FigureCode code;

    @Getter
    @Column(nullable = false)
    private String description;

    @Getter
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FigureType type;

    @Getter
    @Lob // For potentially long DSL code
    @Column(nullable = false)
    private String dslCode;

    @Column(nullable = false)
    private boolean isActive; // Default to true in constructor

    @Getter
    @ManyToOne(fetch = FetchType.LAZY, optional = true) // optional = true means it can be null (public)
    @JoinColumn(name = "exclusive_customer_vat") // Name of the foreign key column
    private Customer exclusiveForCustomer;

    protected Figure() {
        // for JPA
    }

    public Figure(final FigureCode code, final String description, final FigureType type, final String dslCode) {
        Preconditions.noneNull(code, description, type, dslCode);
        Preconditions.ensure(!description.isBlank(), "Figure description cannot be blank.");
        Preconditions.ensure(!dslCode.isBlank(), "Figure DSL code cannot be blank.");

        this.code = code;
        this.description = description;
        this.type = type;
        this.dslCode = dslCode;
        this.isActive = true; // New figures are active by default
        this.exclusiveForCustomer = null; // New figures are public by default
    }

    // --- Business Methods ---

    public boolean isActive() {
        return this.isActive;
    }

    public boolean isPublic() {
        return this.exclusiveForCustomer == null;
    }

    public void activate() {
        this.isActive = true;
    }

    public void deactivate() {
        this.isActive = false;
    }

    public void assignToCustomer(Customer customer) {
        Preconditions.nonNull(customer, "Customer cannot be null for exclusivity assignment.");
        this.exclusiveForCustomer = customer;
    }

    public void makePublic() {
        this.exclusiveForCustomer = null;
    }

    public void changeDescription(String newDescription) {
        Preconditions.ensure(newDescription != null && !newDescription.isBlank(), "New description cannot be null or blank.");
        this.description = newDescription;
    }

    public void changeDslCode(String newDslCode) {
        Preconditions.ensure(newDslCode != null && !newDslCode.isBlank(), "New DSL code cannot be null or blank.");
        this.dslCode = newDslCode;
    }


    // --- AggregateRoot Implementation ---
    @Override
    public FigureCode identity() {
        return this.code;
    }

    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof Figure that)) {
            return false;
        }
        return this.identity().equals(that.identity());
    }

    // --- Equals and HashCode ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Figure figure = (Figure) o;
        return Objects.equals(code, figure.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    @Override
    public String toString() {
        return "Figure{" +
                "code=" + code +
                ", description='" + description + '\'' +
                ", type=" + type +
                ", isActive=" + isActive +
                ", exclusiveForCustomer=" + (exclusiveForCustomer != null ? exclusiveForCustomer.identity() : "Public") +
                '}';
    }
}