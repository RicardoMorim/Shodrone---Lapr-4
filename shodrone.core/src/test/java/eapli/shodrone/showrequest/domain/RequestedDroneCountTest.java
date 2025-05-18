package eapli.shodrone.showrequest.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RequestedDroneCountTest {

    @Test
    void valueOf_validCount_createsInstance() {
        int count = 10;
        RequestedDroneCount rdc = RequestedDroneCount.valueOf(count);
        assertNotNull(rdc);
        assertEquals(count, rdc.value());
    }

    @Test
    void valueOf_zeroCount_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> RequestedDroneCount.valueOf(0));
    }

    @Test
    void valueOf_negativeCount_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> RequestedDroneCount.valueOf(-5));
    }

    @Test
    void value_returnsCorrectValue() {
        int count = 25;
        RequestedDroneCount rdc = RequestedDroneCount.valueOf(count);
        assertEquals(count, rdc.value());
    }

    @Test
    void equals_sameObject_returnsTrue() {
        RequestedDroneCount rdc1 = RequestedDroneCount.valueOf(15);
        assertEquals(rdc1, rdc1);
    }

    @Test
    void equals_nullObject_returnsFalse() {
        RequestedDroneCount rdc1 = RequestedDroneCount.valueOf(15);
        assertNotEquals(null, rdc1);
    }

    @Test
    void equals_differentClass_returnsFalse() {
        RequestedDroneCount rdc1 = RequestedDroneCount.valueOf(15);
        assertNotEquals(15, rdc1);
    }

    @Test
    void equals_sameValue_returnsTrue() {
        RequestedDroneCount rdc1 = RequestedDroneCount.valueOf(20);
        RequestedDroneCount rdc2 = RequestedDroneCount.valueOf(20);
        assertEquals(rdc1, rdc2);
    }

    @Test
    void equals_differentValue_returnsFalse() {
        RequestedDroneCount rdc1 = RequestedDroneCount.valueOf(5);
        RequestedDroneCount rdc2 = RequestedDroneCount.valueOf(50);
        assertNotEquals(rdc1, rdc2);
    }

    @Test
    void hashCode_consistentForEqualObjects() {
        RequestedDroneCount rdc1 = RequestedDroneCount.valueOf(30);
        RequestedDroneCount rdc2 = RequestedDroneCount.valueOf(30);
        assertEquals(rdc1.hashCode(), rdc2.hashCode());
    }

    @Test
    void toString_returnsCorrectString() {
        int count = 40;
        RequestedDroneCount rdc = RequestedDroneCount.valueOf(count);
        assertEquals(String.valueOf(count), rdc.toString());
    }
}
