package eapli.shodrone.figurecategory.domain;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.*;

class CreationTimestampTest {



    @Test
    void creationTimestamp_withNullInstant_shouldThrowIllegalArgumentException() {
        assertThrows(NullPointerException.class, () -> CreationTimestamp.fromCalendar(null));
    }

    @Test
    void equals_sameInstance_shouldReturnTrue() {
        CreationTimestamp ts1 = new CreationTimestamp();
        assertEquals(ts1, ts1);
    }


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

    @Test
    void equals_nullObject_shouldReturnFalse() {
        CreationTimestamp ts1 = new CreationTimestamp();
        assertNotEquals(null, ts1);
    }

    @Test
    void equals_differentClass_shouldReturnFalse() {
        CreationTimestamp ts1 = new CreationTimestamp();
        assertNotEquals(Instant.now(), ts1);
    }

    @Test
    void hashCode_sameValue_shouldBeEqual() {
        Calendar now = Calendar.getInstance();
        CreationTimestamp ts1 = CreationTimestamp.fromCalendar(now);
        CreationTimestamp ts2 = CreationTimestamp.fromCalendar(now);
        assertEquals(ts1.hashCode(), ts2.hashCode());
    }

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
