package eapli.shodrone.figurecategory.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CategoryStatusTest {

    @Test
    void testEnumValues() {
        assertEquals(2, CategoryStatus.values().length);
        assertNotNull(CategoryStatus.valueOf("ACTIVE"));
        assertNotNull(CategoryStatus.valueOf("INACTIVE"));
    }

    @Test
    void toString_shouldReturnCorrectRepresentation() {
        assertEquals("ACTIVE", CategoryStatus.ACTIVE.toString());
        assertEquals("INACTIVE", CategoryStatus.INACTIVE.toString());
    }
}
