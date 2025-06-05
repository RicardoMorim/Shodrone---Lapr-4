package eapli.shodrone.showproposal.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for TotalDroneCount value object (US310)
 */
class TotalDroneCountTest {

    @Test
    void valueOf_validCount_shouldCreateInstance() {
        int count = 10;
        TotalDroneCount droneCount = TotalDroneCount.valueOf(count);

        assertNotNull(droneCount);
        assertEquals(count, droneCount.value());
    }

    @Test
    void valueOf_zeroCount_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                TotalDroneCount.valueOf(0));
    }

    @Test
    void valueOf_negativeCount_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                TotalDroneCount.valueOf(-1));
        assertThrows(IllegalArgumentException.class, () ->
                TotalDroneCount.valueOf(-100));
    }

    @Test
    void valueOf_positiveCount_shouldCreateInstance() {
        TotalDroneCount droneCount1 = TotalDroneCount.valueOf(1);
        TotalDroneCount droneCount100 = TotalDroneCount.valueOf(100);
        TotalDroneCount droneCount1000 = TotalDroneCount.valueOf(1000);

        assertEquals(1, droneCount1.value());
        assertEquals(100, droneCount100.value());
        assertEquals(1000, droneCount1000.value());
    }

    @Test
    void value_shouldReturnCorrectCount() {
        int count = 25;
        TotalDroneCount droneCount = TotalDroneCount.valueOf(count);
        assertEquals(count, droneCount.value());
    }

    @Test
    void equals_sameValue_shouldReturnTrue() {
        TotalDroneCount droneCount1 = TotalDroneCount.valueOf(15);
        TotalDroneCount droneCount2 = TotalDroneCount.valueOf(15);
        assertEquals(droneCount1, droneCount2);
    }

    @Test
    void equals_differentValue_shouldReturnFalse() {
        TotalDroneCount droneCount1 = TotalDroneCount.valueOf(15);
        TotalDroneCount droneCount2 = TotalDroneCount.valueOf(20);
        assertNotEquals(droneCount1, droneCount2);
    }

    @Test
    void equals_sameInstance_shouldReturnTrue() {
        TotalDroneCount droneCount = TotalDroneCount.valueOf(15);
        assertEquals(droneCount, droneCount);
    }

    @Test
    void equals_nullObject_shouldReturnFalse() {
        TotalDroneCount droneCount = TotalDroneCount.valueOf(15);
        assertNotEquals(droneCount, null);
    }

    @Test
    void equals_differentClass_shouldReturnFalse() {
        TotalDroneCount droneCount = TotalDroneCount.valueOf(15);
        assertNotEquals(droneCount, "15");
        assertNotEquals(droneCount, 15);
    }

    @Test
    void hashCode_sameValue_shouldBeEqual() {
        TotalDroneCount droneCount1 = TotalDroneCount.valueOf(15);
        TotalDroneCount droneCount2 = TotalDroneCount.valueOf(15);
        assertEquals(droneCount1.hashCode(), droneCount2.hashCode());
    }

    @Test
    void hashCode_differentValue_shouldBeDifferent() {
        TotalDroneCount droneCount1 = TotalDroneCount.valueOf(15);
        TotalDroneCount droneCount2 = TotalDroneCount.valueOf(20);
        assertNotEquals(droneCount1.hashCode(), droneCount2.hashCode());
    }

    @Test
    void toString_shouldReturnStringRepresentation() {
        TotalDroneCount droneCount = TotalDroneCount.valueOf(42);
        assertEquals("42", droneCount.toString());
    }

    @Test
    void compareTo_lesserValue_shouldReturnNegative() {
        TotalDroneCount smaller = TotalDroneCount.valueOf(10);
        TotalDroneCount larger = TotalDroneCount.valueOf(20);
        assertTrue(smaller.compareTo(larger) < 0);
    }

    @Test
    void compareTo_greaterValue_shouldReturnPositive() {
        TotalDroneCount larger = TotalDroneCount.valueOf(20);
        TotalDroneCount smaller = TotalDroneCount.valueOf(10);
        assertTrue(larger.compareTo(smaller) > 0);
    }

    @Test
    void compareTo_equalValue_shouldReturnZero() {
        TotalDroneCount droneCount1 = TotalDroneCount.valueOf(15);
        TotalDroneCount droneCount2 = TotalDroneCount.valueOf(15);
        assertEquals(0, droneCount1.compareTo(droneCount2));
    }
}