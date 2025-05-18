package eapli.shodrone.figurecategory.domain;

import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Figure category dto test.
 */
class FigureCategoryDTOTest {

    private final String code = "CAT001";
    private final String name = "Category 1";
    private final String description = "Description for category 1";
    private final String status = "ACTIVE";
    private final String creationDate = "2023-01-01 10:00:00";
    private final String statusAlterationDate = "2023-01-02 11:00:00";

    /**
     * Constructor and getters should work correctly.
     */
    @Test
    void constructor_andGetters_shouldWorkCorrectly() {
        FigureCategoryDTO dto = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);

        assertEquals(code, dto.getCode());
        assertEquals(name, dto.getName());
        assertEquals(description, dto.getDescription());
        assertEquals(status, dto.getStatus());
        assertEquals(creationDate, dto.getCreationDate());
        assertEquals(statusAlterationDate, dto.getStatusAlterationDate());
    }

    /**
     * Equals same instance should return true.
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        assertEquals(dto1, dto1);
    }

    /**
     * Equals different instances same values should return true.
     */
    @Test
    void equals_differentInstancesSameValues_shouldReturnTrue() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        FigureCategoryDTO dto2 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        assertEquals(dto1, dto2);
    }

    /**
     * Equals different code should return false.
     */
    @Test
    void equals_differentCode_shouldReturnFalse() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        FigureCategoryDTO dto2 = new FigureCategoryDTO("DIFF", name, description, status, creationDate, statusAlterationDate);
        assertNotEquals(dto1, dto2);
    }

    /**
     * Equals different name should return false.
     */
    @Test
    void equals_differentName_shouldReturnFalse() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        FigureCategoryDTO dto2 = new FigureCategoryDTO(code, "Diff Name", description, status, creationDate, statusAlterationDate);
        assertNotEquals(dto1, dto2);
    }

    /**
     * Equals different description should return false.
     */
    @Test
    void equals_differentDescription_shouldReturnFalse() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        FigureCategoryDTO dto2 = new FigureCategoryDTO(code, name, "Diff Desc", status, creationDate, statusAlterationDate);
        assertNotEquals(dto1, dto2);
    }

    /**
     * Equals different status should return false.
     */
    @Test
    void equals_differentStatus_shouldReturnFalse() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        FigureCategoryDTO dto2 = new FigureCategoryDTO(code, name, description, "INACTIVE", creationDate, statusAlterationDate);
        assertNotEquals(dto1, dto2);
    }

    /**
     * Equals different creation date should return false.
     */
    @Test
    void equals_differentCreationDate_shouldReturnFalse() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        FigureCategoryDTO dto2 = new FigureCategoryDTO(code, name, description, status, "2024-01-01 10:00:00", statusAlterationDate);
        assertNotEquals(dto1, dto2);
    }

    /**
     * Equals different status alteration date should return false.
     */
    @Test
    void equals_differentStatusAlterationDate_shouldReturnFalse() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        FigureCategoryDTO dto2 = new FigureCategoryDTO(code, name, description, status, creationDate, "2024-01-02 11:00:00");
        assertNotEquals(dto1, dto2);
    }

    /**
     * Equals one field null should return false.
     */
    @Test
    void equals_oneFieldNull_shouldReturnFalse() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        FigureCategoryDTO dto2 = new FigureCategoryDTO(null, name, description, status, creationDate, statusAlterationDate);
        assertNotEquals(dto1, dto2);

        FigureCategoryDTO dto3 = new FigureCategoryDTO(code, null, description, status, creationDate, statusAlterationDate);
        assertNotEquals(dto1, dto3);
    }

    /**
     * Equals all fields null should be equal.
     */
    @Test
    void equals_allFieldsNull_shouldBeEqual() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(null, null, null, null, null, null);
        FigureCategoryDTO dto2 = new FigureCategoryDTO(null, null, null, null, null, null);
        assertEquals(dto1, dto2);
    }

    /**
     * Equals null object should return false.
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        assertNotEquals(null, dto1);
    }

    /**
     * Equals different class should return false.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        assertNotEquals("A String", dto1);
    }

    /**
     * Hash code consistent for same object.
     */
    @Test
    void hashCode_consistentForSameObject() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        assertEquals(dto1.hashCode(), dto1.hashCode());
    }

    /**
     * Hash code equal objects should have equal hash codes.
     */
    @Test
    void hashCode_equalObjects_shouldHaveEqualHashCodes() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        FigureCategoryDTO dto2 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        assertEquals(dto1.hashCode(), dto2.hashCode());
    }

    /**
     * Hash code different objects should likely have different hash codes.
     */
    @Test
    void hashCode_differentObjects_shouldLikelyHaveDifferentHashCodes() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        FigureCategoryDTO dto2 = new FigureCategoryDTO("DIFF", name, description, status, creationDate, statusAlterationDate);
        assertNotEquals(dto1.hashCode(), dto2.hashCode());
    }

    /**
     * Hash code all fields null should be consistent.
     */
    @Test
    void hashCode_allFieldsNull_shouldBeConsistent() {
        FigureCategoryDTO dto1 = new FigureCategoryDTO(null, null, null, null, null, null);
        FigureCategoryDTO dto2 = new FigureCategoryDTO(null, null, null, null, null, null);
        assertEquals(dto1.hashCode(), dto2.hashCode());
    }

    /**
     * To string should contain fields.
     */
    @Test
    void toString_shouldContainFields() {
        FigureCategoryDTO dto = new FigureCategoryDTO(code, name, description, status, creationDate, statusAlterationDate);
        String str = dto.toString();
        assertTrue(str.contains(code));
        assertTrue(str.contains(name));
        assertTrue(str.contains(description));
        assertTrue(str.contains(status));
        // Note: The default toString in the DTO doesn't include dates, so we don't check them here.
        // If it did, we would add: 
        // assertTrue(str.contains(creationDate));
        // assertTrue(str.contains(statusAlterationDate));
    }
}
