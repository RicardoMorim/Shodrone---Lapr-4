package eapli.shodrone.figurecategory.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * The type Category status test.
 */
class CategoryStatusTest {

    /**
     * Test enum values.
     */
    @Test
    void testEnumValues() {
        assertEquals(2, CategoryStatus.values().length);
        assertNotNull(CategoryStatus.valueOf("ACTIVE"));
        assertNotNull(CategoryStatus.valueOf("INACTIVE"));
    }

    /**
     * To string should return correct representation.
     */
    @Test
    void toString_shouldReturnCorrectRepresentation() {
        assertEquals("ACTIVE", CategoryStatus.ACTIVE.toString());
        assertEquals("INACTIVE", CategoryStatus.INACTIVE.toString());
    }
}
