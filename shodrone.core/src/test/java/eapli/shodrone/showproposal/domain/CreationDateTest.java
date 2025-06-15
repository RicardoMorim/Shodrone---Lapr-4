package eapli.shodrone.showproposal.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for CreationDate value object (US310)
 */
class CreationDateTest {

    private static final DateTimeFormatter EXPECTED_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Value of valid date time should create instance.
     */
    @Test
    void valueOf_validDateTime_shouldCreateInstance() {
        LocalDateTime dateTime = LocalDateTime.of(2025, 1, 15, 10, 30, 45);
        CreationDate creationDate = CreationDate.valueOf(dateTime);

        assertNotNull(creationDate);
        assertEquals(dateTime, creationDate.value());
    }

    /**
     * Value of null date time should throw illegal argument exception.
     */
    @Test
    void valueOf_nullDateTime_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                CreationDate.valueOf(null));
    }

    /**
     * Now should create instance with current date time.
     */
    @Test
    void now_shouldCreateInstanceWithCurrentDateTime() {
        LocalDateTime beforeCreation = LocalDateTime.now().minusSeconds(1);
        CreationDate creationDate = CreationDate.now();
        LocalDateTime afterCreation = LocalDateTime.now().plusSeconds(1);

        assertNotNull(creationDate);
        assertNotNull(creationDate.value());
        assertTrue(creationDate.value().isAfter(beforeCreation));
        assertTrue(creationDate.value().isBefore(afterCreation));
    }

    /**
     * Value should return correct date time.
     */
    @Test
    void value_shouldReturnCorrectDateTime() {
        LocalDateTime dateTime = LocalDateTime.of(2025, 2, 20, 14, 15, 30);
        CreationDate creationDate = CreationDate.valueOf(dateTime);
        assertEquals(dateTime, creationDate.value());
    }

    /**
     * Equals same value should return true.
     */
    @Test
    void equals_sameValue_shouldReturnTrue() {
        LocalDateTime dateTime = LocalDateTime.of(2025, 1, 15, 10, 30, 45);
        CreationDate creationDate1 = CreationDate.valueOf(dateTime);
        CreationDate creationDate2 = CreationDate.valueOf(dateTime);
        assertEquals(creationDate1, creationDate2);
    }

    /**
     * Equals different value should return false.
     */
    @Test
    void equals_differentValue_shouldReturnFalse() {
        LocalDateTime dateTime1 = LocalDateTime.of(2025, 1, 15, 10, 30, 45);
        LocalDateTime dateTime2 = LocalDateTime.of(2025, 1, 15, 10, 30, 46);
        CreationDate creationDate1 = CreationDate.valueOf(dateTime1);
        CreationDate creationDate2 = CreationDate.valueOf(dateTime2);
        assertNotEquals(creationDate1, creationDate2);
    }

    /**
     * Equals same instance should return true.
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        CreationDate creationDate = CreationDate.now();
        assertEquals(creationDate, creationDate);
    }

    /**
     * Equals null object should return false.
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        CreationDate creationDate = CreationDate.now();
        assertNotEquals(creationDate, null);
    }

    /**
     * Equals different class should return false.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        CreationDate creationDate = CreationDate.now();
        assertNotEquals(creationDate, LocalDateTime.now());
        assertNotEquals(creationDate, "2025-01-15 10:30:45");
    }

    /**
     * Hash code same value should be equal.
     */
    @Test
    void hashCode_sameValue_shouldBeEqual() {
        LocalDateTime dateTime = LocalDateTime.of(2025, 1, 15, 10, 30, 45);
        CreationDate creationDate1 = CreationDate.valueOf(dateTime);
        CreationDate creationDate2 = CreationDate.valueOf(dateTime);
        assertEquals(creationDate1.hashCode(), creationDate2.hashCode());
    }

    /**
     * Hash code different value should be different.
     */
    @Test
    void hashCode_differentValue_shouldBeDifferent() {
        LocalDateTime dateTime1 = LocalDateTime.of(2025, 1, 15, 10, 30, 45);
        LocalDateTime dateTime2 = LocalDateTime.of(2025, 1, 15, 10, 30, 46);
        CreationDate creationDate1 = CreationDate.valueOf(dateTime1);
        CreationDate creationDate2 = CreationDate.valueOf(dateTime2);
        assertNotEquals(creationDate1.hashCode(), creationDate2.hashCode());
    }

    /**
     * To string should return formatted string.
     */
    @Test
    void toString_shouldReturnFormattedString() {
        LocalDateTime dateTime = LocalDateTime.of(2025, 1, 15, 10, 30, 45);
        CreationDate creationDate = CreationDate.valueOf(dateTime);
        String expectedString = "2025-01-15 10:30:45";
        assertEquals(expectedString, creationDate.toString());
    }

    /**
     * To string should use correct format.
     */
    @Test
    void toString_shouldUseCorrectFormat() {
        LocalDateTime dateTime = LocalDateTime.of(2025, 12, 31, 23, 59, 59);
        CreationDate creationDate = CreationDate.valueOf(dateTime);
        String expectedString = dateTime.format(EXPECTED_FORMAT);
        assertEquals(expectedString, creationDate.toString());
    }

    /**
     * Compare to earlier date time should return negative.
     */
    @Test
    void compareTo_earlierDateTime_shouldReturnNegative() {
        LocalDateTime earlier = LocalDateTime.of(2025, 1, 15, 10, 30, 45);
        LocalDateTime later = LocalDateTime.of(2025, 1, 15, 10, 30, 46);
        CreationDate creationDate1 = CreationDate.valueOf(earlier);
        CreationDate creationDate2 = CreationDate.valueOf(later);
        assertTrue(creationDate1.compareTo(creationDate2) < 0);
    }

    /**
     * Compare to later date time should return positive.
     */
    @Test
    void compareTo_laterDateTime_shouldReturnPositive() {
        LocalDateTime earlier = LocalDateTime.of(2025, 1, 15, 10, 30, 45);
        LocalDateTime later = LocalDateTime.of(2025, 1, 15, 10, 30, 46);
        CreationDate creationDate1 = CreationDate.valueOf(later);
        CreationDate creationDate2 = CreationDate.valueOf(earlier);
        assertTrue(creationDate1.compareTo(creationDate2) > 0);
    }

    /**
     * Compare to same date time should return zero.
     */
    @Test
    void compareTo_sameDateTime_shouldReturnZero() {
        LocalDateTime dateTime = LocalDateTime.of(2025, 1, 15, 10, 30, 45);
        CreationDate creationDate1 = CreationDate.valueOf(dateTime);
        CreationDate creationDate2 = CreationDate.valueOf(dateTime);
        assertEquals(0, creationDate1.compareTo(creationDate2));
    }

    /**
     * Value of past date time should create instance.
     */
    @Test
    void valueOf_pastDateTime_shouldCreateInstance() {
        LocalDateTime pastDateTime = LocalDateTime.of(2020, 1, 1, 0, 0, 0);
        CreationDate creationDate = CreationDate.valueOf(pastDateTime);
        assertEquals(pastDateTime, creationDate.value());
    }

    /**
     * Value of future date time should create instance.
     */
    @Test
    void valueOf_futureDateTime_shouldCreateInstance() {
        LocalDateTime futureDateTime = LocalDateTime.of(2030, 12, 31, 23, 59, 59);
        CreationDate creationDate = CreationDate.valueOf(futureDateTime);
        assertEquals(futureDateTime, creationDate.value());
    }

    /**
     * Now two calls in sequence should have different or equal values.
     */
    @Test
    void now_twoCallsInSequence_shouldHaveDifferentOrEqualValues() {
        CreationDate creationDate1 = CreationDate.now();
        CreationDate creationDate2 = CreationDate.now();

        // They should be very close in time, so either equal or creationDate2 is after creationDate1
        assertTrue(creationDate1.compareTo(creationDate2) <= 0);
    }
}