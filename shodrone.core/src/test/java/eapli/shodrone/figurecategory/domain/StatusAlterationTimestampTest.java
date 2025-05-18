package eapli.shodrone.figurecategory.domain;

import org.junit.jupiter.api.Test;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.*;

class StatusAlterationTimestampTest {


    @Test
    void statusAlterationTimestamp_withNullInstant_shouldThrowIllegalArgumentException() {
        assertThrows(NullPointerException.class, () -> new StatusAlterationTimestamp(null));
    }

    @Test
    void equals_sameInstance_shouldReturnTrue() {
        StatusAlterationTimestamp ts1 = new StatusAlterationTimestamp();
        assertEquals(ts1, ts1);
    }

    @Test
    void equals_sameValue_shouldReturnTrue() {
        Calendar now = Calendar.getInstance();

        StatusAlterationTimestamp ts1 = new StatusAlterationTimestamp(now);
        StatusAlterationTimestamp ts2 = new StatusAlterationTimestamp(now);
        assertEquals(ts1, ts2);
    }

    @Test
    void equals_differentValue_shouldReturnFalse() {
        StatusAlterationTimestamp ts1 = new StatusAlterationTimestamp(Calendar.getInstance());
        try { Thread.sleep(100); } catch (InterruptedException e) { /* ignore */}
        StatusAlterationTimestamp ts2 = new StatusAlterationTimestamp( Calendar.getInstance() );
        assertNotEquals(ts1, ts2);
    }

    @Test
    void equals_nullObject_shouldReturnFalse() {
        StatusAlterationTimestamp ts1 = new StatusAlterationTimestamp();
        assertNotEquals(null, ts1);
    }

    @Test
    void equals_differentClass_shouldReturnFalse() {
        StatusAlterationTimestamp ts1 = new StatusAlterationTimestamp();
        assertNotEquals(Instant.now(), ts1);
    }

}
