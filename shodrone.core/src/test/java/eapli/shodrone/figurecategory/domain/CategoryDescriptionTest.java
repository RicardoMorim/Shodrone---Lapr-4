package eapli.shodrone.figurecategory.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Category description test.
 */
class CategoryDescriptionTest {

    /**
     * Value of valid description should create instance.
     */
    @Test
    void valueOf_validDescription_shouldCreateInstance() {
        String validDesc = "This is a valid description.";
        CategoryDescription description = CategoryDescription.valueOf(validDesc);
        assertNotNull(description);
        assertEquals(validDesc, description.toString());
    }

    /**
     * Value of empty description should create instance.
     */
    @Test
    void valueOf_emptyDescription_shouldCreateInstance() {
        String emptyDesc = "";
        CategoryDescription description = CategoryDescription.valueOf(emptyDesc);
        assertNotNull(description);
        assertEquals(emptyDesc, description.toString());
    }

    /**
     * Value of null description should create instance.
     */
    @Test
    void valueOf_nullDescription_shouldCreateInstance() {
        CategoryDescription description = CategoryDescription.valueOf(null);
        assertNotNull(description);
        assertNull(description.toString());
    }

    /**
     * Value of description too long should throw illegal argument exception.
     */
    @Test
    void valueOf_descriptionTooLong_shouldThrowIllegalArgumentException() {
        String longDesc = "a".repeat(256); // Max length is 255
        assertThrows(IllegalArgumentException.class, () -> CategoryDescription.valueOf(longDesc));
    }

    /**
     * Value of description max length should create instance.
     */
    @Test
    void valueOf_descriptionMaxLength_shouldCreateInstance() {
        String maxLengthDesc = "a".repeat(255);
        CategoryDescription description = CategoryDescription.valueOf(maxLengthDesc);
        assertNotNull(description);
        assertEquals(maxLengthDesc, description.toString());
    }

    /**
     * Equals same instance should return true.
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        CategoryDescription desc1 = CategoryDescription.valueOf("Test");
        assertEquals(desc1, desc1);
    }

    /**
     * Equals same value should return true.
     */
    @Test
    void equals_sameValue_shouldReturnTrue() {
        CategoryDescription desc1 = CategoryDescription.valueOf("Test");
        CategoryDescription desc2 = CategoryDescription.valueOf("Test");
        assertEquals(desc1, desc2);
    }

    /**
     * Equals different value should return false.
     */
    @Test
    void equals_differentValue_shouldReturnFalse() {
        CategoryDescription desc1 = CategoryDescription.valueOf("Test1");
        CategoryDescription desc2 = CategoryDescription.valueOf("Test2");
        assertNotEquals(desc1, desc2);
    }

    /**
     * Equals null object should return false.
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        CategoryDescription desc1 = CategoryDescription.valueOf("Test");
        assertNotEquals(null, desc1);
    }

    /**
     * Equals different class should return false.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        CategoryDescription desc1 = CategoryDescription.valueOf("Test");
        assertNotEquals("Test", desc1);
    }

    /**
     * Equals one null description other not null should return false.
     */
    @Test
    void equals_oneNullDescriptionOtherNotNull_shouldReturnFalse() {
        CategoryDescription desc1 = CategoryDescription.valueOf(null);
        CategoryDescription desc2 = CategoryDescription.valueOf("Test");
        assertNotEquals(desc1, desc2);
    }

    /**
     * Equals both null description should return true.
     */
    @Test
    void equals_bothNullDescription_shouldReturnTrue() {
        CategoryDescription desc1 = CategoryDescription.valueOf(null);
        CategoryDescription desc2 = CategoryDescription.valueOf(null);
        assertEquals(desc1, desc2);
    }


    /**
     * Hash code same value should be equal.
     */
    @Test
    void hashCode_sameValue_shouldBeEqual() {
        CategoryDescription desc1 = CategoryDescription.valueOf("Test");
        CategoryDescription desc2 = CategoryDescription.valueOf("Test");
        assertEquals(desc1.hashCode(), desc2.hashCode());
    }

    /**
     * Hash code different value should be different.
     */
    @Test
    void hashCode_differentValue_shouldBeDifferent() {
        // Note: Hash collisions are possible, but unlikely for simple strings here.
        CategoryDescription desc1 = CategoryDescription.valueOf("Test1");
        CategoryDescription desc2 = CategoryDescription.valueOf("Test2");
        assertNotEquals(desc1.hashCode(), desc2.hashCode());
    }

    /**
     * Hash code null description should be consistent.
     */
    @Test
    void hashCode_nullDescription_shouldBeConsistent() {
        CategoryDescription desc1 = CategoryDescription.valueOf(null);
        CategoryDescription desc2 = CategoryDescription.valueOf(null);
        assertEquals(desc1.hashCode(), desc2.hashCode());
    }


    /**
     * To string should return correct string.
     */
    @Test
    void toString_shouldReturnCorrectString() {
        String descStr = "A description";
        CategoryDescription description = CategoryDescription.valueOf(descStr);
        assertEquals(descStr, description.toString());

        CategoryDescription nullDescription = CategoryDescription.valueOf(null);
        assertNull(nullDescription.toString());
    }
}
