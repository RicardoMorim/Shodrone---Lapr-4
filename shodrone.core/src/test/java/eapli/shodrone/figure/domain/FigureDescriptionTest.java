package eapli.shodrone.figure.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type FigureDescription test.
 */
class FigureDescriptionTest {

    /**
     * Ensure description cannot be null.
     */
    @Test
    void ensureFigureDescriptionCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> new FigureDescription(null));
    }

    /**
     * Ensure description cannot be empty.
     */
    @Test
    void ensureFigureDescriptionCannotBeEmpty() {
        assertThrows(IllegalArgumentException.class, () -> new FigureDescription(""));
    }

    /**
     * Ensure valid description is accepted.
     */
    @Test
    void ensureValidFigureDescriptionIsAccepted() {
        String validDesc = "A valid description";
        FigureDescription description = new FigureDescription(validDesc);
        assertEquals(validDesc, description.getValue());
    }

    /**
     * Ensure value of creates valid description.
     */
    @Test
    void ensureValueOfCreatesValidFigureDescription() {
        String validDesc = "Another valid description";
        FigureDescription description = FigureDescription.valueOf(validDesc);
        assertEquals(validDesc, description.getValue());
    }

    /**
     * Test to string.
     */
    @Test
    void testToString() {
        String validDesc = "Test toString";
        FigureDescription description = new FigureDescription(validDesc);
        assertEquals(validDesc, description.toString());
    }

    /**
     * Test equals and hash code.
     */
    @Test
    void testEqualsAndHashCode() {
        FigureDescription desc1 = new FigureDescription("Identical");
        FigureDescription desc2 = new FigureDescription("Identical");
        FigureDescription desc3 = new FigureDescription("Different");

        assertEquals(desc1, desc2);
        assertNotEquals(desc1, desc3);
        assertEquals(desc1.hashCode(), desc2.hashCode());
        assertNotEquals(desc1.hashCode(), desc3.hashCode());

        assertNotEquals(desc1, null);
        assertNotEquals(desc1, new Object());
    }

    /**
     * Test equals with same instance.
     */
    @Test
    void testEqualsWithSameInstance() {
        FigureDescription desc1 = new FigureDescription("Identical");
        assertEquals(desc1, desc1);
    }

    /**
     * Test compare to.
     */
    @Test
    void testCompareTo() {
        FigureDescription desc1 = new FigureDescription("Apple");
        FigureDescription desc2 = new FigureDescription("Banana");
        FigureDescription desc3 = new FigureDescription("Apple");

        assertTrue(desc1.compareTo(desc2) < 0);
        assertTrue(desc2.compareTo(desc1) > 0);
        assertEquals(0, desc1.compareTo(desc3));
    }

}