package eapli.shodrone.figure.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Dsl version test.
 */
class DSLVersionTest {

    /**
     * Ensure dsl version cannot be null.
     */
    @Test
    void ensureDslVersionCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersion.valueOf(null));
    }

    /**
     * Ensure dsl version cannot be blank.
     */
    @Test
    void ensureDslVersionCannotBeBlank() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersion.valueOf(""));
        assertThrows(IllegalArgumentException.class, () -> DSLVersion.valueOf(" "));
    }

    /**
     * Ensure dsl version invalid formats.
     */
    @Test
    void ensureDslVersionInvalidFormats() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersion.valueOf("a.b.c"));
        assertThrows(IllegalArgumentException.class, () -> DSLVersion.valueOf("1..2"));
        assertThrows(IllegalArgumentException.class, () -> DSLVersion.valueOf(".1"));
        assertThrows(IllegalArgumentException.class, () -> DSLVersion.valueOf("1."));
        assertThrows(IllegalArgumentException.class, () -> DSLVersion.valueOf("1.2."));
        assertThrows(IllegalArgumentException.class, () -> DSLVersion.valueOf("1.2.3.beta"));
    }

    /**
     * Ensure valid dsl version formats are accepted.
     */
    @Test
    void ensureValidDslVersionFormatsAreAccepted() {
        assertEquals("1", DSLVersion.valueOf("1").version());
        assertEquals("1.0", DSLVersion.valueOf("1.0").version());
        assertEquals("1.2.3", DSLVersion.valueOf("1.2.3").version());
        assertEquals("10.20.30", DSLVersion.valueOf("10.20.30").version());
    }

    /**
     * Test to string.
     */
    @Test
    void testToString() {
        String validVersion = "2.3.4";
        DSLVersion dslVersion = DSLVersion.valueOf(validVersion);
        assertEquals(validVersion, dslVersion.toString());
    }

    /**
     * Test equals and hash code.
     */
    @Test
    void testEqualsAndHashCode() {
        DSLVersion version1 = DSLVersion.valueOf("1.0.0");
        DSLVersion version2 = DSLVersion.valueOf("1.0.0");
        DSLVersion version3 = DSLVersion.valueOf("1.0.1");

        assertEquals(version1, version2);
        assertNotEquals(version1, version3);
        assertEquals(version1.hashCode(), version2.hashCode());
        assertNotEquals(version1.hashCode(), version3.hashCode());

        assertNotEquals(version1, null);
        assertNotEquals(version1, new Object());
    }

    /**
     * Test equals with same instance.
     */
    @Test
    void testEqualsWithSameInstance() {
        DSLVersion version1 = DSLVersion.valueOf("1.0.0");
        assertEquals(version1, version1);
    }

    /**
     * Test compare to.
     */
    @Test
    void testCompareTo() {
        DSLVersion v1 = DSLVersion.valueOf("1.0");
        DSLVersion v2 = DSLVersion.valueOf("1.0.0");
        DSLVersion v3 = DSLVersion.valueOf("1.1");
        DSLVersion v4 = DSLVersion.valueOf("2.0");
        DSLVersion v5 = DSLVersion.valueOf("0.9.9");
        DSLVersion v6 = DSLVersion.valueOf("1.0.1");

        assertEquals(0, v1.compareTo(v2)); // 1.0 vs 1.0.0
        assertTrue(v1.compareTo(v3) < 0);  // 1.0 vs 1.1
        assertTrue(v3.compareTo(v1) > 0);  // 1.1 vs 1.0
        assertTrue(v1.compareTo(v4) < 0);  // 1.0 vs 2.0
        assertTrue(v1.compareTo(v5) > 0);  // 1.0 vs 0.9.9
        assertTrue(v2.compareTo(v6) < 0);  // 1.0.0 vs 1.0.1
        assertTrue(v6.compareTo(v2) > 0);  // 1.0.1 vs 1.0.0

        DSLVersion v_1_2 = DSLVersion.valueOf("1.2");
        DSLVersion v_1_10 = DSLVersion.valueOf("1.10");
        assertTrue(v_1_2.compareTo(v_1_10) < 0); // 1.2 vs 1.10
        assertTrue(v_1_10.compareTo(v_1_2) > 0); // 1.10 vs 1.2

        DSLVersion v_1_2_3 = DSLVersion.valueOf("1.2.3");
        DSLVersion v_1_2_4 = DSLVersion.valueOf("1.2.4");
        assertTrue(v_1_2_3.compareTo(v_1_2_4) < 0);

        DSLVersion v_10 = DSLVersion.valueOf("10");
        DSLVersion v_2 = DSLVersion.valueOf("2");
        assertTrue(v_10.compareTo(v_2) > 0);
    }
}