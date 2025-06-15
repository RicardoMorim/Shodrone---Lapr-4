package eapli.shodrone.figure.domain;

import eapli.framework.domain.model.DomainFactory;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.figurecategory.domain.FigureCategory;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import eapli.shodrone.drone.domain.DroneType;

import java.util.HashSet;
import java.util.Set;

/**
 * The type Figure builder.
 */
public class FigureBuilder implements DomainFactory<Figure> {

    private FigureCode code;
    private FigureDescription figureDescription;
    private DSLCode dslCode;
    private DSLVersion dslVersion;
    private FigureType type;
    private FigureCategory figureCategory;
    private Set<Keyword> keywords = new HashSet<>();
    private ShodroneUser designer;
    private Customer exclusiveCustomer;
    private Set<DroneType> droneTypes = new HashSet<>();

    /**
     * With code figure builder.
     *
     * @param codeStr the code str
     * @return the figure builder
     */
    public FigureBuilder withCode(String codeStr) {
        this.code = FigureCode.valueOf(codeStr);
        return this;
    }

    /**
     * With code figure builder.
     *
     * @param code the code
     * @return the figure builder
     */
    public FigureBuilder withCode(FigureCode code) {
        this.code = code;
        return this;
    }

    /**
     * With description figure builder.
     *
     * @param descriptionStr the description str
     * @return the figure builder
     */
    public FigureBuilder withDescription(String descriptionStr) {
        this.figureDescription = FigureDescription.valueOf(descriptionStr);
        return this;
    }

    /**
     * With description figure builder.
     *
     * @param figureDescription the figure description
     * @return the figure builder
     */
    public FigureBuilder withDescription(FigureDescription figureDescription) {
        this.figureDescription = figureDescription;
        return this;
    }

    /**
     * With dsl code figure builder.
     *
     * @param dslCodeStr the dsl code str
     * @return the figure builder
     */
    public FigureBuilder withDslCode(String dslCodeStr) {
        this.dslCode = DSLCode.valueOf(dslCodeStr);
        return this;
    }

    /**
     * With dsl code figure builder.
     *
     * @param dslCode the dsl code
     * @return the figure builder
     */
    public FigureBuilder withDslCode(DSLCode dslCode) {
        this.dslCode = dslCode;
        return this;
    }

    /**
     * With dsl version figure builder.
     *
     * @param dslVersionStr the dsl version str
     * @return the figure builder
     */
    public FigureBuilder withDslVersion(String dslVersionStr) {
        this.dslVersion = DSLVersion.valueOf(dslVersionStr);
        return this;
    }

    /**
     * With dsl version figure builder.
     *
     * @param dslVersion the dsl version
     * @return the figure builder
     */
    public FigureBuilder withDslVersion(DSLVersion dslVersion) {
        this.dslVersion = dslVersion;
        return this;
    }

    /**
     * With type figure builder.
     *
     * @param type the type
     * @return the figure builder
     */
    public FigureBuilder withType(FigureType type) {
        this.type = type;
        return this;
    }

    /**
     * With figure category figure builder.
     *
     * @param figureCategory the figure category
     * @return the figure builder
     */
    public FigureBuilder withFigureCategory(FigureCategory figureCategory) {
        this.figureCategory = figureCategory;
        return this;
    }

    /**
     * With keyword strings figure builder.
     *
     * @param keywordStrs the keyword strs
     * @return the figure builder
     */
    public FigureBuilder withKeywordStrings(Set<String> keywordStrs) {
        this.keywords.clear();
        if (keywordStrs != null) {
            for (String kw : keywordStrs) {
                this.keywords.add(Keyword.valueOf(kw));
            }
        }
        return this;
    }

    /**
     * With keywords figure builder.
     *
     * @param keywords the keywords
     * @return the figure builder
     */
    public FigureBuilder withKeywords(Set<Keyword> keywords) {
        this.keywords = new HashSet<>(keywords);
        return this;
    }

    /**
     * Designed by figure builder.
     *
     * @param designer the designer
     * @return the figure builder
     */
    public FigureBuilder designedBy(ShodroneUser designer) {
        this.designer = designer;
        return this;
    }

    /**
     * For public use figure builder.
     *
     * @return the figure builder
     */
    public FigureBuilder forPublicUse() {
        this.exclusiveCustomer = null;
        return this;
    }

    /**
     * Exclusive to figure builder.
     *
     * @param customer the customer
     * @return the figure builder
     */
    public FigureBuilder exclusiveTo(Customer customer) {
        this.exclusiveCustomer = customer;
        return this;
    }

    /**
     * With drone types figure builder.
     *
     * @param droneTypes the set of drone types
     * @return the figure builder
     */
    public FigureBuilder withDroneTypes(Set<DroneType> droneTypes) {
        this.droneTypes = new HashSet<>(droneTypes);
        return this;
    }

    @Override
    public Figure build() {
        return new Figure(
                this.code,
                this.figureDescription,
                this.dslCode,
                this.dslVersion,
                this.type,
                this.figureCategory,
                this.keywords,
                this.designer,
                this.exclusiveCustomer,
                this.droneTypes
        );
    }
}