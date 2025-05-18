package eapli.shodrone.figurecategory.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.time.util.CurrentTimeCalendars;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;

import java.io.Serial;
import java.util.Objects;

/**
 * The type Figure category.
 */
@Entity
public class FigureCategory implements AggregateRoot<CategoryCode> {
    @Serial
    private static final long serialVersionUID = 1L;

    @Version
    private Long version;

    @EmbeddedId
    private CategoryCode code;

    @Embedded
    @Column(unique = true, nullable = false) // DB level unique constraint on name.value
    private CategoryName name;

    @Embedded
    private CategoryDescription description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CategoryStatus status;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false, updatable = false)
    private CreationTimestamp creationDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false)
    private StatusAlterationTimestamp statusAlterationDate;

    /**
     * Instantiates a new Figure category.
     */
    protected FigureCategory() { /* for ORM */ }

    /**
     * Instantiates a new Figure category.
     *
     * @param code        the code
     * @param name        the name
     * @param description the description
     */
    public FigureCategory(CategoryCode code, CategoryName name, CategoryDescription description) {
        Preconditions.noneNull(code, name, "Category Name cannot be null for FigureCategory");
        // FigureDescription can be null/empty based on its VO's rules

        this.code = code;
        this.name = name;
        this.description = description;
        this.status = CategoryStatus.ACTIVE; // Default status
        this.creationDate = CreationTimestamp.fromCalendar(CurrentTimeCalendars.now());
        this.statusAlterationDate =  StatusAlterationTimestamp.fromCalendar(this.creationDate.asCalendar());
    }

    @Override
    public CategoryCode identity() {
        return this.code;
    }

    /**
     * Name category name.
     *
     * @return the category name
     */
    public CategoryName name() {
        return this.name;
    }

    /**
     * Description category description.
     *
     * @return the category description
     */
    public CategoryDescription description() {
        return this.description;
    }

    /**
     * Status category status.
     *
     * @return the category status
     */
    public CategoryStatus status() {
        return this.status;
    }

    /**
     * Creation date creation timestamp.
     *
     * @return the creation timestamp
     */
    public CreationTimestamp creationDate() {
        return this.creationDate;
    }

    /**
     * Status alteration date status alteration timestamp.
     *
     * @return the status alteration timestamp
     */
    public StatusAlterationTimestamp statusAlterationDate() {
        return this.statusAlterationDate;
    }

    /**
     * Activate.
     */
    public void activate() {
        if (this.status == CategoryStatus.ACTIVE) {
            throw new IllegalStateException("Category is already active.");
        }
        this.status = CategoryStatus.ACTIVE;
        this.statusAlterationDate = StatusAlterationTimestamp.fromCalendar(CurrentTimeCalendars.now());
    }


    /**
     * Deactivate.
     */
    public void deactivate() {
        if (this.status == CategoryStatus.INACTIVE) {
            throw new IllegalStateException("Category is already inactive.");
        }
        this.status = CategoryStatus.INACTIVE;
        this.statusAlterationDate = StatusAlterationTimestamp.fromCalendar(CurrentTimeCalendars.now());
    }


    /**
     * Rename.
     *
     * @param newName the new name
     */
    public void rename(final CategoryName newName) {
        Preconditions.nonNull(newName, "New category name cannot be null.");
         if (this.status == CategoryStatus.INACTIVE) {
             throw new IllegalStateException("An inactive category cannot be renamed.");
         }

        if (!this.name.equals(newName)) {
            this.name = newName;
        }
    }

    /**
     * Updates the figureDescription of the figure category.
     *
     * @param newDescription The new figureDescription for the category.                       The CategoryDescription VO should handle if null/empty is valid.
     */
    public void updateDescription(final CategoryDescription newDescription) {
         if (this.status == CategoryStatus.INACTIVE) {
             throw new IllegalStateException("The figureDescription of an inactive category cannot be updated.");
         }

        if (!Objects.equals(this.description, newDescription)) {
            this.description = newDescription;
        }
    }


    @Override
    public boolean equals(Object o) {
        return DomainEntities.areEqual(this, o);
    }

    @Override
    public int hashCode() {
        return DomainEntities.hashCode(this);
    }

    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof FigureCategory)) {
            return false;
        }
        final FigureCategory that = (FigureCategory) other;
        if (this == that) {
            return true;
        }
        // For an aggregate, identity is often the primary check for sameness.
        // Including mutable fields like name, figureDescription, status in sameAs means
        // that an entity is not the "same" as its previous state after an edit.
        // This might be intended or not, depending on the specific use case of sameAs().
        // A simpler version could be: return identity().equals(that.identity());
        return identity().equals(that.identity()) &&
                name.equals(that.name()) &&
                Objects.equals(description, that.description()) && // Use Objects.equals for nullable figureDescription
                status.equals(that.status());
    }

}