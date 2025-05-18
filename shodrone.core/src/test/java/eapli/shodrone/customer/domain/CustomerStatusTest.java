package eapli.shodrone.customer.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomerStatusTest {

    @Test
    void ensureAllEnumValuesArePresent() {
        CustomerStatus[] statuses = CustomerStatus.values();
        assertEquals(5, statuses.length); // CREATED, REGULAR, VIP, DELETED, INFRINGEMENT
        assertArrayContaining(CustomerStatus.CREATED, statuses);
        assertArrayContaining(CustomerStatus.REGULAR, statuses);
        assertArrayContaining(CustomerStatus.VIP, statuses);
        assertArrayContaining(CustomerStatus.DELETED, statuses);
        assertArrayContaining(CustomerStatus.INFRINGEMENT, statuses);
    }

    @Test
    void ensureValueOfReturnsCorrectEnum() {
        assertEquals(CustomerStatus.CREATED, CustomerStatus.valueOf("CREATED"));
        assertEquals(CustomerStatus.REGULAR, CustomerStatus.valueOf("REGULAR"));
        assertEquals(CustomerStatus.VIP, CustomerStatus.valueOf("VIP"));
        assertEquals(CustomerStatus.DELETED, CustomerStatus.valueOf("DELETED"));
        assertEquals(CustomerStatus.INFRINGEMENT, CustomerStatus.valueOf("INFRINGEMENT"));
    }

    @Test
    void ensureValueOfThrowsExceptionForInvalidString() {
        assertThrows(IllegalArgumentException.class, () -> CustomerStatus.valueOf("NON_EXISTENT_STATUS"));
    }

    // Helper to assert array contains element
    private static <T> void assertArrayContaining(T expected, T[] actualArray) {
        boolean found = false;
        for (T element : actualArray) {
            if (expected.equals(element)) {
                found = true;
                break;
            }
        }
        assertTrue(found, "Expected value " + expected + " not found in array.");
    }
}