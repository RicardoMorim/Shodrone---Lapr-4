import eapli.shodrone.figure.domain.Description;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Description test.
 */
class DescriptionTest {

    /**
     * Ensure description cannot be null.
     */
    @Test
    void ensureDescriptionCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> new Description(null));
    }

    /**
     * Ensure description cannot be empty.
     */
    @Test
    void ensureDescriptionCannotBeEmpty() {
        assertThrows(IllegalArgumentException.class, () -> new Description(""));
    }

    /**
     * Ensure valid description is accepted.
     */
    @Test
    void ensureValidDescriptionIsAccepted() {
        String validDesc = "A valid description";
        Description description = new Description(validDesc);
        assertEquals(validDesc, description.getValue());
    }

    /**
     * Ensure value of creates valid description.
     */
    @Test
    void ensureValueOfCreatesValidDescription() {
        String validDesc = "Another valid description";
        Description description = Description.valueOf(validDesc);
        assertEquals(validDesc, description.getValue());
    }

    /**
     * Test to string.
     */
    @Test
    void testToString() {
        String validDesc = "Test toString";
        Description description = new Description(validDesc);
        assertEquals(validDesc, description.toString());
    }

    /**
     * Test equals and hash code.
     */
    @Test
    void testEqualsAndHashCode() {
        Description desc1 = new Description("Identical");
        Description desc2 = new Description("Identical");
        Description desc3 = new Description("Different");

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
        Description desc1 = new Description("Identical");
        assertEquals(desc1, desc1);
    }

    /**
     * Test compare to.
     */
    @Test
    void testCompareTo() {
        Description desc1 = new Description("Apple");
        Description desc2 = new Description("Banana");
        Description desc3 = new Description("Apple");

        assertTrue(desc1.compareTo(desc2) < 0);
        assertTrue(desc2.compareTo(desc1) > 0);
        assertEquals(0, desc1.compareTo(desc3));
    }

}