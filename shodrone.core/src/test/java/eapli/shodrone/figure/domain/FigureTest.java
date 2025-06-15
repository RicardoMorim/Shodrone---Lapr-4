package eapli.shodrone.figure.domain;

import eapli.framework.infrastructure.authz.domain.model.*;
import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.CustomerName;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.drone.domain.DroneType;
import eapli.shodrone.figurecategory.domain.CategoryCode;
import eapli.shodrone.figurecategory.domain.CategoryDescription;
import eapli.shodrone.figurecategory.domain.CategoryName;
import eapli.shodrone.figurecategory.domain.FigureCategory;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import eapli.shodrone.usermanagement.domain.PhoneNumber;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Figure test.
 */
class FigureTest {    private FigureCategory testFigureCategory;
    private ShodroneUser testDesigner;
    private Customer testCustomer;

    // Default valid parameters for constructor
    private FigureCode code;
    private FigureDescription description;
    private DSLCode dslCode;
    private DSLVersion dslVersion;
    private FigureType type;
    private Set<Keyword> keywords;
    private Set<DroneType> droneTypes;

    /**
     * Sets up.
     */    @BeforeEach
    void setUp() {        code = FigureCode.valueOf("FIGTEST01");
        description = FigureDescription.valueOf("A test figure");
        dslCode = DSLCode.valueOf("some_dsl_code_example");
        dslVersion = DSLVersion.valueOf("1.0");
        type = FigureType.STATIC;        keywords = new HashSet<>(Set.of(Keyword.valueOf("test"), Keyword.valueOf("figure")));
        droneTypes = new HashSet<>(); // Empty set for testing
        // Optionally add some drone types for more comprehensive testing
        // droneTypes.add(DroneType.valueOf("TestDroneType1"));
        // droneTypes.add(DroneType.valueOf("TestDroneType2"));

        // Create real FigureCategory
        CategoryName categoryName = CategoryName.valueOf("Test Category Name");
        CategoryCode categoryCode = CategoryCode.valueOf("CAT01");
        CategoryDescription categoryDesc = CategoryDescription.valueOf("Test category description");
        testFigureCategory = new FigureCategory(categoryCode, categoryName, categoryDesc);

        // Create real ShodroneUser (Designer)
        SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        userBuilder.withUsername("designerUser")
                .withPassword("Password123")
                .withName("Desi", "Gner")                .withEmail("designer@example.com")
                .withRoles(Set.of(ShodroneRoles.SHOW_DESIGNER));
        SystemUser systemUser = userBuilder.build();
        PhoneNumber designerPhone = PhoneNumber.valueOf("+1122334455");
        testDesigner = new ShodroneUser(systemUser, designerPhone);

        // Create real Customer
        VATNumber customerVAT = VATNumber.valueOf("PT123456789");
        Address customerAddress = Address.valueOf("Main Street 123", "Customer City", "12345", "CustomerCountry");
        testCustomer = new Customer(customerVAT, customerAddress, CustomerName.valueOf("Ricardo"));
    }    private Figure createDefaultFigure() {
        return new Figure(code, description, dslCode, dslVersion, type, testFigureCategory, keywords, testDesigner, null, droneTypes); // Public by default
    }

    private Figure createExclusiveFigure() {
        return new Figure(code, description, dslCode, dslVersion, type, testFigureCategory, keywords, testDesigner, testCustomer, droneTypes);
    }

    /**
     * Constructor valid public figure initializes correctly.
     */    @Test
    void constructor_ValidPublicFigure_InitializesCorrectly() {
        Figure figure = new Figure(code, description, dslCode, dslVersion, type, testFigureCategory, keywords, testDesigner, null, droneTypes);

        assertEquals(code, figure.identity());
        assertEquals(description, figure.description());
        assertEquals(dslCode, figure.dslCode());
        assertEquals(dslVersion, figure.dslVersion());
        assertEquals(type, figure.type());
        assertEquals(testFigureCategory, figure.figureCategory());
        assertEquals(keywords, figure.keywords());
        assertEquals(FigureStatus.ACTIVE, figure.status());
        assertEquals(testDesigner, figure.designer());
        assertNull(figure.exclusiveCustomer());
        assertTrue(figure.isPublic());
        assertTrue(figure.isActive());
    }

    /**
     * Constructor valid exclusive figure initializes correctly.
     */
    @Test
    void constructor_ValidExclusiveFigure_InitializesCorrectly() {
        Figure figure = createExclusiveFigure();

        assertEquals(testCustomer, figure.exclusiveCustomer());
        assertFalse(figure.isPublic());
    }

    /**
     * Constructor null parameters throws illegal argument exception.
     */    @Test
    void constructor_NullParameters_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Figure(null, description, dslCode, dslVersion, type, testFigureCategory, keywords, testDesigner, null, droneTypes));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, null, dslCode, dslVersion, type, testFigureCategory, keywords, testDesigner, null, droneTypes));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, description, null, dslVersion, type, testFigureCategory, keywords, testDesigner, null, droneTypes));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, description, dslCode, null, type, testFigureCategory, keywords, testDesigner, null, droneTypes));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, description, dslCode, dslVersion, null, testFigureCategory, keywords, testDesigner, null, droneTypes));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, description, dslCode, dslVersion, type, null, keywords, testDesigner, null, droneTypes));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, description, dslCode, dslVersion, type, testFigureCategory, null, testDesigner, null, droneTypes));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, description, dslCode, dslVersion, type, testFigureCategory, keywords, null, null, droneTypes));
        assertThrows(IllegalArgumentException.class, () -> new Figure(code, description, dslCode, dslVersion, type, testFigureCategory, keywords, testDesigner, null, null));
    }

    /**
     * Constructor empty keywords allowed.
     */    @Test
    void constructor_EmptyKeywords_Allowed() {
        Set<Keyword> emptyKeywords = new HashSet<>();
        Figure figure = new Figure(code, description, dslCode, dslVersion, type, testFigureCategory, emptyKeywords, testDesigner, null, droneTypes);
        assertTrue(figure.keywords().isEmpty());
    }


    /**
     * Gets return correct values.
     */
    @Test
    void getters_ReturnCorrectValues() {
        Figure figure = createDefaultFigure();
        assertEquals(code, figure.code()); // Alias for identity()
        // Other getters tested in constructor tests implicitly
    }

    /**
     * Keywords returns defensive copy.
     */
    @Test
    void keywords_ReturnsDefensiveCopy() {
        Figure figure = createDefaultFigure();
        Set<Keyword> kws = figure.keywords();
        assertNotSame(kws, figure.keywords(), "keywords() should return a copy."); // Ensure it's a copy
        kws.add(Keyword.valueOf("external_add")); // Modify the copy
        assertNotEquals(kws.size(), figure.keywords().size(), "Original keywords in Figure should be unchanged.");
        assertEquals(keywords.size(), figure.keywords().size());
    }

    /**
     * Decommission active figure sets status to inactive.
     */
    @Test
    void decommission_ActiveFigure_SetsStatusToInactive() {
        Figure figure = createDefaultFigure();
        figure.decommission();
        assertEquals(FigureStatus.INACTIVE, figure.status());
        assertFalse(figure.isActive());
    }

    /**
     * Decommission inactive figure throws illegal state exception.
     */
    @Test
    void decommission_InactiveFigure_ThrowsIllegalStateException() {
        Figure figure = createDefaultFigure();
        figure.decommission(); // Now inactive
        assertThrows(IllegalStateException.class, figure::decommission);
    }

    /**
     * Change description valid new description updates description.
     */
    @Test
    void changeDescription_ValidNewDescription_UpdatesDescription() {
        Figure figure = createDefaultFigure();
        FigureDescription newDescription = FigureDescription.valueOf("New description");
        figure.changeDescription(newDescription);
        assertEquals(newDescription, figure.description());
    }

    /**
     * Change description null description throws illegal argument exception.
     */
    @Test
    void changeDescription_NullDescription_ThrowsIllegalArgumentException() {
        Figure figure = createDefaultFigure();
        assertThrows(IllegalArgumentException.class, () -> figure.changeDescription(null));
    }

    /**
     * Change category valid new category updates category.
     */
    @Test
    void changeCategory_ValidNewCategory_UpdatesCategory() {
        Figure figure = createDefaultFigure();
        CategoryName newCatName = CategoryName.valueOf("New Category Name");
        CategoryCode newCatCode = CategoryCode.valueOf("NEWCAT02");
        CategoryDescription newCatDesc = CategoryDescription.valueOf("A new category description");
        FigureCategory newCategory = new FigureCategory(newCatCode, newCatName, newCatDesc);

        figure.changeCategory(newCategory);
        assertEquals(newCategory, figure.figureCategory());
    }

    /**
     * Change category null category throws illegal argument exception.
     */
    @Test
    void changeCategory_NullCategory_ThrowsIllegalArgumentException() {
        Figure figure = createDefaultFigure();
        assertThrows(IllegalArgumentException.class, () -> figure.changeCategory(null));
    }

    /**
     * Constructor and change category with valid category does not throw.
     */
    @Test
    void constructorAndChangeCategory_WithValidCategory_DoesNotThrow() {        // This test ensures that construction and changing category with a valid category
        // (which implies valid internal fields like name) does not throw an unexpected error
        // related to searchable field updates.
        Figure figure = new Figure(code, description, dslCode, dslVersion, type, testFigureCategory, keywords, testDesigner, null, droneTypes);
        assertDoesNotThrow(() -> figure.changeCategory(testFigureCategory)); // Change to the same valid category

        CategoryName otherCatName = CategoryName.valueOf("Other Category");
        CategoryCode otherCatCode = CategoryCode.valueOf("OTHCAT");
        CategoryDescription otherCatDesc = CategoryDescription.valueOf("Other desc");
        FigureCategory otherCategory = new FigureCategory(otherCatCode, otherCatName, otherCatDesc);
        assertDoesNotThrow(() -> figure.changeCategory(otherCategory)); // Change to a different valid category
    }


    /**
     * Update keywords valid new keywords updates keywords.
     */
    @Test
    void updateKeywords_ValidNewKeywords_UpdatesKeywords() {
        Figure figure = createDefaultFigure();
        Set<Keyword> newKeywords = new HashSet<>(Set.of(Keyword.valueOf("updated"), Keyword.valueOf("set")));
        figure.updateKeywords(newKeywords);
        assertEquals(newKeywords, figure.keywords());
    }

    /**
     * Update keywords null keywords throws illegal argument exception.
     */
    @Test
    void updateKeywords_NullKeywords_ThrowsIllegalArgumentException() {
        Figure figure = createDefaultFigure();
        assertThrows(IllegalArgumentException.class, () -> figure.updateKeywords(null));
    }

    /**
     * Update keywords empty keywords throws illegal argument exception.
     */
    @Test
    void updateKeywords_EmptyKeywords_ThrowsIllegalArgumentException() {
        Figure figure = createDefaultFigure();
        assertThrows(IllegalArgumentException.class, () -> figure.updateKeywords(new HashSet<>()));
    }

    /**
     * Update dsl valid new dsl updates dsl code and version.
     */
    @Test
    void updateDSL_ValidNewDsl_UpdatesDslCodeAndVersion() {
        Figure figure = createDefaultFigure();
        DSLCode newDslCode = DSLCode.valueOf("new_dsl_content");
        DSLVersion newDslVersion = DSLVersion.valueOf("2.0");
        figure.updateDSL(newDslCode, newDslVersion);
        assertEquals(newDslCode, figure.dslCode());
        assertEquals(newDslVersion, figure.dslVersion());
    }

    /**
     * Update dsl null dsl code throws illegal argument exception.
     */
    @Test
    void updateDSL_NullDslCode_ThrowsIllegalArgumentException() {
        Figure figure = createDefaultFigure();
        DSLVersion newDslVersion = DSLVersion.valueOf("2.0");
        assertThrows(IllegalArgumentException.class, () -> figure.updateDSL(null, newDslVersion));
    }

    /**
     * Update dsl null dsl version throws illegal argument exception.
     */
    @Test
    void updateDSL_NullDslVersion_ThrowsIllegalArgumentException() {
        Figure figure = createDefaultFigure();
        DSLCode newDslCode = DSLCode.valueOf("new_dsl_content");
        assertThrows(IllegalArgumentException.class, () -> figure.updateDSL(newDslCode, null));
    }

    /**
     * Activate inactive figure sets status to active.
     */
    @Test
    void activate_InactiveFigure_SetsStatusToActive() {
        Figure figure = createDefaultFigure();
        figure.decommission(); // Make it inactive
        figure.activate();
        assertEquals(FigureStatus.ACTIVE, figure.status());
        assertTrue(figure.isActive());
    }

    /**
     * Deactivate active figure sets status to inactive.
     */
    @Test
    void deactivate_ActiveFigure_SetsStatusToInactive() {
        Figure figure = createDefaultFigure();
        figure.deactivate();
        assertEquals(FigureStatus.INACTIVE, figure.status());
        assertFalse(figure.isActive());
    }

    /**
     * Make public exclusive figure becomes public.
     */
    @Test
    void makePublic_ExclusiveFigure_BecomesPublic() {
        Figure figure = createExclusiveFigure(); // Starts exclusive
        figure.makePublic();
        assertNull(figure.exclusiveCustomer());
        assertTrue(figure.isPublic());
    }

    /**
     * Make exclusive to valid customer becomes exclusive.
     */
    @Test
    void makeExclusiveTo_ValidCustomer_BecomesExclusive() {
        Figure figure = createDefaultFigure(); // Starts public
        // Use the testCustomer created in setUp
        figure.makeExclusiveTo(testCustomer);
        assertEquals(testCustomer, figure.exclusiveCustomer());
        assertFalse(figure.isPublic());
    }

    /**
     * Make exclusive to null customer throws illegal argument exception.
     */
    @Test
    void makeExclusiveTo_NullCustomer_ThrowsIllegalArgumentException() {
        Figure figure = createDefaultFigure();
        assertThrows(IllegalArgumentException.class, () -> figure.makeExclusiveTo(null));
    }

    /**
     * Change designer valid new designer updates designer.
     */
    @Test
    void changeDesigner_ValidNewDesigner_UpdatesDesigner() {
        Figure figure = createDefaultFigure();
        // Create another designer or use the existing testDesigner
        SystemUserBuilder otherUserBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        otherUserBuilder.withUsername("otherDesigner")
                .withPassword("Password321")
                .withName("Other", "Designer")
                .withEmail("other@example.com")
                .withRoles(Set.of(ShodroneRoles.SHOW_DESIGNER));
        SystemUser otherSystemUser = otherUserBuilder.build();
        PhoneNumber otherDesignerPhone = PhoneNumber.valueOf("+2233445566");
        ShodroneUser newDesigner = new ShodroneUser(otherSystemUser, otherDesignerPhone);

        figure.changeDesigner(newDesigner);
        assertEquals(newDesigner, figure.designer());
    }

    /**
     * Change designer null designer throws illegal argument exception.
     */
    @Test
    void changeDesigner_NullDesigner_ThrowsIllegalArgumentException() {
        Figure figure = createDefaultFigure();
        assertThrows(IllegalArgumentException.class, () -> figure.changeDesigner(null));
    }

    /**
     * Same as identity check.
     */
    @Test
    void sameAs_IdentityCheck() {        Figure figure1 = createDefaultFigure();
        Figure figure2 = new Figure(code, FigureDescription.valueOf("Different Desc"), dslCode, dslVersion, type, testFigureCategory, keywords, testDesigner, null, droneTypes); // Same code
        Figure figure3 = new Figure(FigureCode.valueOf("DIFF002"), description, dslCode, dslVersion, type, testFigureCategory, keywords, testDesigner, null, droneTypes); // Different code

        assertTrue(figure1.sameAs(figure1)); // Same instance
        assertTrue(figure1.sameAs(figure2)); // Same identity (code)
        assertFalse(figure1.sameAs(figure3)); // Different identity
        assertFalse(figure1.sameAs(new Object()));
        assertFalse(figure1.sameAs(null));
    }

    /**
     * Hash code based on identity.
     */
    @Test
    void hashCode_BasedOnIdentity() {        Figure figure1 = createDefaultFigure();
        Figure figure2 = new Figure(code, FigureDescription.valueOf("Another Different Desc"), dslCode, dslVersion, type, testFigureCategory, keywords, testDesigner, null, droneTypes); // Same code
        Figure figure3 = new Figure(FigureCode.valueOf("HASHDIFF003"), description, dslCode, dslVersion, type, testFigureCategory, keywords, testDesigner, null, droneTypes); // Different code

        assertEquals(figure1.hashCode(), figure2.hashCode());
        assertNotEquals(figure1.hashCode(), figure3.hashCode());
    }

    /**
     * Ensure jpa constructor exists.
     */
    @Test
    void ensureJpaConstructorExists() {
        try {
            // Attempt to create an instance using the protected no-args constructor via reflection
            Figure.class.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            fail("JPA protected no-args constructor should exist and be accessible for reflection: " + e.getMessage());
        }
    }

    /**
     * Constructor with drone types initializes correctly.
     */
    @Test
    void constructor_WithDroneTypes_InitializesCorrectly() {
        Set<DroneType> testDroneTypes = new HashSet<>();
        testDroneTypes.add(DroneType.valueOf("DroneOne"));
        testDroneTypes.add(DroneType.valueOf("DroneTwo"));
        
        Figure figure = new Figure(code, description, dslCode, dslVersion, type, testFigureCategory, keywords, testDesigner, null, testDroneTypes);
        
        assertEquals(testDroneTypes, figure.droneTypes());
        assertEquals(2, figure.droneTypes().size());
        assertTrue(figure.droneTypes().contains(DroneType.valueOf("DroneOne")));
        assertTrue(figure.droneTypes().contains(DroneType.valueOf("DroneTwo")));
    }
}