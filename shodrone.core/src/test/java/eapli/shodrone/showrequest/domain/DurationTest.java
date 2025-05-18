package eapli.shodrone.showrequest.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Duration test.
 */
class DurationTest {

    /**
     * Value of valid minutes creates instance.
     */
    @Test
    void valueOf_validMinutes_createsInstance() {
        Duration duration = Duration.valueOf(30);
        assertNotNull(duration);
        assertEquals(30, duration.minutes());
    }

    /**
     * Value of zero minutes throws illegal argument exception.
     */
    @Test
    void valueOf_zeroMinutes_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Duration.valueOf(0));
    }

    /**
     * Value of negative minutes throws illegal argument exception.
     */
    @Test
    void valueOf_negativeMinutes_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Duration.valueOf(-10));
    }

    /**
     * Minutes returns correct value.
     */
    @Test
    void minutes_returnsCorrectValue() {
        Duration duration = Duration.valueOf(60);
        assertEquals(60, duration.minutes());
    }

    /**
     * To string returns correct format.
     */
    @Test
    void toString_returnsCorrectFormat() {
        Duration duration = Duration.valueOf(45);
        assertEquals("45 minutes", duration.toString());
    }

    /**
     * Compare to lesser duration returns negative.
     */
    @Test
    void compareTo_lesserDuration_returnsNegative() {
        Duration duration1 = Duration.valueOf(30);
        Duration duration2 = Duration.valueOf(60);
        assertTrue(duration1.compareTo(duration2) < 0);
    }

    /**
     * Compare to greater duration returns positive.
     */
    @Test
    void compareTo_greaterDuration_returnsPositive() {
        Duration duration1 = Duration.valueOf(60);
        Duration duration2 = Duration.valueOf(30);
        assertTrue(duration1.compareTo(duration2) > 0);
    }

    /**
     * Compare to equal duration returns zero.
     */
    @Test
    void compareTo_equalDuration_returnsZero() {
        Duration duration1 = Duration.valueOf(45);
        Duration duration2 = Duration.valueOf(45);
        assertEquals(0, duration1.compareTo(duration2));
    }

    /**
     * Equals same instance returns true.
     */
    @Test
    void equals_sameInstance_returnsTrue() {
        Duration duration = Duration.valueOf(50);
        assertTrue(duration.equals(duration));
    }

    /**
     * Equals null returns false.
     */
    @Test
    void equals_null_returnsFalse() {
        Duration duration = Duration.valueOf(50);
        assertFalse(duration.equals(null));
    }

    /**
     * Equals different class returns false.
     */
    @Test
    void equals_differentClass_returnsFalse() {
        Duration duration = Duration.valueOf(50);
        assertFalse(duration.equals(new Object()));
    }

    /**
     * Equals same values returns true.
     */
    @Test
    void equals_sameValues_returnsTrue() {
        Duration duration1 = Duration.valueOf(50);
        Duration duration2 = Duration.valueOf(50);
        assertTrue(duration1.equals(duration2));
    }

    /**
     * Equals different values returns false.
     */
    @Test
    void equals_differentValues_returnsFalse() {
        Duration duration1 = Duration.valueOf(50);
        Duration duration2 = Duration.valueOf(55);
        assertFalse(duration1.equals(duration2));
    }

    /**
     * Hash code consistent for equal objects.
     */
    @Test
    void hashCode_consistentForEqualObjects() {
        Duration duration1 = Duration.valueOf(70);
        Duration duration2 = Duration.valueOf(70);
        assertEquals(duration1.hashCode(), duration2.hashCode());
    }

    /**
     * Hash code different for unequal objects.
     */
    @Test
    void hashCode_differentForUnequalObjects() {
        Duration duration1 = Duration.valueOf(70);
        Duration duration2 = Duration.valueOf(75);
        assertNotEquals(duration1.hashCode(), duration2.hashCode());
    }
}
