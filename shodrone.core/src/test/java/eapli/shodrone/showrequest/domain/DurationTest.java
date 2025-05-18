package eapli.shodrone.showrequest.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DurationTest {

    @Test
    void valueOf_validMinutes_createsInstance() {
        Duration duration = Duration.valueOf(30);
        assertNotNull(duration);
        assertEquals(30, duration.minutes());
    }

    @Test
    void valueOf_zeroMinutes_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Duration.valueOf(0));
    }

    @Test
    void valueOf_negativeMinutes_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Duration.valueOf(-10));
    }

    @Test
    void minutes_returnsCorrectValue() {
        Duration duration = Duration.valueOf(60);
        assertEquals(60, duration.minutes());
    }

    @Test
    void toString_returnsCorrectFormat() {
        Duration duration = Duration.valueOf(45);
        assertEquals("45 minutes", duration.toString());
    }

    @Test
    void compareTo_lesserDuration_returnsNegative() {
        Duration duration1 = Duration.valueOf(30);
        Duration duration2 = Duration.valueOf(60);
        assertTrue(duration1.compareTo(duration2) < 0);
    }

    @Test
    void compareTo_greaterDuration_returnsPositive() {
        Duration duration1 = Duration.valueOf(60);
        Duration duration2 = Duration.valueOf(30);
        assertTrue(duration1.compareTo(duration2) > 0);
    }

    @Test
    void compareTo_equalDuration_returnsZero() {
        Duration duration1 = Duration.valueOf(45);
        Duration duration2 = Duration.valueOf(45);
        assertEquals(0, duration1.compareTo(duration2));
    }

    @Test
    void equals_sameInstance_returnsTrue() {
        Duration duration = Duration.valueOf(50);
        assertTrue(duration.equals(duration));
    }

    @Test
    void equals_null_returnsFalse() {
        Duration duration = Duration.valueOf(50);
        assertFalse(duration.equals(null));
    }

    @Test
    void equals_differentClass_returnsFalse() {
        Duration duration = Duration.valueOf(50);
        assertFalse(duration.equals(new Object()));
    }

    @Test
    void equals_sameValues_returnsTrue() {
        Duration duration1 = Duration.valueOf(50);
        Duration duration2 = Duration.valueOf(50);
        assertTrue(duration1.equals(duration2));
    }

    @Test
    void equals_differentValues_returnsFalse() {
        Duration duration1 = Duration.valueOf(50);
        Duration duration2 = Duration.valueOf(55);
        assertFalse(duration1.equals(duration2));
    }

    @Test
    void hashCode_consistentForEqualObjects() {
        Duration duration1 = Duration.valueOf(70);
        Duration duration2 = Duration.valueOf(70);
        assertEquals(duration1.hashCode(), duration2.hashCode());
    }

    @Test
    void hashCode_differentForUnequalObjects() {
        Duration duration1 = Duration.valueOf(70);
        Duration duration2 = Duration.valueOf(75);
        assertNotEquals(duration1.hashCode(), duration2.hashCode());
    }
}
