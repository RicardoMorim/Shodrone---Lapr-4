package eapli.shodrone.figure.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The type Figure status test.
 */
class FigureStatusTest {

    /**
     * Test enum values.
     */
    @Test
    void testEnumValues() {
        FigureStatus[] statuses = FigureStatus.values();
        assertEquals(2, statuses.length);
        assertTrue(containsStatus(statuses, "ACTIVE"));
        assertTrue(containsStatus(statuses, "INACTIVE"));
    }

    private boolean containsStatus(FigureStatus[] statuses, String name) {
        for (FigureStatus status : statuses) {
            if (status.name().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Test value of.
     */
    @Test
    void testValueOf() {
        assertEquals(FigureStatus.ACTIVE, FigureStatus.valueOf("ACTIVE"));
        assertEquals(FigureStatus.INACTIVE, FigureStatus.valueOf("INACTIVE"));
    }

    /**
     * Test to string.
     */
    @Test
    void testToString() {
        assertEquals("Active", FigureStatus.ACTIVE.toString());
        assertEquals("Inactive", FigureStatus.INACTIVE.toString());
    }

    /**
     * Test get status.
     */
    @Test
    void testGetStatus() {
        assertEquals("Active", FigureStatus.ACTIVE.getStatus());
        assertEquals("Inactive", FigureStatus.INACTIVE.getStatus());
    }
}