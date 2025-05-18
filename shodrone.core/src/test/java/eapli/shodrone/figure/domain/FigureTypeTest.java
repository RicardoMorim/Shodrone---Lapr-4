package eapli.shodrone.figure.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The type Figure type test.
 */
class FigureTypeTest {

    /**
     * Test enum values.
     */
    @Test
    void testEnumValues() {
        FigureType[] types = FigureType.values();
        assertEquals(2, types.length);
        assertTrue(containsType(types, "DYNAMIC"));
        assertTrue(containsType(types, "STATIC"));
    }

    private boolean containsType(FigureType[] types, String name) {
        for (FigureType type : types) {
            if (type.name().equals(name)) {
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
        assertEquals(FigureType.DYNAMIC, FigureType.valueOf("DYNAMIC"));
        assertEquals(FigureType.STATIC, FigureType.valueOf("STATIC"));
    }

    /**
     * Test to string.
     */
    @Test
    void testToString() {
        // Default Enum.toString() returns the enum constant name
        assertEquals("DYNAMIC", FigureType.DYNAMIC.toString());
        assertEquals("STATIC", FigureType.STATIC.toString());
    }
}