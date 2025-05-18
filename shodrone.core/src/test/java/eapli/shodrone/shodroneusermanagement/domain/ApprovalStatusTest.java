package eapli.shodrone.shodroneusermanagement.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApprovalStatusTest {

    @Test
    void testEnumValues() {
        assertEquals(3, ApprovalStatus.values().length);
        assertNotNull(ApprovalStatus.valueOf("PENDING"));
        assertNotNull(ApprovalStatus.valueOf("ACCEPTED"));
        assertNotNull(ApprovalStatus.valueOf("REFUSED"));
    }

    @Test
    void testEnumToString() {
        assertEquals("PENDING", ApprovalStatus.PENDING.toString());
        assertEquals("ACCEPTED", ApprovalStatus.ACCEPTED.toString());
        assertEquals("REFUSED", ApprovalStatus.REFUSED.toString());
    }

    @Test
    void testEnumOrdinal() {
        assertEquals(0, ApprovalStatus.PENDING.ordinal());
        assertEquals(1, ApprovalStatus.ACCEPTED.ordinal());
        assertEquals(2, ApprovalStatus.REFUSED.ordinal());
    }
}
