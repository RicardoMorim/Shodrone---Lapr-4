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

    public FigureBuilder withCode(String codeStr) {
        this.code = FigureCode.valueOf(codeStr);
        return this;
    }

    public FigureBuilder withCode(FigureCode code) {
        this.code = code;
        return this;
    }

    public FigureBuilder withDescription(String descriptionStr) {
        this.figureDescription = FigureDescription.valueOf(descriptionStr);
        return this;
    }

    public FigureBuilder withDescription(FigureDescription figureDescription) {
        this.figureDescription = figureDescription;
        return this;
    }

    public FigureBuilder withDslCode(String dslCodeStr) {
        this.dslCode = DSLCode.valueOf(dslCodeStr);
        return this;
    }

    public FigureBuilder withDslCode(DSLCode dslCode) {
        this.dslCode = dslCode;
        return this;
    }

    public FigureBuilder withDslVersion(String dslVersionStr) {
        this.dslVersion = DSLVersion.valueOf(dslVersionStr);
        return this;
    }

    public FigureBuilder withDslVersion(DSLVersion dslVersion) {
        this.dslVersion = dslVersion;
        return this;
    }

    public FigureBuilder withType(FigureType type) {
        this.type = type;
        return this;
    }

    public FigureBuilder withFigureCategory(FigureCategory figureCategory) {
        this.figureCategory = figureCategory;
        return this;
    }

    public FigureBuilder withKeywordStrings(Set<String> keywordStrs) {
        this.keywords.clear();
        if (keywordStrs != null) {
            for (String kw : keywordStrs) {
                this.keywords.add(Keyword.valueOf(kw));
            }
        }
        return this;
    }

    public FigureBuilder withKeywords(Set<Keyword> keywords) {
        this.keywords = new HashSet<>(keywords);
        return this;
    }

    public FigureBuilder designedBy(ShodroneUser designer) {
        this.designer = designer;
        return this;
    }

    public FigureBuilder forPublicUse() {
        this.exclusiveCustomer = null;
        return this;
    }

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