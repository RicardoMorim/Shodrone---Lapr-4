package eapli.shodrone.figurecategory.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Category name test.
 */
class CategoryNameTest {

    /**
     * Value of valid name should create instance.
     */
    @Test
    void valueOf_validName_shouldCreateInstance() {
        String validName = "ValidName";
        CategoryName name = CategoryName.valueOf(validName);
        assertNotNull(name);
        assertEquals(validName, name.toString());
    }

    /**
     * Value of name with spaces should create instance.
     */
    @Test
    void valueOf_nameWithSpaces_shouldCreateInstance() {
        String nameWithSpaces = "Valid Name With Spaces";
        CategoryName name = CategoryName.valueOf(nameWithSpaces);
        assertNotNull(name);
        assertEquals(nameWithSpaces, name.toString());
    }

    /**
     * Value of name with numbers and special chars should create instance.
     */
    @Test
    void valueOf_nameWithNumbersAndSpecialChars_shouldCreateInstance() {
        String nameWithNumbers = "ValidName123!@#";
        CategoryName name = CategoryName.valueOf(nameWithNumbers);
        assertNotNull(name);
        assertEquals(nameWithNumbers, name.toString());
    }

    /**
     * Value of null name should throw illegal argument exception.
     */
    @Test
    void valueOf_nullName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryName.valueOf(null));
    }

    /**
     * Value of empty name should throw illegal argument exception.
     */
    @Test
    void valueOf_emptyName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryName.valueOf(""));
    }

    /**
     * Value of blank name should throw illegal argument exception.
     */
    @Test
    void valueOf_blankName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryName.valueOf("   "));
    }

    /**
     * Value of name too long should throw illegal argument exception.
     */
    @Test
    void valueOf_nameTooLong_shouldThrowIllegalArgumentException() {
        String longName = "a".repeat(51); // Max length is 50
        assertThrows(IllegalArgumentException.class, () -> CategoryName.valueOf(longName));
    }

    /**
     * Value of name max length should create instance.
     */
    @Test
    void valueOf_nameMaxLength_shouldCreateInstance() {
        String maxLengthName = "a".repeat(50);
        CategoryName name = CategoryName.valueOf(maxLengthName);
        assertNotNull(name);
        assertEquals(maxLengthName, name.toString());
    }

    /**
     * Equals same instance should return true.
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        CategoryName name1 = CategoryName.valueOf("TestName");
        assertEquals(name1, name1);
    }

    /**
     * Equals same value should return true.
     */
    @Test
    void equals_sameValue_shouldReturnTrue() {
        CategoryName name1 = CategoryName.valueOf("TestName");
        CategoryName name2 = CategoryName.valueOf("TestName");
        assertEquals(name1, name2);
    }

    /**
     * Equals different value should return false.
     */
    @Test
    void equals_differentValue_shouldReturnFalse() {
        CategoryName name1 = CategoryName.valueOf("Name1");
        CategoryName name2 = CategoryName.valueOf("Name2");
        assertNotEquals(name1, name2);
    }

    /**
     * Equals different case should return true.
     */
    @Test
    void equals_differentCase_shouldReturnTrue() {
        CategoryName name1 = CategoryName.valueOf("TestName");
        CategoryName name2 = CategoryName.valueOf("testname");
        assertEquals(name1, name2);
    }

    /**
     * Equals null object should return false.
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        CategoryName name1 = CategoryName.valueOf("TestName");
        assertNotEquals(null, name1);
    }

    /**
     * Equals different class should return false.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        CategoryName name1 = CategoryName.valueOf("TestName");
        assertNotEquals("TestName", name1);
    }

    /**
     * Hash code same value should be equal.
     */
    @Test
    void hashCode_sameValue_shouldBeEqual() {
        CategoryName name1 = CategoryName.valueOf("TestName");
        CategoryName name2 = CategoryName.valueOf("TestName");
        assertEquals(name1.hashCode(), name2.hashCode());
    }

    /**
     * Hash code different value should be different.
     */
    @Test
    void hashCode_differentValue_shouldBeDifferent() {
        // Note: Hash collisions are possible, but unlikely for simple strings here.
        CategoryName name1 = CategoryName.valueOf("Name1");
        CategoryName name2 = CategoryName.valueOf("Name2");
        assertNotEquals(name1.hashCode(), name2.hashCode());
    }

    /**
     * To string should return correct string.
     */
    @Test
    void toString_shouldReturnCorrectString() {
        String nameStr = "MyCategoryName";
        CategoryName name = CategoryName.valueOf(nameStr);
        assertEquals(nameStr, name.toString());
    }

}
