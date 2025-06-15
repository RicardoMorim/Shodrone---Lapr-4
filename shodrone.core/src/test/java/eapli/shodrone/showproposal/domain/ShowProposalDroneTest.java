package eapli.shodrone.showproposal.domain;

import eapli.shodrone.drone.domain.DroneModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * The type Show proposal drone test.
 */
class ShowProposalDroneTest {

    private ShowProposal mockProposal;
    private DroneModel mockDroneModel;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        mockProposal = Mockito.mock(ShowProposal.class);
        mockDroneModel = Mockito.mock(DroneModel.class);
        when(mockDroneModel.identity()).thenReturn("TestModel");
    }

    /**
     * Ensure valid construction.
     */
    @Test
    void ensureValidConstruction() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertNotNull(proposalDrone);
        assertEquals(mockProposal, proposalDrone.getShowProposal());
        assertEquals(mockDroneModel, proposalDrone.getDroneModel());
        assertEquals(5, proposalDrone.getQuantity());
    }

    /**
     * Ensure constructor throws exception for null proposal.
     */
    @Test
    void ensureConstructorThrowsExceptionForNullProposal() {
        assertThrows(IllegalArgumentException.class, () -> new ShowProposalDrone(null, mockDroneModel, 5));
    }

    /**
     * Ensure constructor throws exception for null drone model.
     */
    @Test
    void ensureConstructorThrowsExceptionForNullDroneModel() {
        assertThrows(IllegalArgumentException.class, () -> new ShowProposalDrone(mockProposal, null, 5));
    }

    /**
     * Ensure constructor throws exception for zero quantity.
     */
    @Test
    void ensureConstructorThrowsExceptionForZeroQuantity() {
        assertThrows(IllegalArgumentException.class, () -> new ShowProposalDrone(mockProposal, mockDroneModel, 0));
    }

    /**
     * Ensure constructor throws exception for negative quantity.
     */
    @Test
    void ensureConstructorThrowsExceptionForNegativeQuantity() {
        assertThrows(IllegalArgumentException.class, () -> new ShowProposalDrone(mockProposal, mockDroneModel, -1));
    }

    /**
     * Ensure update quantity works.
     */
    @Test
    void ensureUpdateQuantityWorks() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        proposalDrone.updateQuantity(10);
        assertEquals(10, proposalDrone.getQuantity());
    }

    /**
     * Ensure update quantity throws exception for zero quantity.
     */
    @Test
    void ensureUpdateQuantityThrowsExceptionForZeroQuantity() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertThrows(IllegalArgumentException.class, () -> proposalDrone.updateQuantity(0));
    }

    /**
     * Ensure update quantity throws exception for negative quantity.
     */
    @Test
    void ensureUpdateQuantityThrowsExceptionForNegativeQuantity() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertThrows(IllegalArgumentException.class, () -> proposalDrone.updateQuantity(-1));
    }

    /**
     * Ensure same as returns true for same instance.
     */
    @Test
    void ensureSameAsReturnsTrueForSameInstance() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertTrue(proposalDrone.sameAs(proposalDrone));
    }

    /**
     * Ensure same as returns true for equal instances.
     */
    @Test
    void ensureSameAsReturnsTrueForEqualInstances() {
        ShowProposalDrone proposalDrone1 = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        ShowProposalDrone proposalDrone2 = new ShowProposalDrone(mockProposal, mockDroneModel, 10); // Quantity doesn't matter for sameAs
        assertTrue(proposalDrone1.sameAs(proposalDrone2));
    }

    /**
     * Ensure same as returns false for different proposal.
     */
    @Test
    void ensureSameAsReturnsFalseForDifferentProposal() {
        ShowProposal mockProposal2 = Mockito.mock(ShowProposal.class);
        ShowProposalDrone proposalDrone1 = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        ShowProposalDrone proposalDrone2 = new ShowProposalDrone(mockProposal2, mockDroneModel, 5);
        assertFalse(proposalDrone1.sameAs(proposalDrone2));
    }

    /**
     * Ensure same as returns false for different drone model.
     */
    @Test
    void ensureSameAsReturnsFalseForDifferentDroneModel() {
        DroneModel mockDroneModel2 = Mockito.mock(DroneModel.class);
        when(mockDroneModel2.identity()).thenReturn("AnotherModel");
        ShowProposalDrone proposalDrone1 = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        ShowProposalDrone proposalDrone2 = new ShowProposalDrone(mockProposal, mockDroneModel2, 5);
        assertFalse(proposalDrone1.sameAs(proposalDrone2));
    }

    /**
     * Ensure same as returns false for null.
     */
    @Test
    void ensureSameAsReturnsFalseForNull() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertFalse(proposalDrone.sameAs(null));
    }

    /**
     * Ensure same as returns false for different type.
     */
    @Test
    void ensureSameAsReturnsFalseForDifferentType() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertFalse(proposalDrone.sameAs(new Object()));
    }

    /**
     * Ensure equals returns true for same instance.
     */
    @Test
    void ensureEqualsReturnsTrueForSameInstance() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertEquals(proposalDrone, proposalDrone);
    }

    /**
     * Ensure equals returns true for equal instances no id.
     */
    @Test
    void ensureEqualsReturnsTrueForEqualInstancesNoId() {
        // Business key equality when IDs are null
        ShowProposalDrone proposalDrone1 = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        ShowProposalDrone proposalDrone2 = new ShowProposalDrone(mockProposal, mockDroneModel, 10); // Quantity doesn't affect business key equality
        assertEquals(proposalDrone1, proposalDrone2);
    }

    /**
     * Ensure equals returns false for different proposal no id.
     */
    @Test
    void ensureEqualsReturnsFalseForDifferentProposalNoId() {
        ShowProposal mockProposal2 = Mockito.mock(ShowProposal.class);
        ShowProposalDrone proposalDrone1 = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        ShowProposalDrone proposalDrone2 = new ShowProposalDrone(mockProposal2, mockDroneModel, 5);
        assertNotEquals(proposalDrone1, proposalDrone2);
    }

    /**
     * Ensure equals returns false for different drone model no id.
     */
    @Test
    void ensureEqualsReturnsFalseForDifferentDroneModelNoId() {
        DroneModel mockDroneModel2 = Mockito.mock(DroneModel.class);
        when(mockDroneModel2.identity()).thenReturn("AnotherModel");
        ShowProposalDrone proposalDrone1 = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        ShowProposalDrone proposalDrone2 = new ShowProposalDrone(mockProposal, mockDroneModel2, 5);
        assertNotEquals(proposalDrone1, proposalDrone2);
    }

    /**
     * Ensure equals returns false for null.
     */
    @Test
    void ensureEqualsReturnsFalseForNull() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertNotEquals(null, proposalDrone);
    }

    /**
     * Ensure equals returns false for different type.
     */
    @Test
    void ensureEqualsReturnsFalseForDifferentType() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertNotEquals(new Object(), proposalDrone);
    }

    /**
     * Ensure hash code is consistent no id.
     */
    @Test
    void ensureHashCodeIsConsistentNoId() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        int initialHashCode = proposalDrone.hashCode();
        assertEquals(initialHashCode, proposalDrone.hashCode());
        assertEquals(initialHashCode, proposalDrone.hashCode());
    }

    /**
     * Ensure hash code is same for equal objects no id.
     */
    @Test
    void ensureHashCodeIsSameForEqualObjectsNoId() {
        ShowProposalDrone proposalDrone1 = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        ShowProposalDrone proposalDrone2 = new ShowProposalDrone(mockProposal, mockDroneModel, 10); // Quantity doesn't affect business key
        assertEquals(proposalDrone1.hashCode(), proposalDrone2.hashCode());
    }

    /**
     * Ensure identity returns null when not set.
     */
    @Test
    void ensureIdentityReturnsNullWhenNotSet() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertNull(proposalDrone.identity());
    }
}
