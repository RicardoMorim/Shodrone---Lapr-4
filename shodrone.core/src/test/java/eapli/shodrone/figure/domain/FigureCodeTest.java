package eapli.shodrone.figure.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Figure code test.
 */
class FigureCodeTest {

    /**
     * Ensure figure code cannot be null.
     */
    @Test
    void ensureFigureCodeCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> FigureCode.valueOf(null));
    }

    /**
     * Ensure figure code cannot be blank.
     */
    @Test
    void ensureFigureCodeCannotBeBlank() {
        assertThrows(IllegalArgumentException.class, () -> FigureCode.valueOf(""));
        assertThrows(IllegalArgumentException.class, () -> FigureCode.valueOf("  "));
    }

    /**
     * Ensure figure code contains valid characters.
     */
    @Test
    void ensureFigureCodeContainsValidCharacters() {
        String validCode = "FC-123_abc";
        FigureCode figureCode = FigureCode.valueOf(validCode);
        assertEquals(validCode, figureCode.code());
    }

    /**
     * Ensure figure code rejects invalid characters.
     */
    @Test
    void ensureFigureCodeRejectsInvalidCharacters() {
        assertThrows(IllegalArgumentException.class, () -> FigureCode.valueOf("FC!123")); // Contains '!'
        assertThrows(IllegalArgumentException.class, () -> FigureCode.valueOf("FC 123")); // Contains space
    }

    /**
     * Test to string.
     */
    @Test
    void testToString() {
        String validCode = "FIG_CODE_001";
        FigureCode figureCode = FigureCode.valueOf(validCode);
        assertEquals(validCode, figureCode.toString());
    }

    /**
     * Test equals and hash code.
     */
    @Test
    void testEqualsAndHashCode() {
        FigureCode code1 = FigureCode.valueOf("CODE_A");
        FigureCode code2 = FigureCode.valueOf("CODE_A");
        FigureCode code3 = FigureCode.valueOf("CODE_B");

        assertEquals(code1, code2);
        assertNotEquals(code1, code3);
        assertEquals(code1.hashCode(), code2.hashCode());
        assertNotEquals(code1.hashCode(), code3.hashCode());

        assertNotEquals(code1, null);
        assertNotEquals(code1, new Object());
    }

    /**
     * Test equals with same instance.
     */
    @Test
    void testEqualsWithSameInstance() {
        FigureCode code1 = FigureCode.valueOf("CODE_A");
        assertEquals(code1, code1);
    }

    /**
     * Test compare to.
     */
    @Test
    void testCompareTo() {
        FigureCode code1 = FigureCode.valueOf("ALPHA");
        FigureCode code2 = FigureCode.valueOf("BETA");
        FigureCode code3 = FigureCode.valueOf("ALPHA");

        assertTrue(code1.compareTo(code2) < 0);
        assertTrue(code2.compareTo(code1) > 0);
        assertEquals(0, code1.compareTo(code3));
    }


}