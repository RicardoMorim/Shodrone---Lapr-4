package eapli.shodrone.showproposal.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for ProposalStatus enum
 */
class ProposalStatusTest {

    /**
     * Value of valid status should return correct enum.
     */
    @Test
    void valueOf_validStatus_shouldReturnCorrectEnum() {
        assertEquals(ProposalStatus.PENDING, ProposalStatus.valueOf("PENDING"));
        assertEquals(ProposalStatus.SHOW_CREATED, ProposalStatus.valueOf("SHOW_CREATED"));
        assertEquals(ProposalStatus.SENT, ProposalStatus.valueOf("SENT"));
        assertEquals(ProposalStatus.ACCEPTED, ProposalStatus.valueOf("ACCEPTED"));
        assertEquals(ProposalStatus.REJECTED, ProposalStatus.valueOf("REJECTED"));
        assertEquals(ProposalStatus.CANCELLED, ProposalStatus.valueOf("CANCELLED"));
    }

    /**
     * Value of invalid status should throw illegal argument exception.
     */
    @Test
    void valueOf_invalidStatus_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> 
            ProposalStatus.valueOf("INVALID_STATUS"));
    }

    /**
     * Values should contain all expected statuses.
     */
    @Test
    void values_shouldContainAllExpectedStatuses() {
        ProposalStatus[] statuses = ProposalStatus.values();
        
        assertEquals(6, statuses.length);
        assertTrue(containsStatus(statuses, ProposalStatus.PENDING));
        assertTrue(containsStatus(statuses, ProposalStatus.SHOW_CREATED));
        assertTrue(containsStatus(statuses, ProposalStatus.SENT));
        assertTrue(containsStatus(statuses, ProposalStatus.ACCEPTED));
        assertTrue(containsStatus(statuses, ProposalStatus.REJECTED));
        assertTrue(containsStatus(statuses, ProposalStatus.CANCELLED));
    }

    /**
     * To string should return correct string.
     */
    @Test
    void toString_shouldReturnCorrectString() {
        assertEquals("PENDING", ProposalStatus.PENDING.toString());
        assertEquals("SHOW_CREATED", ProposalStatus.SHOW_CREATED.toString());
        assertEquals("SENT", ProposalStatus.SENT.toString());
        assertEquals("ACCEPTED", ProposalStatus.ACCEPTED.toString());
        assertEquals("REJECTED", ProposalStatus.REJECTED.toString());
        assertEquals("CANCELLED", ProposalStatus.CANCELLED.toString());
    }

    /**
     * Name should return correct name.
     */
    @Test
    void name_shouldReturnCorrectName() {
        assertEquals("PENDING", ProposalStatus.PENDING.name());
        assertEquals("SHOW_CREATED", ProposalStatus.SHOW_CREATED.name());
        assertEquals("SENT", ProposalStatus.SENT.name());
        assertEquals("ACCEPTED", ProposalStatus.ACCEPTED.name());
        assertEquals("REJECTED", ProposalStatus.REJECTED.name());
        assertEquals("CANCELLED", ProposalStatus.CANCELLED.name());
    }

    /**
     * Ordinal should return correct position.
     */
    @Test
    void ordinal_shouldReturnCorrectPosition() {
        // Test that ordinals are consistent
        assertTrue(ProposalStatus.PENDING.ordinal() >= 0);
        assertTrue(ProposalStatus.SHOW_CREATED.ordinal() >= 0);
        assertTrue(ProposalStatus.SENT.ordinal() >= 0);
        assertTrue(ProposalStatus.ACCEPTED.ordinal() >= 0);
        assertTrue(ProposalStatus.REJECTED.ordinal() >= 0);
        assertTrue(ProposalStatus.CANCELLED.ordinal() >= 0);
        
        // Ensure all have different ordinals
        ProposalStatus[] values = ProposalStatus.values();
        for (int i = 0; i < values.length; i++) {
            for (int j = i + 1; j < values.length; j++) {
                assertNotEquals(values[i].ordinal(), values[j].ordinal());
            }
        }
    }

    private boolean containsStatus(ProposalStatus[] statuses, ProposalStatus target) {
        for (ProposalStatus status : statuses) {
            if (status == target) {
                return true;
            }
        }
        return false;
    }
}
