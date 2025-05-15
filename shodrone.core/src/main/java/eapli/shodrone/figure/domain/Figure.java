package eapli.shodrone.figure.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.customer.domain.Customer; // Assuming this is the Customer entity
import eapli.shodrone.infraestructure.util.search.SearchNormalizer;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser; // Assuming this for the designer
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
public class Figure implements AggregateRoot<FigureCode> {

    @EmbeddedId
    private FigureCode code; // "a figure has a code"

    @Embedded // Value Object for description
    @AttributeOverride(name = "descriptionValue", column = @Column(name = "description", length = 2048))
    private Description description; // "a description"

    @Embedded
    @AttributeOverride(name = "code", column = @Column(name = "dsl_code", columnDefinition = "TEXT"))
    private DSLCode dslCode;

    @Embedded // Value Object for DSL Version
    @AttributeOverride(name = "version", column = @Column(name = "dsl_version"))
    private DSLVersion dslVersion; // "a version", "DSL version"

    @Enumerated(EnumType.STRING)
    private FigureType type; // From existing model

    @Embedded // Value Object for Category
    @AttributeOverride(name = "categoryValue", column = @Column(name = "category"))
    private Category category;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "Figure_Keywords", joinColumns = @JoinColumn(name = "figure_code"))
    @AttributeOverride(name = "keywordValue", column = @Column(name = "keyword", nullable = false))
    private Set<Keyword> keywords;

    @Enumerated(EnumType.STRING)
    private FigureStatus status; // Replaces isActive boolean

    @ManyToOne(fetch = FetchType.LAZY) // "The figure designer should also be stored"
    @JoinColumn(name = "designer_username") // FK to ShodroneUser's username (PK)
    private ShodroneUser designer;

    @ManyToOne(fetch = FetchType.LAZY) // "if it is an exclusive one, the client"
    @JoinColumn(name = "exclusive_customer_vat") // FK to Customer's VAT (PK)
    private Customer exclusiveCustomer; // Null if public

    // Fields for search optimization ONLY TO BE USED FOR SEARCH
    @Column(name = "searchable_category")
    private String searchableCategory;

    @Lob
    @Column(name = "searchable_keywords_text")
    private String searchableKeywordsAsText;

    protected Figure() {
        // for JPA
    }

    public Figure(final FigureCode code, final Description description, final DSLCode dslCode, final DSLVersion dslVersion,
                  final FigureType type, final Category category, final Set<Keyword> keywords,
                  final ShodroneUser designer, final Customer exclusiveCustomer /* can be null for public figures */) {
        Preconditions.noneNull(code, description, dslCode, dslVersion, type, category, keywords, designer);
        // exclusiveCustomer can be null
        Preconditions.nonEmpty(keywords, "Figure must have at least one keyword.");

        this.code = code;
        this.description = description;
        this.dslCode = dslCode;
        this.dslVersion = dslVersion;
        this.type = type;
        this.category = category;
        this.keywords = new HashSet<>(keywords); // Defensive copy
        this.status = FigureStatus.ACTIVE; // Default to active on creation, or pass as param
        this.designer = designer;
        this.exclusiveCustomer = exclusiveCustomer;

        updateSearchableFields();
    }

    private void updateSearchableFields() {
        if (this.category != null) {
            this.searchableCategory = SearchNormalizer.normalizeForSearch(this.category.toString()); // Or category.getValue()
        }
        if (this.keywords != null && !this.keywords.isEmpty()) {
            this.searchableKeywordsAsText = this.keywords.stream()
                    .map(kw -> SearchNormalizer.normalizeForSearch(kw.toString())) // Or kw.getValue()
                    .collect(Collectors.joining(" "));
        } else {
            this.searchableKeywordsAsText = "";
        }
    }

    @Override
    public FigureCode identity() {
        return this.code;
    }

    public FigureCode code() {
        return identity();
    }

    public Description description() {
        return this.description;
    }

    public DSLCode dslCode() {
        return this.dslCode;
    }

    public DSLVersion dslVersion() {
        return this.dslVersion;
    }

    public FigureType type() {
        return this.type;
    }

    public Category category() {
        return this.category;
    }

    public Set<Keyword> keywords() {
        return new HashSet<>(this.keywords); // Return a copy
    }

    public FigureStatus status() {
        return this.status;
    }

    public ShodroneUser designer() {
        return this.designer;
    }

    public Customer exclusiveCustomer() {
        return this.exclusiveCustomer;
    }

    public boolean isPublic() {
        return this.exclusiveCustomer == null;
    }

    public boolean isActive() {
        return this.status == FigureStatus.ACTIVE;
    }

    // --- Mutators ---
    public void changeDescription(Description newDescription) {
        Preconditions.nonNull(newDescription);
        this.description = newDescription;
    }

    public void changeCategory(Category newCategory) {
        Preconditions.nonNull(newCategory);
        this.category = newCategory;
        updateSearchableFields();
    }

    public void updateKeywords(Set<Keyword> newKeywords) {
        Preconditions.nonNull(newKeywords);
        Preconditions.nonEmpty(newKeywords, "Figure must have at least one keyword.");
        this.keywords = new HashSet<>(newKeywords);
        updateSearchableFields();
    }

    public void updateDSL(DSLCode newDslCode, DSLVersion newDslVersion) {
        Preconditions.noneNull(newDslCode, newDslVersion);
        this.dslCode = newDslCode;
        this.dslVersion = newDslVersion;
        // Note: If DSL version change implies a new "conceptual version" of the figure,
        // this might lead to creating a new Figure entity with a new FigureCode,
        // rather than mutating this one. This depends on how "different versions of the figure can be in use"
        // is interpreted at the aggregate level. The current model treats each Figure entity as one version.
    }

    public void activate() {
        this.status = FigureStatus.ACTIVE;
    }

    public void deactivate() {
        this.status = FigureStatus.INACTIVE;
    }

    public void makePublic() {
        this.exclusiveCustomer = null;
    }

    public void makeExclusiveTo(Customer customer) {
        Preconditions.nonNull(customer);
        this.exclusiveCustomer = customer;
    }

    public void changeDesigner(ShodroneUser newDesigner) {
        Preconditions.nonNull(newDesigner);
        this.designer = newDesigner;
    }


    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof Figure)) {
            return false;
        }
        final Figure that = (Figure) other;
        if (this == that) {
            return true;
        }
        return identity().equals(that.identity()); // For aggregates, identity equality is usually sufficient
        // If full state comparison is needed, add other fields:
        // && this.description.equals(that.description) &&
        //    this.dslCode.equals(that.dslCode) &&
        //    this.dslVersion.equals(that.dslVersion) &&
        //    this.type == that.type &&
        //    this.category.equals(that.category) &&
        //    this.keywords.equals(that.keywords) &&
        //    this.status == that.status &&
        //    this.designer.equals(that.designer) && // Requires SystemUser/ShodroneUser to have proper equals
        //    Objects.equals(this.exclusiveCustomer, that.exclusiveCustomer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code); // Based on identity
    }
}