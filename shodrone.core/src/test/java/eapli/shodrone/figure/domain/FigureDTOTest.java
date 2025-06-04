package eapli.shodrone.figure.domain;

import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Figure dto test.
 */
class FigureDTOTest {

    private FigureCode code;
    private FigureDescription description;
    private FigureType type;
    private Set<Keyword> keywords;
    private FigureCategoryDTO categoryDTO;
    private DSLCode dslCode;
    private DSLVersion dslVersion;
    private ShodroneUser designer;
    private Customer exclusiveCustomer;
    private FigureStatus status;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        code = FigureCode.valueOf("FIG001");
        description = FigureDescription.valueOf("Test Figure");
        type = FigureType.STATIC;
        keywords = new HashSet<>();
        keywords.add(Keyword.valueOf("test"));
        keywords.add(Keyword.valueOf("figure"));
        categoryDTO = Mockito.mock(FigureCategoryDTO.class); // Basic mock
        dslCode = DSLCode.valueOf("dsl_code_content");
        dslVersion = DSLVersion.valueOf("1.0");
        designer = Mockito.mock(ShodroneUser.class); // Basic mock
        exclusiveCustomer = Mockito.mock(Customer.class); // Basic mock
        status = FigureStatus.ACTIVE;
    }

    private FigureDTO createFigureDTO(boolean isPublic, boolean isActive) {
        return new FigureDTO(
                code, description, type, isActive, isPublic,
                keywords, categoryDTO, dslCode, dslVersion,
                designer, isPublic ? null : exclusiveCustomer, status
        );
    }

    /**
     * Test constructor and fields public active.
     */
    @Test
    void testConstructorAndFields_PublicActive() {
        FigureDTO dto = new FigureDTO(code, description, type, true, true, keywords, categoryDTO, dslCode, dslVersion, designer, null, FigureStatus.ACTIVE);

        assertEquals(code, dto.code);
        assertEquals(description, dto.figureDescription);
        assertEquals(type, dto.type);
        assertTrue(dto.isActive);
        assertTrue(dto.isPublic);
        assertEquals(keywords, dto.keywords);
        assertEquals(categoryDTO, dto.category);
        assertEquals(dslCode, dto.dslCode);
        assertEquals(dslVersion, dto.dslVersion);
        assertEquals(designer, dto.designer);
        assertNull(dto.exclusiveCustomer);
        assertEquals(FigureStatus.ACTIVE, dto.status);
    }

    /**
     * Test constructor and fields exclusive inactive.
     */
    @Test
    void testConstructorAndFields_ExclusiveInactive() {
        FigureDTO dto = new FigureDTO(code, description, type, false, false, keywords, categoryDTO, dslCode, dslVersion, designer, exclusiveCustomer, FigureStatus.INACTIVE);

        assertEquals(code, dto.code);
        assertEquals(description, dto.figureDescription);
        assertEquals(type, dto.type);
        assertFalse(dto.isActive);
        assertFalse(dto.isPublic);
        assertEquals(keywords, dto.keywords);
        assertEquals(categoryDTO, dto.category);
        assertEquals(dslCode, dto.dslCode);
        assertEquals(dslVersion, dto.dslVersion);
        assertEquals(designer, dto.designer);
        assertEquals(exclusiveCustomer, dto.exclusiveCustomer);
        assertEquals(FigureStatus.INACTIVE, dto.status);
    }

    /**
     * Test equals and hash code same values.
     */
    @Test
    void testEqualsAndHashCode_SameValues() {
        FigureDTO dto1 = new FigureDTO(code, description, type, true, true, keywords, categoryDTO, dslCode, dslVersion, designer, null, FigureStatus.ACTIVE);
        FigureDTO dto2 = new FigureDTO(code, description, type, true, true, keywords, categoryDTO, dslCode, dslVersion, designer, null, FigureStatus.ACTIVE);

        assertEquals(dto1, dto2);
        assertEquals(dto1.hashCode(), dto2.hashCode());
    }

    /**
     * Test equals same instance.
     */
    @Test
    void testEquals_SameInstance() {
        FigureDTO dto1 = new FigureDTO(code, description, type, true, true, keywords, categoryDTO, dslCode, dslVersion, designer, null, FigureStatus.ACTIVE);
        assertEquals(dto1, dto1);
    }


    /**
     * Test equals and hash code different values.
     */
    @Test
    void testEqualsAndHashCode_DifferentValues() {
        FigureDTO dto1 = new FigureDTO(code, description, type, true, true, keywords, categoryDTO, dslCode, dslVersion, designer, null, FigureStatus.ACTIVE);
        FigureDTO dto2 = new FigureDTO(FigureCode.valueOf("FIG002"), description, type, true, true, keywords, categoryDTO, dslCode, dslVersion, designer, null, FigureStatus.ACTIVE);
        FigureDTO dto3 = new FigureDTO(code, FigureDescription.valueOf("Diff Desc"), type, true, true, keywords, categoryDTO, dslCode, dslVersion, designer, null, FigureStatus.ACTIVE);
        FigureDTO dto4 = new FigureDTO(code, description, FigureType.DYNAMIC, true, true, keywords, categoryDTO, dslCode, dslVersion, designer, null, FigureStatus.ACTIVE);
        FigureDTO dto5 = new FigureDTO(code, description, type, false, true, keywords, categoryDTO, dslCode, dslVersion, designer, null, FigureStatus.ACTIVE);
        FigureDTO dto6 = new FigureDTO(code, description, type, true, false, keywords, categoryDTO, dslCode, dslVersion, designer, exclusiveCustomer, FigureStatus.ACTIVE);
        Set<Keyword> otherKeywords = new HashSet<>();
        otherKeywords.add(Keyword.valueOf("other"));
        FigureDTO dto7 = new FigureDTO(code, description, type, true, true, otherKeywords, categoryDTO, dslCode, dslVersion, designer, null, FigureStatus.ACTIVE);
        // ... and so on for other fields (category, dslCode, dslVersion, designer, status)

        assertNotEquals(dto1, dto2);
        assertNotEquals(dto1.hashCode(), dto2.hashCode()); // Hash codes might collide but unlikely for single field change
        assertNotEquals(dto1, dto3);
        assertNotEquals(dto1, dto4);
        assertNotEquals(dto1, dto5);
        assertNotEquals(dto1, dto6);
        assertNotEquals(dto1, dto7);
    }

    /**
     * Test equals null and different type.
     */
    @Test
    void testEquals_NullAndDifferentType() {
        FigureDTO dto1 = new FigureDTO(code, description, type, true, true, keywords, categoryDTO, dslCode, dslVersion, designer, null, FigureStatus.ACTIVE);

        assertNotEquals(dto1, null);
        assertNotEquals(dto1, new Object());
    }

    /**
     * Test to string.
     */
    @Test
    void testToString() {
        FigureDTO dto = new FigureDTO(code, description, type, true, true, keywords, categoryDTO, dslCode, dslVersion, designer, null, FigureStatus.ACTIVE);
        String str = dto.toString();
        assertTrue(str.contains("Code: FIG001"));
        assertTrue(str.contains("Desc: Test Figure"));
        assertTrue(str.contains("Type: STATIC"));
        assertTrue(str.contains("Active: true"));
        assertTrue(str.contains("Public: true"));
        assertTrue(str.contains("Keywords: " + keywords.toString()));
        assertTrue(str.contains("Category: " + categoryDTO.toString())); 
    }
}