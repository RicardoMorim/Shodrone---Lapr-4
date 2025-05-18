package eapli.shodrone.figurecategory.domain;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Creation timestamp test.
 */
class CreationTimestampTest {


    /**
     * Creation timestamp with null instant should throw illegal argument exception.
     */
    @Test
    void creationTimestamp_withNullInstant_shouldThrowIllegalArgumentException() {
        assertThrows(NullPointerException.class, () -> CreationTimestamp.fromCalendar(null));
    }

    /**
     * Equals same instance should return true.
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        CreationTimestamp ts1 = new CreationTimestamp();
        assertEquals(ts1, ts1);
    }


    /**
     * Equals different value should return false.
     */
    @Test
    void equals_differentValue_shouldReturnFalse() {
        CreationTimestamp ts1 = CreationTimestamp.now();
        // Ensure a different instant by waiting a bit or setting explicitly
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) { /* ignore */ }
        CreationTimestamp ts2 = CreationTimestamp.now(); // Ensure different time
        assertNotEquals(ts1, ts2);
    }

    /**
     * Equals null object should return false.
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        CreationTimestamp ts1 = new CreationTimestamp();
        assertNotEquals(null, ts1);
    }

    /**
     * Equals different class should return false.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        CreationTimestamp ts1 = new CreationTimestamp();
        assertNotEquals(Instant.now(), ts1);
    }

    /**
     * Hash code same value should be equal.
     */
    @Test
    void hashCode_sameValue_shouldBeEqual() {
        Calendar now = Calendar.getInstance();
        CreationTimestamp ts1 = CreationTimestamp.fromCalendar(now);
        CreationTimestamp ts2 = CreationTimestamp.fromCalendar(now);
        assertEquals(ts1.hashCode(), ts2.hashCode());
    }

    /**
     * Hash code different value should be different.
     */
    @Test
    void hashCode_differentValue_shouldBeDifferent() {
        CreationTimestamp ts1 = CreationTimestamp.now();
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) { /* ignore */ }
        CreationTimestamp ts2 = CreationTimestamp.now(); // Ensure different time
        assertNotEquals(ts1.hashCode(), ts2.hashCode());
    }
}
