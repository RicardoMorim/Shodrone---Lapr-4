package eapli.shodrone.showrequest.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import static org.junit.jupiter.api.Assertions.*;

class TimeTest {

    private static final LocalDate DUMMY_DATE = LocalDate.of(1, 1, 1);

    @Test
    void valueOf_validLocalTime_createsInstance() {
        LocalTime localTime = LocalTime.of(10, 30);
        LocalDateTime ldt = localTime.atDate(DUMMY_DATE);
        Time time = Time.valueOf(ldt);
        assertNotNull(time);
        assertEquals(ldt, time.dateTime());
    }

    @Test
    void valueOf_nullLocalTime_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Time.valueOf(null));
    }

    @Test
    void value_returnsCorrectLocalTime() {
        LocalTime localTime = LocalTime.NOON;
        LocalDateTime ldt = localTime.atDate(DUMMY_DATE);
        Time time = Time.valueOf(ldt);
        assertEquals(localTime, time.dateTime().toLocalTime());
    }

    @Test
    void equals_nullObject_returnsFalse() {
        Time time1 = Time.valueOf(LocalDateTime.now());
        assertNotEquals(null, time1);
    }

    @Test
    void equals_differentClass_returnsFalse() {
        Time time1 = Time.valueOf(LocalDateTime.now());
        assertNotEquals(LocalTime.of(10,0), time1);
    }

    @Test
    void equals_sameValue_returnsTrue() {
        LocalDateTime ldt1 = LocalTime.of(12, 30).atDate(DUMMY_DATE);
        Time time1 = Time.valueOf(ldt1);

        LocalDateTime ldt2 = LocalTime.of(12, 30).atDate(DUMMY_DATE);
        Time time2 = Time.valueOf(ldt2);
        assertEquals(time1, time2);
    }

    @Test
    void equals_differentValue_returnsFalse() {
        Time time1 = Time.valueOf(LocalTime.of(8, 5).atDate(DUMMY_DATE));
        Time time2 = Time.valueOf(LocalTime.of(18, 0).atDate(DUMMY_DATE));
        assertNotEquals(time1, time2);
    }

    @Test
    void hashCode_consistentForEqualObjects() {
        Time time1 = Time.valueOf(LocalTime.of(8, 5).atDate(DUMMY_DATE));
        Time time2 = Time.valueOf(LocalTime.of(8, 5).atDate(DUMMY_DATE));
        assertEquals(time1.hashCode(), time2.hashCode());
    }


    @Test
    void compareTo_lesserTime_returnsNegative() {
        Time time1 = Time.valueOf(LocalTime.of(10, 0).atDate(DUMMY_DATE));
        Time time2 = Time.valueOf(LocalTime.of(11, 0).atDate(DUMMY_DATE));
        assertTrue(time1.compareTo(time2) < 0);
    }

    @Test
    void compareTo_greaterTime_returnsPositive() {
        Time time1 = Time.valueOf(LocalTime.of(11, 0).atDate(DUMMY_DATE));
        Time time2 = Time.valueOf(LocalTime.of(10, 0).atDate(DUMMY_DATE));
        assertTrue(time1.compareTo(time2) > 0);
    }

    @Test
    void compareTo_equalTime_returnsZero() {
        Time time1 = Time.valueOf(LocalTime.of(10, 30).atDate(DUMMY_DATE));
        Time time2 = Time.valueOf(LocalTime.of(10, 30).atDate(DUMMY_DATE));
        assertEquals(0, time1.compareTo(time2));
    }
}
