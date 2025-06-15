package eapli.shodrone.figure.domain;

import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.authz.domain.model.Name;
import eapli.framework.infrastructure.authz.domain.model.NilPasswordPolicy;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.CustomerName;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.DTO.FigureDTOMapper;
import eapli.shodrone.figurecategory.domain.CategoryCode;
import eapli.shodrone.figurecategory.domain.CategoryDescription;
import eapli.shodrone.figurecategory.domain.CategoryName;
import eapli.shodrone.figurecategory.domain.FigureCategory;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTOMapper;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import eapli.shodrone.usermanagement.domain.PhoneNumber;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.SimpleDateFormat;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Figure dto mapper test.
 */
class FigureDTOMapperTest {

    private FigureDTOMapper figureDTOMapper;
    private FigureCategoryDTOMapper realCategoryMapper; // To get expected category DTOs

    // Test objects
    private FigureCategory testFigureCategory;
    private FigureCategory testFigureCategory2; // Another category for diversity in lists
    private ShodroneUser testDesigner;
    private Customer testCustomer;
    private Figure baseTestFigure; // A fully constructed figure for modification in tests

    // Expected DTO for the testFigureCategory
    private FigureCategoryDTO expectedTestFigureCategoryDTO;
    private FigureCategoryDTO expectedTestFigureCategoryDTO2;


    // Date formatter as used in FigureCategoryDTOMapper
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");


    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        figureDTOMapper = new FigureDTOMapper();
        realCategoryMapper = new FigureCategoryDTOMapper(); // For generating expected DTOs

        // 1. Create real FigureCategory
        CategoryCode catCode = CategoryCode.valueOf("CATCODE01");
        CategoryName catName = CategoryName.valueOf("Test Category");
        CategoryDescription catDesc = CategoryDescription.valueOf("A description for the test category.");
        testFigureCategory = new FigureCategory(catCode, catName, catDesc);

        CategoryCode catCode2 = CategoryCode.valueOf("CATCODE02");
        CategoryName catName2 = CategoryName.valueOf("Another Test Category");
        CategoryDescription catDesc2 = CategoryDescription.valueOf("Description for another category.");
        testFigureCategory2 = new FigureCategory(catCode2, catName2, catDesc2);


        // 2. Create real ShodroneUser (Designer)
        SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        userBuilder.withUsername("testDesigner")
                .withPassword("Password123")
                .withName("Test", "Designer")
                .withEmail("designer@example.com")
                .withRoles(Set.of(ShodroneRoles.SHOW_DESIGNER)); // Adjust role if necessary
        testDesigner = new ShodroneUser(userBuilder.build(), PhoneNumber.valueOf("+1234567890"));

        // 3. Create real Customer
        VATNumber customerVAT = VATNumber.valueOf("PT999888777");
        // Corrected Customer constructor call if it needs more parameters like name, email, phone
        Name customerDomainName = Name.valueOf("Test", "Customer");
        EmailAddress customerEmail = EmailAddress.valueOf("customer@example.com");
        PhoneNumber customerPhone = PhoneNumber.valueOf("+0987654321");
        Address customerAddress = Address.valueOf("Customer Street 1", "Customer City", "54321", "CustomerCountry");
        testCustomer = new Customer(customerVAT, customerAddress, CustomerName.valueOf("MMAnuel"));


        // 4. Create a base fully initialized Figure using the FigureBuilder
        baseTestFigure = new FigureBuilder()
                .withCode(FigureCode.valueOf("FIG001"))
                .withDescription(FigureDescription.valueOf("Base Test Figure Description"))
                .withDslCode(DSLCode.valueOf("Base DSL Code Content"))
                .withDslVersion(DSLVersion.valueOf("1.0.0"))
                .withType(FigureType.STATIC)
                .withFigureCategory(testFigureCategory)
                .withKeywords(new HashSet<>(Set.of(Keyword.valueOf("base"), Keyword.valueOf("test"))))
                .designedBy(testDesigner)
                .forPublicUse() // Initially public
                .build();
        // Note: Figure constructor sets status to ACTIVE by default.

        // 5. Generate the expected FigureCategoryDTO for testFigureCategory
        // This ensures our comparison is against what the real mapper produces.
        expectedTestFigureCategoryDTO = realCategoryMapper.toDTO(testFigureCategory);
        expectedTestFigureCategoryDTO2 = realCategoryMapper.toDTO(testFigureCategory2);
    }

    /**
     * To dto null entity returns null.
     */
    @Test
    void toDTO_NullEntity_ReturnsNull() {
        assertNull(figureDTOMapper.toDTO(null));
    }

    /**
     * To dto valid public figure maps correctly.
     */
    @Test
    void toDTO_ValidPublicFigure_MapsCorrectly() {
        // Arrange: baseTestFigure is already a valid public figure

        // Act
        FigureDTO dto = figureDTOMapper.toDTO(baseTestFigure);

        // Assert
        assertNotNull(dto);
        assertEquals(baseTestFigure.identity(), dto.code);
        assertEquals(baseTestFigure.description(), dto.figureDescription);
        assertEquals(baseTestFigure.type(), dto.type);
        assertEquals(baseTestFigure.isActive(), dto.isActive);
        assertEquals(baseTestFigure.isPublic(), dto.isPublic);
        assertEquals(baseTestFigure.keywords(), dto.keywords);
        assertEquals(baseTestFigure.dslCode(), dto.dslCode);
        assertEquals(baseTestFigure.dslVersion(), dto.dslVersion);
        assertEquals(baseTestFigure.designer(), dto.designer);
        assertNull(dto.exclusiveCustomer); // It's public
        assertEquals(baseTestFigure.status(), dto.status);

        assertNotNull(dto.category);
        assertEquals(expectedTestFigureCategoryDTO, dto.category);
    }

    /**
     * To dto figure with different category maps correctly.
     */
    @Test
    void toDTO_FigureWithDifferentCategory_MapsCorrectly() {
        // Arrange
        Figure figureWithDifferentCategory = new FigureBuilder()
                .withCode(FigureCode.valueOf("FIGDIFFCAT"))
                .withDescription(FigureDescription.valueOf("Figure with another category"))
                .withDslCode(DSLCode.valueOf("Diff cat dsl"))
                .withDslVersion(DSLVersion.valueOf("1.0"))
                .withType(FigureType.DYNAMIC)
                .withFigureCategory(testFigureCategory2) // Use the second category
                .withKeywords(new HashSet<>(Set.of(Keyword.valueOf("another_category"))))
                .designedBy(testDesigner)
                .build();

        // Act
        FigureDTO dto = figureDTOMapper.toDTO(figureWithDifferentCategory);

        // Assert
        assertNotNull(dto);
        assertEquals(figureWithDifferentCategory.identity(), dto.code);
        assertNotNull(dto.category, "Category DTO should not be null.");
        assertEquals(expectedTestFigureCategoryDTO2, dto.category, "Category DTO should match the expected DTO for testFigureCategory2.");
    }


    /**
     * To dto valid exclusive figure maps correctly.
     */
    @Test
    void toDTO_ValidExclusiveFigure_MapsCorrectly() {
        // Arrange
        Figure exclusiveFigure = new FigureBuilder()
                .withCode(FigureCode.valueOf("FIGEXCL01"))
                .withDescription(FigureDescription.valueOf("Exclusive Figure Description"))
                .withDslCode(DSLCode.valueOf("Exclusive DSL"))
                .withDslVersion(DSLVersion.valueOf("2.0"))
                .withType(FigureType.DYNAMIC)
                .withFigureCategory(testFigureCategory)
                .withKeywords(new HashSet<>(Set.of(Keyword.valueOf("exclusive"))))
                .designedBy(testDesigner)
                .exclusiveTo(testCustomer) // Make it exclusive
                .build();

        // Act
        FigureDTO dto = figureDTOMapper.toDTO(exclusiveFigure);

        // Assert
        assertNotNull(dto);
        assertEquals(exclusiveFigure.identity(), dto.code);
        assertEquals(exclusiveFigure.description(), dto.figureDescription);
        assertEquals(exclusiveFigure.type(), dto.type);
        assertEquals(exclusiveFigure.isActive(), dto.isActive);
        assertFalse(dto.isPublic, "Figure should be marked as not public.");
        assertEquals(exclusiveFigure.keywords(), dto.keywords);
        assertEquals(exclusiveFigure.dslCode(), dto.dslCode);
        assertEquals(exclusiveFigure.dslVersion(), dto.dslVersion);
        assertEquals(exclusiveFigure.designer(), dto.designer);
        assertEquals(testCustomer, dto.exclusiveCustomer, "Exclusive customer should match.");
        assertEquals(exclusiveFigure.status(), dto.status);

        assertNotNull(dto.category);
        assertEquals(expectedTestFigureCategoryDTO, dto.category);
    }

    /**
     * To dto inactive figure maps status correctly.
     */
    @Test
    void toDTO_InactiveFigure_MapsStatusCorrectly() {
        // Arrange
        Figure inactiveFigure = new FigureBuilder()
                .withCode(FigureCode.valueOf("FIGINACT"))
                .withDescription(FigureDescription.valueOf("Inactive Figure"))
                .withDslCode(DSLCode.valueOf("Inactive DSL"))
                .withDslVersion(DSLVersion.valueOf("1.0"))
                .withType(FigureType.STATIC)
                .withFigureCategory(testFigureCategory)
                .withKeywords(new HashSet<>(Set.of(Keyword.valueOf("inactive"))))
                .designedBy(testDesigner)
                .build();
        inactiveFigure.decommission(); // Make it inactive

        // Act
        FigureDTO dto = figureDTOMapper.toDTO(inactiveFigure);

        // Assert
        assertNotNull(dto);
        assertEquals(FigureStatus.INACTIVE, dto.status);
        assertFalse(dto.isActive);
    }


    /**
     * To dto list null iterable returns empty list.
     */
    @Test
    void toDTOList_NullIterable_ReturnsEmptyList() {
        List<FigureDTO> dtoList = figureDTOMapper.toDTOList(null);
        assertNotNull(dtoList);
        assertTrue(dtoList.isEmpty());
    }

    /**
     * To dto list empty iterable returns empty list.
     */
    @Test
    void toDTOList_EmptyIterable_ReturnsEmptyList() {
        List<FigureDTO> dtoList = figureDTOMapper.toDTOList(new ArrayList<>());
        assertNotNull(dtoList);
        assertTrue(dtoList.isEmpty());
    }

    /**
     * To dto list list of entities maps all correctly.
     */
    @Test
    void toDTOList_ListOfEntities_MapsAllCorrectly() {
        // Arrange
        Figure figure1 = new FigureBuilder()
                .withCode(FigureCode.valueOf("F01"))
                .withDescription(FigureDescription.valueOf("D1"))
                .withType(FigureType.STATIC)
                .withDslCode(DSLCode.valueOf("C1")).withDslVersion(DSLVersion.valueOf("1.0"))
                .withFigureCategory(testFigureCategory) // Must have a category
                .designedBy(testDesigner)
                .withKeywords(Collections.emptySet())
                .build();

        Figure figure2 = new FigureBuilder()
                .withCode(FigureCode.valueOf("F02"))
                .withDescription(FigureDescription.valueOf("D2"))
                .withType(FigureType.DYNAMIC)
                .withDslCode(DSLCode.valueOf("C2")).withDslVersion(DSLVersion.valueOf("1.1"))
                .withFigureCategory(testFigureCategory2) // With a different valid category
                .designedBy(testDesigner)
                .exclusiveTo(testCustomer) // Exclusive
                .withKeywords(new HashSet<>(Set.of(Keyword.valueOf("f2"))))
                .build();
        figure2.deactivate(); // Make it inactive

        List<Figure> entities = List.of(figure1, figure2);

        // Act
        List<FigureDTO> dtoList = figureDTOMapper.toDTOList(entities);

        // Assert
        assertNotNull(dtoList);
        assertEquals(2, dtoList.size());

        // Assertions for DTO from figure1
        FigureDTO dto1 = dtoList.get(0);
        assertNotNull(dto1);
        assertEquals(figure1.identity(), dto1.code);
        assertEquals(figure1.description(), dto1.figureDescription);
        assertNotNull(dto1.category, "DTO1 category should not be null.");
        assertEquals(expectedTestFigureCategoryDTO, dto1.category); // Compare with the DTO of testFigureCategory
        assertTrue(dto1.isPublic);
        assertEquals(FigureStatus.ACTIVE, dto1.status);

        // Assertions for DTO from figure2
        FigureDTO dto2 = dtoList.get(1);
        assertNotNull(dto2);
        assertEquals(figure2.identity(), dto2.code);
        assertEquals(figure2.description(), dto2.figureDescription);
        assertNotNull(dto2.category, "DTO2 category should not be null.");
        assertEquals(expectedTestFigureCategoryDTO2, dto2.category); // Compare with the DTO of testFigureCategory2
        assertFalse(dto2.isPublic);
        assertEquals(testCustomer, dto2.exclusiveCustomer);
        assertEquals(FigureStatus.INACTIVE, dto2.status);
    }

    /**
     * To dto list list with null entity maps non nulls and includes null placeholder.
     */
    @Test
    void toDTOList_ListWithNullEntity_MapsNonNullsAndIncludesNullPlaceholder() {
        // Arrange
        Figure figure1 = new FigureBuilder()
                .withCode(FigureCode.valueOf("F03"))
                .withDescription(FigureDescription.valueOf("D3"))
                .withType(FigureType.STATIC)
                .withDslCode(DSLCode.valueOf("C3")).withDslVersion(DSLVersion.valueOf("1.0"))
                .withFigureCategory(testFigureCategory)
                .designedBy(testDesigner)
                .build();

        List<Figure> entities = new ArrayList<>();
        entities.add(figure1);
        entities.add(null); // Add a null entity

        // Act
        List<FigureDTO> dtoList = figureDTOMapper.toDTOList(entities);

        // Assert
        assertNotNull(dtoList);
        assertEquals(2, dtoList.size());

        FigureDTO dto1 = dtoList.get(0);
        assertNotNull(dto1, "The DTO from figure1 should not be null.");
        assertEquals(figure1.identity(), dto1.code);
        assertNotNull(dto1.category);
        assertEquals(expectedTestFigureCategoryDTO, dto1.category);

        assertNull(dtoList.get(1), "The placeholder for the null entity in the list should be null.");
    }
}