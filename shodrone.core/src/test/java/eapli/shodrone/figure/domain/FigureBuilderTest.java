package eapli.shodrone.figure.domain;

import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.figurecategory.domain.FigureCategory;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Figure builder test.
 */
class FigureBuilderTest {

    private FigureBuilder builder;

    @Mock
    private FigureCategory mockFigureCategory;
    @Mock
    private ShodroneUser mockDesigner;
    @Mock
    private Customer mockCustomer;

    // Value objects for reuse
    private FigureCode figureCode;
    private FigureDescription description;
    private DSLCode dslCode;
    private DSLVersion dslVersion;
    private Set<Keyword> keywords;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        builder = new FigureBuilder();

        figureCode = FigureCode.valueOf("FB001");
        description = FigureDescription.valueOf("Builder Test Figure");
        dslCode = DSLCode.valueOf("builder_dsl_code");
        dslVersion = DSLVersion.valueOf("1.0");
        keywords = new HashSet<>(Set.of(Keyword.valueOf("build"), Keyword.valueOf("test")));
    }

    /**
     * Build figure with all parameters using string inputs.
     */
    @Test
    void buildFigureWithAllParameters_UsingStringInputs() {
        String codeStr = "STR_CODE";
        String descStr = "String Description";
        String dslCodeStr = "string dsl code";
        String dslVersionStr = "2.0";
        Set<String> keywordStrs = Set.of("key1", "key2_str");

        Figure figure = builder
                .withCode(codeStr)
                .withDescription(descStr)
                .withDslCode(dslCodeStr)
                .withDslVersion(dslVersionStr)
                .withType(FigureType.DYNAMIC)
                .withFigureCategory(mockFigureCategory)
                .withKeywordStrings(keywordStrs)
                .designedBy(mockDesigner)
                .forPublicUse() // or .exclusiveTo(mockCustomer)
                .build();

        assertNotNull(figure);
        assertEquals(FigureCode.valueOf(codeStr), figure.identity());
        assertEquals(FigureDescription.valueOf(descStr), figure.description());
        assertEquals(DSLCode.valueOf(dslCodeStr), figure.dslCode());
        assertEquals(DSLVersion.valueOf(dslVersionStr), figure.dslVersion());
        assertEquals(FigureType.DYNAMIC, figure.type());
        assertEquals(mockFigureCategory, figure.figureCategory());

        Set<Keyword> expectedKeywords = new HashSet<>();
        for (String kw : keywordStrs) {
            expectedKeywords.add(Keyword.valueOf(kw));
        }
        assertEquals(expectedKeywords, figure.keywords());

        assertEquals(mockDesigner, figure.designer());
        assertTrue(figure.isPublic());
        assertNull(figure.exclusiveCustomer());
        assertEquals(FigureStatus.ACTIVE, figure.status()); // Default status
    }

    /**
     * Build figure with all parameters using object inputs.
     */
    @Test
    void buildFigureWithAllParameters_UsingObjectInputs() {
        Figure figure = builder
                .withCode(figureCode)
                .withDescription(description)
                .withDslCode(dslCode)
                .withDslVersion(dslVersion)
                .withType(FigureType.STATIC)
                .withFigureCategory(mockFigureCategory)
                .withKeywords(keywords)
                .designedBy(mockDesigner)
                .exclusiveTo(mockCustomer)
                .build();

        assertNotNull(figure);
        assertEquals(figureCode, figure.identity());
        assertEquals(description, figure.description());
        assertEquals(dslCode, figure.dslCode());
        assertEquals(dslVersion, figure.dslVersion());
        assertEquals(FigureType.STATIC, figure.type());
        assertEquals(mockFigureCategory, figure.figureCategory());
        assertEquals(keywords, figure.keywords());
        assertEquals(mockDesigner, figure.designer());
        assertFalse(figure.isPublic());
        assertEquals(mockCustomer, figure.exclusiveCustomer());
        assertEquals(FigureStatus.ACTIVE, figure.status());
    }

    /**
     * Build figure public and exclusive.
     */
    @Test
    void buildFigure_PublicAndExclusive() {
        Figure publicFigure = builder
                .withCode("PUB01")
                .withDescription("Public Figure")
                .withDslCode("public_dsl")
                .withDslVersion("1.0")
                .withType(FigureType.STATIC)
                .withFigureCategory(mockFigureCategory)
                .withKeywordStrings(Set.of("public"))
                .designedBy(mockDesigner)
                .forPublicUse()
                .build();

        assertTrue(publicFigure.isPublic());
        assertNull(publicFigure.exclusiveCustomer());

        Figure exclusiveFigure = builder
                .withCode("EXCL01")
                .withDescription("Exclusive Figure")
                .withDslCode("exclusive_dsl")
                .withDslVersion("1.1")
                .withType(FigureType.DYNAMIC)
                .withFigureCategory(mockFigureCategory)
                .withKeywordStrings(Set.of("exclusive"))
                .designedBy(mockDesigner)
                .exclusiveTo(mockCustomer)
                .build();

        assertFalse(exclusiveFigure.isPublic());
        assertEquals(mockCustomer, exclusiveFigure.exclusiveCustomer());
    }

    /**
     * With keyword strings null and empty set.
     */
    @Test
    void withKeywordStrings_NullAndEmptySet() {
        builder.withCode(figureCode)
                .withDescription(description)
                .withDslCode(dslCode)
                .withDslVersion(dslVersion)
                .withType(FigureType.STATIC)
                .withFigureCategory(mockFigureCategory)
                .designedBy(mockDesigner);

        // Test with null keyword strings
        Figure figureWithNullKeywords = builder.withKeywordStrings(null).build();
        assertTrue(figureWithNullKeywords.keywords().isEmpty(), "Keywords should be empty when null string set is provided.");

        // Test with empty keyword strings
        Figure figureWithEmptyKeywords = builder.withKeywordStrings(new HashSet<>()).build();
        assertTrue(figureWithEmptyKeywords.keywords().isEmpty(), "Keywords should be empty when empty string set is provided.");
        // Note: Figure constructor requires non-empty keywords if `Preconditions.nonEmpty(newKeywords...` is active in Figure.
        // The Figure constructor has: this.keywords = new HashSet<>(keywords); // Defensive copy
        // It does not enforce non-empty keywords itself, but updateKeywords does.
        // So, building with empty keywords via builder is allowed.
    }

    /**
     * With keywords defensive copy.
     */
    @Test
    void withKeywords_DefensiveCopy() {
        Set<Keyword> originalKeywords = new HashSet<>();
        Keyword k1 = Keyword.valueOf("orig1");
        originalKeywords.add(k1);

        builder.withKeywords(originalKeywords);
        // Modify original set after passing to builder
        originalKeywords.add(Keyword.valueOf("external_add"));

        Figure figure = builder.withCode("DEFCOPY01")
                .withDescription("Test")
                .withDslCode("dc_dsl")
                .withDslVersion("1.0")
                .withType(FigureType.STATIC)
                .withFigureCategory(mockFigureCategory)
                .designedBy(mockDesigner)
                .build();

        assertNotEquals(originalKeywords, figure.keywords());
        assertEquals(1, figure.keywords().size());
        assertTrue(figure.keywords().contains(k1));
    }


    /**
     * Build throws exception if required field missing before build.
     */
    @Test
    void build_ThrowsExceptionIfRequiredFieldMissingBeforeBuild() {
        // Example: Figure constructor requires FigureCode. If builder.code is null,
        // FigureCode.valueOf(null) inside withCode(String) would throw.
        // If withCode(FigureCode) is used with null, Figure constructor's Preconditions.noneNull would throw.

        // Test missing code (will fail in Figure constructor)
        FigureBuilder fb1 = new FigureBuilder()
                .withDescription(description)
                .withDslCode(dslCode)
                .withDslVersion(dslVersion)
                .withType(FigureType.STATIC)
                .withFigureCategory(mockFigureCategory)
                .withKeywords(keywords)
                .designedBy(mockDesigner);
        assertThrows(IllegalArgumentException.class, fb1::build, "Building without code should fail in Figure constructor");

        // Test missing description
        FigureBuilder fb2 = new FigureBuilder()
                .withCode(figureCode)
                // .withDescription(description)
                .withDslCode(dslCode)
                .withDslVersion(dslVersion)
                .withType(FigureType.STATIC)
                .withFigureCategory(mockFigureCategory)
                .withKeywords(keywords)
                .designedBy(mockDesigner);
        assertThrows(IllegalArgumentException.class, fb2::build, "Building without description should fail in Figure constructor");

        // And so on for other non-nullable fields in Figure constructor:
        // dslCode, dslVersion, type, figureCategory, designer
        // (keywords can be empty but not null if passed to Figure constructor, builder handles this)
    }
}
