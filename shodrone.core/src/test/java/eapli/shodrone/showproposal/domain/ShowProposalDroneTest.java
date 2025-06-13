package eapli.shodrone.showproposal.domain;

import eapli.shodrone.drone.domain.DroneModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class ShowProposalDroneTest {

    private ShowProposal mockProposal;
    private DroneModel mockDroneModel;

    @BeforeEach
    void setUp() {
        mockProposal = Mockito.mock(ShowProposal.class);
        mockDroneModel = Mockito.mock(DroneModel.class);
        when(mockDroneModel.identity()).thenReturn("TestModel");
    }

    @Test
    void ensureValidConstruction() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertNotNull(proposalDrone);
        assertEquals(mockProposal, proposalDrone.getShowProposal());
        assertEquals(mockDroneModel, proposalDrone.getDroneModel());
        assertEquals(5, proposalDrone.getQuantity());
    }

    @Test
    void ensureConstructorThrowsExceptionForNullProposal() {
        assertThrows(IllegalArgumentException.class, () -> new ShowProposalDrone(null, mockDroneModel, 5));
    }

    @Test
    void ensureConstructorThrowsExceptionForNullDroneModel() {
        assertThrows(IllegalArgumentException.class, () -> new ShowProposalDrone(mockProposal, null, 5));
    }

    @Test
    void ensureConstructorThrowsExceptionForZeroQuantity() {
        assertThrows(IllegalArgumentException.class, () -> new ShowProposalDrone(mockProposal, mockDroneModel, 0));
    }

    @Test
    void ensureConstructorThrowsExceptionForNegativeQuantity() {
        assertThrows(IllegalArgumentException.class, () -> new ShowProposalDrone(mockProposal, mockDroneModel, -1));
    }

    @Test
    void ensureUpdateQuantityWorks() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        proposalDrone.updateQuantity(10);
        assertEquals(10, proposalDrone.getQuantity());
    }

    @Test
    void ensureUpdateQuantityThrowsExceptionForZeroQuantity() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertThrows(IllegalArgumentException.class, () -> proposalDrone.updateQuantity(0));
    }

    @Test
    void ensureUpdateQuantityThrowsExceptionForNegativeQuantity() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertThrows(IllegalArgumentException.class, () -> proposalDrone.updateQuantity(-1));
    }

    @Test
    void ensureSameAsReturnsTrueForSameInstance() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertTrue(proposalDrone.sameAs(proposalDrone));
    }

    @Test
    void ensureSameAsReturnsTrueForEqualInstances() {
        ShowProposalDrone proposalDrone1 = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        ShowProposalDrone proposalDrone2 = new ShowProposalDrone(mockProposal, mockDroneModel, 10); // Quantity doesn't matter for sameAs
        assertTrue(proposalDrone1.sameAs(proposalDrone2));
    }

    @Test
    void ensureSameAsReturnsFalseForDifferentProposal() {
        ShowProposal mockProposal2 = Mockito.mock(ShowProposal.class);
        ShowProposalDrone proposalDrone1 = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        ShowProposalDrone proposalDrone2 = new ShowProposalDrone(mockProposal2, mockDroneModel, 5);
        assertFalse(proposalDrone1.sameAs(proposalDrone2));
    }

    @Test
    void ensureSameAsReturnsFalseForDifferentDroneModel() {
        DroneModel mockDroneModel2 = Mockito.mock(DroneModel.class);
        when(mockDroneModel2.identity()).thenReturn("AnotherModel");
        ShowProposalDrone proposalDrone1 = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        ShowProposalDrone proposalDrone2 = new ShowProposalDrone(mockProposal, mockDroneModel2, 5);
        assertFalse(proposalDrone1.sameAs(proposalDrone2));
    }

    @Test
    void ensureSameAsReturnsFalseForNull() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertFalse(proposalDrone.sameAs(null));
    }

    @Test
    void ensureSameAsReturnsFalseForDifferentType() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertFalse(proposalDrone.sameAs(new Object()));
    }

    @Test
    void ensureEqualsReturnsTrueForSameInstance() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertEquals(proposalDrone, proposalDrone);
    }

    @Test
    void ensureEqualsReturnsTrueForEqualInstancesNoId() {
        // Business key equality when IDs are null
        ShowProposalDrone proposalDrone1 = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        ShowProposalDrone proposalDrone2 = new ShowProposalDrone(mockProposal, mockDroneModel, 10); // Quantity doesn't affect business key equality
        assertEquals(proposalDrone1, proposalDrone2);
    }

    @Test
    void ensureEqualsReturnsFalseForDifferentProposalNoId() {
        ShowProposal mockProposal2 = Mockito.mock(ShowProposal.class);
        ShowProposalDrone proposalDrone1 = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        ShowProposalDrone proposalDrone2 = new ShowProposalDrone(mockProposal2, mockDroneModel, 5);
        assertNotEquals(proposalDrone1, proposalDrone2);
    }

    @Test
    void ensureEqualsReturnsFalseForDifferentDroneModelNoId() {
        DroneModel mockDroneModel2 = Mockito.mock(DroneModel.class);
        when(mockDroneModel2.identity()).thenReturn("AnotherModel");
        ShowProposalDrone proposalDrone1 = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        ShowProposalDrone proposalDrone2 = new ShowProposalDrone(mockProposal, mockDroneModel2, 5);
        assertNotEquals(proposalDrone1, proposalDrone2);
    }

    @Test
    void ensureEqualsReturnsFalseForNull() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertNotEquals(null, proposalDrone);
    }

    @Test
    void ensureEqualsReturnsFalseForDifferentType() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertNotEquals(new Object(), proposalDrone);
    }

    @Test
    void ensureHashCodeIsConsistentNoId() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        int initialHashCode = proposalDrone.hashCode();
        assertEquals(initialHashCode, proposalDrone.hashCode());
        assertEquals(initialHashCode, proposalDrone.hashCode());
    }

    @Test
    void ensureHashCodeIsSameForEqualObjectsNoId() {
        ShowProposalDrone proposalDrone1 = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        ShowProposalDrone proposalDrone2 = new ShowProposalDrone(mockProposal, mockDroneModel, 10); // Quantity doesn't affect business key
        assertEquals(proposalDrone1.hashCode(), proposalDrone2.hashCode());
    }

    @Test
    void ensureIdentityReturnsNullWhenNotSet() {
        ShowProposalDrone proposalDrone = new ShowProposalDrone(mockProposal, mockDroneModel, 5);
        assertNull(proposalDrone.identity());
    }
}
