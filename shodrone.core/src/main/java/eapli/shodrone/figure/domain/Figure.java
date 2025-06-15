package eapli.shodrone.figure.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.figurecategory.domain.FigureCategory;
import eapli.shodrone.infraestructure.util.search.SearchNormalizer;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import eapli.shodrone.drone.domain.DroneType;

/**
 * The type Figure.
 */
@Entity
public class Figure implements AggregateRoot<FigureCode> {

    @Version
    private Long version;

    @EmbeddedId
    private FigureCode code; // "a figure has a code"

    @Embedded // Value Object for figureDescription
    @AttributeOverride(name = "descriptionValue", column = @Column(name = "figureDescription", length = 2048))
    private FigureDescription figureDescription; // "a figureDescription"

    @Embedded
    @AttributeOverride(name = "code", column = @Column(name = "dsl_code", columnDefinition = "TEXT"))
    private DSLCode dslCode;

    @Embedded // Value Object for DSL Version
    @AttributeOverride(name = "version", column = @Column(name = "dsl_version"))
    private DSLVersion dslVersion; // "a version", "DSL version"

    @Enumerated(EnumType.STRING)
    private FigureType type; // From existing model

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "figurecategory_code")
    private FigureCategory figureCategory;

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

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "Figure_DroneTypes",
            joinColumns = @JoinColumn(name = "figure_code")
    )
    @AttributeOverride(name = "type", column = @Column(name = "drone_type"))
    private Set<DroneType> droneTypes = new HashSet<>();

    // Fields for search optimization ONLY TO BE USED FOR SEARCH
    @Column(name = "searchable_category")
    private String searchableCategory;

    @Lob
    @Column(name = "searchable_keywords_text")
    private String searchableKeywordsAsText;

    /**
     * Instantiates a new Figure.
     */
    protected Figure() {
        // for JPA
    }

    /**
     * Instantiates a new Figure.
     *
     * @param code                    the code
     * @param figureDescription       the figure description
     * @param dslCode                 the dsl code
     * @param dslVersion              the dsl version
     * @param type                    the type
     * @param figureCategoryAggregate the figure category aggregate
     * @param keywords                the keywords
     * @param designer                the designer
     * @param exclusiveCustomer       the exclusive customer
     * @param droneTypes              the drone types
     */
    public Figure(FigureCode code, FigureDescription figureDescription, DSLCode dslCode, DSLVersion dslVersion,
                  FigureType type, FigureCategory figureCategoryAggregate, Set<Keyword> keywords,
                  ShodroneUser designer, Customer exclusiveCustomer, Set<DroneType> droneTypes) {
        Preconditions.noneNull(code, figureDescription, dslCode, dslVersion, type, figureCategoryAggregate, designer, keywords, droneTypes);

        this.code = code;
        this.figureDescription = figureDescription;
        this.dslCode = dslCode;
        this.dslVersion = dslVersion;
        this.type = type;
        this.figureCategory = figureCategoryAggregate;
        this.keywords = new HashSet<>(keywords);
        this.status = FigureStatus.ACTIVE;
        this.designer = designer;
        this.exclusiveCustomer = exclusiveCustomer;
        this.droneTypes = new HashSet<>(droneTypes);

        updateSearchableFields();
    }

    private void updateSearchableFields() {
        if (this.figureCategory != null && this.figureCategory.name() != null) {
            this.searchableCategory = SearchNormalizer.normalizeForSearch(this.figureCategory.name().toString()); // Or category.getValue()
        }else{
            this.searchableCategory = null;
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

    /**
     * Code figure code.
     *
     * @return the figure code
     */
    public FigureCode code() {
        return identity();
    }

    /**
     * Description figure description.
     *
     * @return the figure description
     */
    public FigureDescription description() {
        return this.figureDescription;
    }

    /**
     * Dsl code dsl code.
     *
     * @return the dsl code
     */
    public DSLCode dslCode() {
        return this.dslCode;
    }

    /**
     * Dsl version dsl version.
     *
     * @return the dsl version
     */
    public DSLVersion dslVersion() {
        return this.dslVersion;
    }

    /**
     * Type figure type.
     *
     * @return the figure type
     */
    public FigureType type() {
        return this.type;
    }

    /**
     * Figure category figure category.
     *
     * @return the figure category
     */
    public FigureCategory figureCategory() {
        return figureCategory;
    }

    /**
     * Keywords set.
     *
     * @return the set
     */
    public Set<Keyword> keywords() {
        return new HashSet<>(this.keywords); // Return a copy
    }

    /**
     * Status figure status.
     *
     * @return the figure status
     */
    public FigureStatus status() {
        return this.status;
    }

    /**
     * Designer shodrone user.
     *
     * @return the shodrone user
     */
    public ShodroneUser designer() {
        return this.designer;
    }

    /**
     * Exclusive customer customer.
     *
     * @return the customer
     */
    public Customer exclusiveCustomer() {
        return this.exclusiveCustomer;
    }

    /**
     * Is public boolean.
     *
     * @return the boolean
     */
    public boolean isPublic() {
        return this.exclusiveCustomer == null;
    }

    /**
     * Is active boolean.
     *
     * @return the boolean
     */
    public boolean isActive() {
        return this.status == FigureStatus.ACTIVE;
    }

    /**
     * Decommissions the figure by setting its status to INACTIVE.
     *
     * @throws IllegalStateException if the figure is already inactive.
     */
    public void decommission() {
        if (this.status == FigureStatus.INACTIVE) {
            throw new IllegalStateException("Figure " + this.code + " is already decommissioned.");
        }
        this.status = FigureStatus.INACTIVE;
    }

    /**
     * Change description.
     *
     * @param newFigureDescription the new figure description
     */
    public void changeDescription(FigureDescription newFigureDescription) {
        Preconditions.nonNull(newFigureDescription);
        this.figureDescription = newFigureDescription;
    }

    /**
     * Change category.
     *
     * @param newCategory the new category
     */
    public void changeCategory(FigureCategory newCategory) {
        Preconditions.nonNull(newCategory);
        this.figureCategory = newCategory;
        updateSearchableFields();
    }

    /**
     * Update keywords.
     *
     * @param newKeywords the new keywords
     */
    public void updateKeywords(Set<Keyword> newKeywords) {
        Preconditions.nonNull(newKeywords);
        Preconditions.nonEmpty(newKeywords, "Figure must have at least one keyword.");
        this.keywords = new HashSet<>(newKeywords);
        updateSearchableFields();
    }

    /**
     * Update dsl.
     *
     * @param newDslCode    the new dsl code
     * @param newDslVersion the new dsl version
     */
    public void updateDSL(DSLCode newDslCode, DSLVersion newDslVersion) {
        Preconditions.noneNull(newDslCode, newDslVersion);
        this.dslCode = newDslCode;
        this.dslVersion = newDslVersion;
        // Note: If DSL version change implies a new "conceptual version" of the figure,
        // this might lead to creating a new Figure entity with a new FigureCode,
        // rather than mutating this one. This depends on how "different versions of the figure can be in use"
        // is interpreted at the aggregate level. The current model treats each Figure entity as one version.
    }

    /**
     * Activate.
     */
    public void activate() {
        this.status = FigureStatus.ACTIVE;
    }

    /**
     * Deactivate.
     */
    public void deactivate() {
        this.status = FigureStatus.INACTIVE;
    }

    /**
     * Make public.
     */
    public void makePublic() {
        this.exclusiveCustomer = null;
    }

    /**
     * Make exclusive to.
     *
     * @param customer the customer
     */
    public void makeExclusiveTo(Customer customer) {
        Preconditions.nonNull(customer);
        this.exclusiveCustomer = customer;
    }

    /**
     * Change designer.
     *
     * @param newDesigner the new designer
     */
    public void changeDesigner(ShodroneUser newDesigner) {
        Preconditions.nonNull(newDesigner);
        this.designer = newDesigner;
    }


    /**
     * Drone types set.
     *
     * @return the set
     */
    public Set<DroneType> droneTypes() {
        return new HashSet<>(this.droneTypes);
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
        return identity().equals(that.identity());
    }

    @Override
    public int hashCode() {
        return Objects.hash(code); // Based on identity
    }
}