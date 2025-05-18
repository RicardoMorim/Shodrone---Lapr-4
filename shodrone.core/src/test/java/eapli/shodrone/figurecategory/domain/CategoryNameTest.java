package eapli.shodrone.figurecategory.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CategoryNameTest {

    @Test
    void valueOf_validName_shouldCreateInstance() {
        String validName = "ValidName";
        CategoryName name = CategoryName.valueOf(validName);
        assertNotNull(name);
        assertEquals(validName, name.toString());
    }

    @Test
    void valueOf_nameWithSpaces_shouldCreateInstance() {
        String nameWithSpaces = "Valid Name With Spaces";
        CategoryName name = CategoryName.valueOf(nameWithSpaces);
        assertNotNull(name);
        assertEquals(nameWithSpaces, name.toString());
    }

    @Test
    void valueOf_nameWithNumbersAndSpecialChars_shouldCreateInstance() {
        String nameWithNumbers = "ValidName123!@#";
        CategoryName name = CategoryName.valueOf(nameWithNumbers);
        assertNotNull(name);
        assertEquals(nameWithNumbers, name.toString());
    }

    @Test
    void valueOf_nullName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryName.valueOf(null));
    }

    @Test
    void valueOf_emptyName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryName.valueOf(""));
    }

    @Test
    void valueOf_blankName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryName.valueOf("   "));
    }

    @Test
    void valueOf_nameTooLong_shouldThrowIllegalArgumentException() {
        String longName = "a".repeat(51); // Max length is 50
        assertThrows(IllegalArgumentException.class, () -> CategoryName.valueOf(longName));
    }

    @Test
    void valueOf_nameMaxLength_shouldCreateInstance() {
        String maxLengthName = "a".repeat(50);
        CategoryName name = CategoryName.valueOf(maxLengthName);
        assertNotNull(name);
        assertEquals(maxLengthName, name.toString());
    }

    @Test
    void equals_sameInstance_shouldReturnTrue() {
        CategoryName name1 = CategoryName.valueOf("TestName");
        assertEquals(name1, name1);
    }

    @Test
    void equals_sameValue_shouldReturnTrue() {
        CategoryName name1 = CategoryName.valueOf("TestName");
        CategoryName name2 = CategoryName.valueOf("TestName");
        assertEquals(name1, name2);
    }

    @Test
    void equals_differentValue_shouldReturnFalse() {
        CategoryName name1 = CategoryName.valueOf("Name1");
        CategoryName name2 = CategoryName.valueOf("Name2");
        assertNotEquals(name1, name2);
    }

    @Test
    void equals_differentCase_shouldReturnTrue() {
        CategoryName name1 = CategoryName.valueOf("TestName");
        CategoryName name2 = CategoryName.valueOf("testname");
        assertEquals(name1, name2);
    }

    @Test
    void equals_nullObject_shouldReturnFalse() {
        CategoryName name1 = CategoryName.valueOf("TestName");
        assertNotEquals(null, name1);
    }

    @Test
    void equals_differentClass_shouldReturnFalse() {
        CategoryName name1 = CategoryName.valueOf("TestName");
        assertNotEquals("TestName", name1);
    }

    @Test
    void hashCode_sameValue_shouldBeEqual() {
        CategoryName name1 = CategoryName.valueOf("TestName");
        CategoryName name2 = CategoryName.valueOf("TestName");
        assertEquals(name1.hashCode(), name2.hashCode());
    }

    @Test
    void hashCode_differentValue_shouldBeDifferent() {
        // Note: Hash collisions are possible, but unlikely for simple strings here.
        CategoryName name1 = CategoryName.valueOf("Name1");
        CategoryName name2 = CategoryName.valueOf("Name2");
        assertNotEquals(name1.hashCode(), name2.hashCode());
    }

    @Test
    void toString_shouldReturnCorrectString() {
        String nameStr = "MyCategoryName";
        CategoryName name = CategoryName.valueOf(nameStr);
        assertEquals(nameStr, name.toString());
    }

}
