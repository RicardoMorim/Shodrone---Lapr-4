package eapli.shodrone.figure.domain;

import eapli.framework.domain.model.DomainFactory;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser; // Assuming ShodroneUser is the type for designer

import java.util.HashSet;
import java.util.Set;

public class FigureBuilder implements DomainFactory<Figure> {

    private FigureCode code;
    private Description description;
    private DSLCode dslCode;
    private DSLVersion dslVersion;
    private FigureType type;
    private Category category;
    private Set<Keyword> keywords = new HashSet<>();
    private ShodroneUser designer;
    private Customer exclusiveCustomer;

    public FigureBuilder withCode(String codeStr) {
        this.code = FigureCode.valueOf(codeStr);
        return this;
    }

    public FigureBuilder withCode(FigureCode code) {
        this.code = code;
        return this;
    }

    public FigureBuilder withDescription(String descriptionStr) {
        this.description = Description.valueOf(descriptionStr);
        return this;
    }

    public FigureBuilder withDescription(Description description) {
        this.description = description;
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

    public FigureBuilder withCategory(String categoryStr) {
        this.category = Category.valueOf(categoryStr);
        return this;
    }

    public FigureBuilder withCategory(Category category) {
        this.category = category;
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

    @Override
    public Figure build() {
        // The Figure constructor already handles Preconditions and setting default status to ACTIVE
        // and calling updateSearchableFields()
        return new Figure(
                this.code,
                this.description,
                this.dslCode,
                this.dslVersion,
                this.type,
                this.category,
                this.keywords,
                this.designer,
                this.exclusiveCustomer
        );
    }
}