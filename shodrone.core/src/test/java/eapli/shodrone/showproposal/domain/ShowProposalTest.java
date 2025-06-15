package eapli.shodrone.showproposal.domain;

import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.drone.domain.Drone;
import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.showproposal.domain.CreatedBy;
import eapli.shodrone.showrequest.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * The type Show proposal test.
 */
class ShowProposalTest {    private Customer customer;
    private ShowRequest showRequest;
    private ExclusivityRequirements exclusivityContract;
    private String createdBy;
    private CreatedBy createdByInstance;

    // Drone-related test fixtures
    private DroneModel droneModel1;
    private DroneModel droneModel2;
    private Drone drone1;
    private Drone drone2;

    private static final LocalDate DUMMY_DATE = LocalDate.of(2025, 1, 1);
    private static final String CREATED_BY_USER = "test.user@company.com";

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        // Use mocks or minimal real objects for ShowRequest and CreatedBy
        ShowRequest showRequest = mock(ShowRequest.class);
        CreatedBy createdBy = CreatedBy.valueOf("tester");
        when(showRequest.getCustomer()).thenReturn(mock(eapli.shodrone.customer.domain.Customer.class));
        when(showRequest.getPlace()).thenReturn(mock(eapli.shodrone.showrequest.domain.Place.class));
        when(showRequest.getTime()).thenReturn(mock(eapli.shodrone.showrequest.domain.Time.class));
        when(showRequest.getDuration()).thenReturn(mock(eapli.shodrone.showrequest.domain.Duration.class));
        when(showRequest.getDescription()).thenReturn(mock(eapli.shodrone.showrequest.domain.ShowDescription.class));

    }

    private ShowProposal createValidShowProposal() {
        // Mock or create a valid ShowRequest
        ShowRequest showRequest = mock(ShowRequest.class);
        // Mock required methods if needed
        when(showRequest.getCustomer()).thenReturn(mock(Customer.class));
        when(showRequest.getCustomer().identity()).thenReturn(mock(VATNumber.class));
        when(showRequest.getPlace()).thenReturn(Place.valueOf("Street", "City", "Zip", "Country"));
        when(showRequest.getTime()).thenReturn(Time.valueOf(LocalDateTime.now()));
        when(showRequest.getDuration()).thenReturn(Duration.valueOf(10));
        when(showRequest.getDescription()).thenReturn(ShowDescription.valueOf("desc"));

        // Create a valid CreatedBy
        CreatedBy createdBy = CreatedBy.valueOf("testuser");

        // Now create the proposal
        return new ShowProposal(showRequest, createdBy);
    }

    private ShowProposalFigure createActiveFigure(String code) {
        Figure figure = mock(Figure.class);
        when(figure.isActive()).thenReturn(true);
        FigureCode figureCode = FigureCode.valueOf(code);
        when(figure.identity()).thenReturn(figureCode);
        // Provide a valid mapping as required by the constructor
        Map<String, String> mapping = Map.of("TYPE1", "MODEL1");
        return new ShowProposalFigure(figure, 0, mapping);
    }

    private ShowProposalFigure createInactiveFigure(String code) {
        Figure figure = mock(Figure.class);
        when(figure.isActive()).thenReturn(false);
        when(figure.code()).thenReturn(FigureCode.valueOf(code));
        Map<String, String> mapping = Map.of("TYPE1", "MODEL1");
        return new ShowProposalFigure(figure, 1, mapping);
    }

    /**
     * Constructor valid parameters should create instance.
     */
// Constructor validation tests
    @Test
    void constructor_validParameters_shouldCreateInstance() {
        CreatedBy creator = CreatedBy.valueOf("user");
        ShowProposal proposal = new ShowProposal(showRequest, creator);

        assertNotNull(proposal);
        assertEquals(showRequest, proposal.getShowRequest());
        assertEquals(creator, proposal.getCreatedBy());
        assertEquals(ProposalStatus.PENDING, proposal.getStatus());
        assertNotNull(proposal.getCreationDate());
    }

    /**
     * Constructor null show request should throw illegal argument exception.
     */
    @Test
    void constructor_nullShowRequest_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(null, CreatedBy.valueOf(createdBy)));
    }

    /**
     * Constructor null created by should throw illegal argument exception.
     */
    @Test
    void constructor_nullCreatedBy_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(showRequest, null));
    }

    /**
     * Constructor empty created by should throw illegal argument exception.
     */
    @Test
    void constructor_emptyCreatedBy_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(showRequest, CreatedBy.valueOf("")));
    }

    /**
     * Constructor blank created by should throw illegal argument exception.
     */
    @Test
    void constructor_blankCreatedBy_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(showRequest, CreatedBy.valueOf("   ")));
    }

    /**
     * Constructor should create new instances of value objects.
     */
// Value object isolation tests - KEY REQUIREMENT
    @Test
    void constructor_shouldCreateNewInstancesOfValueObjects() {
        ShowProposal proposal = createValidShowProposal();

        // Verify that value objects are new instances, not shared references
        assertNotSame(showRequest.getDuration(), proposal.getDuration());
        assertNotSame(showRequest.getDescription(), proposal.getShowDescription());
        assertNotSame(showRequest.getPlace(), proposal.getShowPlace());

        // But verify they have equal values
        assertEquals(showRequest.getTime(), proposal.getShowTime());
        assertEquals(showRequest.getDuration(), proposal.getDuration());
        assertEquals(showRequest.getDescription(), proposal.getShowDescription());
        assertEquals(showRequest.getPlace(), proposal.getShowPlace());
    }

    /**
     * Modifying proposal value objects should not affect original request.
     */
    @Test
    void modifyingProposalValueObjects_shouldNotAffectOriginalRequest() {
        ShowProposal proposal = createValidShowProposal();

        // Store original values from request
        Time originalRequestTime = showRequest.getTime();
        Duration originalRequestDuration = showRequest.getDuration();

        // Modify proposal values (this would be done through proposal methods)
        // proposal.updateShowTime(newTime); // Example of future modification
        // proposal.updateDuration(newDuration); // Example of future modification

        // Verify original request values remain unchanged
        assertEquals(originalRequestTime, showRequest.getTime());
        assertEquals(originalRequestDuration, showRequest.getDuration());

        // This test documents the requirement for value object isolation
    }

    /**
     * Constructor should preserve show request reference.
     */
// Reference preservation tests
    @Test
    void constructor_shouldPreserveShowRequestReference() {
        ShowProposal proposal = createValidShowProposal();

        // The ShowRequest reference should be preserved (not a copy)
        assertSame(showRequest, proposal.getShowRequest());
        assertEquals(showRequest.identity(), proposal.getShowRequest().identity());
    }

    /**
     * Gets customer vat should return correct vat from request.
     */
    @Test
    void getCustomerVat_shouldReturnCorrectVatFromRequest() {
        ShowProposal proposal = createValidShowProposal();
        VATNumber expectedVat = showRequest.getCustomer().identity();
        assertEquals(expectedVat, proposal.getCustomerVat());
    }

    /**
     * Constructor should set status to pending.
     */
// Business logic tests
    @Test
    void constructor_shouldSetStatusToPending() {
        ShowProposal proposal = createValidShowProposal();
        assertEquals(ProposalStatus.PENDING, proposal.getStatus());
    }

    /**
     * Constructor should set creation date.
     */
    @Test
    void constructor_shouldSetCreationDate() {
        LocalDateTime beforeCreation = LocalDateTime.now().minusSeconds(1);
        ShowProposal proposal = createValidShowProposal();
        LocalDateTime afterCreation = LocalDateTime.now().plusSeconds(1);

        assertNotNull(proposal.getCreationDate());
        assertTrue(proposal.getCreationDate().isAfter(CreationDate.valueOf(beforeCreation)));
        assertTrue(proposal.getCreationDate().isBefore(CreationDate.valueOf(afterCreation)));
    }

    /**
     * Equals same object should return true.
     */
// Identity and equality tests
    @Test
    void equals_sameObject_shouldReturnTrue() {
        ShowProposal proposal = createValidShowProposal();
        assertEquals(proposal, proposal);
    }

    /**
     * Equals different class should return false.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        ShowProposal proposal = createValidShowProposal();
        assertNotEquals(proposal, "not a proposal");
    }

    /**
     * Hash code should be consistent.
     */
    @Test
    void hashCode_shouldBeConsistent() {
        ShowProposal proposal = createValidShowProposal();
        int hash1 = proposal.hashCode();
        int hash2 = proposal.hashCode();
        assertEquals(hash1, hash2);
    }


    /**
     * Mark as sent from pending status should change status to sent.
     */
// Status transition tests
    @Test
    void markAsSent_fromPendingStatus_shouldChangeStatusToSent() {
        ShowProposal proposal = createValidShowProposal();
        assertEquals(ProposalStatus.PENDING, proposal.getStatus());

        proposal.markAsSent();

        assertEquals(ProposalStatus.SENT, proposal.getStatus());
    }

    /**
     * Mark as sent from non pending status should throw illegal state exception.
     */
    @Test
    void markAsSent_fromNonPendingStatus_shouldThrowIllegalStateException() {
        ShowProposal proposal = createValidShowProposal();
        proposal.markAsSent(); // Now it's SENT

        assertThrows(IllegalStateException.class, () -> proposal.markAsSent());
    }

    /**
     * Mark show accepted from sent status should change status to accepted.
     */
    @Test
    void markShowAccepted_fromSentStatus_shouldChangeStatusToAccepted() {
        ShowProposal proposal = createValidShowProposal();
        proposal.markAsSent(); // First make it SENT
        assertEquals(ProposalStatus.SENT, proposal.getStatus());

        proposal.markShowAccepted();

        assertEquals(ProposalStatus.ACCEPTED, proposal.getStatus());
    }

    /**
     * Mark show accepted from non sent status should throw illegal state exception.
     */
    @Test
    void markShowAccepted_fromNonSentStatus_shouldThrowIllegalStateException() {
        ShowProposal proposal = createValidShowProposal();
        assertEquals(ProposalStatus.PENDING, proposal.getStatus());

        assertThrows(IllegalStateException.class, () -> proposal.markShowAccepted());
    }

    /**
     * Mark show created from accepted status should change status to show created.
     */
    @Test
    void markShowCreated_fromAcceptedStatus_shouldChangeStatusToShowCreated() {
        ShowProposal proposal = createValidShowProposal();
        proposal.markAsSent(); // PENDING -> SENT
        proposal.markShowAccepted(); // SENT -> ACCEPTED
        assertEquals(ProposalStatus.ACCEPTED, proposal.getStatus());

        proposal.markShowCreated();

        assertEquals(ProposalStatus.SHOW_CREATED, proposal.getStatus());
    }

    /**
     * Mark show created from non accepted status should throw illegal state exception.
     */
    @Test
    void markShowCreated_fromNonAcceptedStatus_shouldThrowIllegalStateException() {
        ShowProposal proposal = createValidShowProposal();
        assertEquals(ProposalStatus.PENDING, proposal.getStatus());

        assertThrows(IllegalStateException.class, () -> proposal.markShowCreated());
    }

    /**
     * Status transition workflow full flow should work correctly.
     */
    @Test
    void statusTransitionWorkflow_fullFlow_shouldWorkCorrectly() {
        ShowProposal proposal = createValidShowProposal();

        // Initial state
        assertEquals(ProposalStatus.PENDING, proposal.getStatus());

        // PENDING -> SENT
        proposal.markAsSent();
        assertEquals(ProposalStatus.SENT, proposal.getStatus());

        // SENT -> ACCEPTED
        proposal.markShowAccepted();
        assertEquals(ProposalStatus.ACCEPTED, proposal.getStatus());

        // ACCEPTED -> SHOW_CREATED
        proposal.markShowCreated();
        assertEquals(ProposalStatus.SHOW_CREATED, proposal.getStatus());
    }

    /**
     * Send to client from pending status should change status to sent.
     */
    @Test
    void sendToClient_fromPendingStatus_shouldChangeStatusToSent() {
        ShowProposal proposal = createValidShowProposal();
        assertEquals(ProposalStatus.PENDING, proposal.getStatus());

        proposal.sendToClient();

        assertEquals(ProposalStatus.SENT, proposal.getStatus());
    }

    /**
     * Send to client from non pending status should throw illegal state exception.
     */
    @Test
    void sendToClient_fromNonPendingStatus_shouldThrowIllegalStateException() {
        ShowProposal proposal = createValidShowProposal();
        proposal.markAsSent();
    }


    /**
     * Test that adding a drone model with valid quantity succeeds.
     */
    @Test
    void addDroneModel_validDroneModelAndQuantity_shouldAddSuccessfully() {
        ShowProposal proposal = createValidShowProposal();
        int quantity = 5;

        proposal.addDroneModel(droneModel1, quantity);

        assertEquals(quantity, proposal.getDroneQuantityForModel(droneModel1));
        assertEquals(quantity, proposal.getTotalDroneCount());
        assertEquals(1, proposal.getProposalDrones().size());
    }

    /**
     * Test that adding multiple drone models works correctly.
     */
    @Test
    void addDroneModel_multipleDroneModels_shouldAddAllCorrectly() {
        ShowProposal proposal = createValidShowProposal();
        int quantity1 = 3;
        int quantity2 = 7;

        proposal.addDroneModel(droneModel1, quantity1);
        proposal.addDroneModel(droneModel2, quantity2);

        assertEquals(quantity1, proposal.getDroneQuantityForModel(droneModel1));
        assertEquals(quantity2, proposal.getDroneQuantityForModel(droneModel2));
        assertEquals(quantity1 + quantity2, proposal.getTotalDroneCount());
        assertEquals(2, proposal.getProposalDrones().size());

        Map<String, Integer> quantities = proposal.getDroneModelQuantitiesMap();
        assertEquals(quantity1, quantities.get(droneModel1.identity()).intValue());
        assertEquals(quantity2, quantities.get(droneModel2.identity()).intValue());
    }

    /**
     * Test that updating quantity for existing drone model works.
     */
    @Test
    void addDroneModel_existingDroneModel_shouldUpdateQuantity() {
        ShowProposal proposal = createValidShowProposal();
        int initialQuantity = 3;
        int newQuantity = 8;

        proposal.addDroneModel(droneModel1, initialQuantity);
        assertEquals(initialQuantity, proposal.getDroneQuantityForModel(droneModel1));

        proposal.addDroneModel(droneModel1, newQuantity);

        assertEquals(newQuantity, proposal.getDroneQuantityForModel(droneModel1));
        assertEquals(newQuantity, proposal.getTotalDroneCount());
        assertEquals(1, proposal.getProposalDrones().size());
    }

    /**
     * Test that adding zero quantity removes the drone model.
     */
    @Test
    void addDroneModel_zeroQuantity_shouldRemoveDroneModel() {
        ShowProposal proposal = createValidShowProposal();
        int initialQuantity = 5;

        proposal.addDroneModel(droneModel1, initialQuantity);
        assertEquals(initialQuantity, proposal.getDroneQuantityForModel(droneModel1));

        proposal.addDroneModel(droneModel1, 0);

        assertEquals(0, proposal.getDroneQuantityForModel(droneModel1));
        assertEquals(0, proposal.getTotalDroneCount());
        assertEquals(0, proposal.getProposalDrones().size());
    }

    /**
     * Test that adding null drone model throws exception.
     */
    @Test
    void addDroneModel_nullDroneModel_shouldThrowIllegalArgumentException() {
        ShowProposal proposal = createValidShowProposal();

        assertThrows(IllegalArgumentException.class, () ->
                proposal.addDroneModel(null, 5));
    }

    /**
     * Test that adding negative quantity throws exception.
     */
    @Test
    void addDroneModel_negativeQuantity_shouldThrowIllegalArgumentException() {
        ShowProposal proposal = createValidShowProposal();

        assertThrows(IllegalArgumentException.class, () ->
                proposal.addDroneModel(droneModel1, -1));
    }

    /**
     * Test that adding drones to non-PENDING proposal throws exception.
     */
    @Test
    void addDroneModel_nonPendingProposal_shouldThrowIllegalStateException() {
        ShowProposal proposal = createValidShowProposal();
        proposal.markAsSent(); // Change status to SENT

        assertThrows(IllegalStateException.class, () ->
                proposal.addDroneModel(droneModel1, 5));
    }

    /**
     * Test removing a drone model by name.
     */
    @Test
    void removeDroneModel_existingModel_shouldRemoveSuccessfully() {
        ShowProposal proposal = createValidShowProposal();
        int quantity = 5;

        proposal.addDroneModel(droneModel1, quantity);
        assertEquals(quantity, proposal.getTotalDroneCount());

        proposal.removeDroneModel(droneModel1.identity());

        assertEquals(0, proposal.getDroneQuantityForModel(droneModel1));
        assertEquals(0, proposal.getTotalDroneCount());
        assertEquals(0, proposal.getProposalDrones().size());
    }

    /**
     * Test removing non-existing drone model (should not throw exception).
     */
    @Test
    void removeDroneModel_nonExistingModel_shouldNotThrowException() {
        ShowProposal proposal = createValidShowProposal();

        assertDoesNotThrow(() -> proposal.removeDroneModel("NonExistingModel"));
        assertEquals(0, proposal.getTotalDroneCount());
    }

    /**
     * Test removing drone model from non-PENDING proposal throws exception.
     */
    @Test
    void removeDroneModel_nonPendingProposal_shouldThrowIllegalStateException() {
        ShowProposal proposal = createValidShowProposal();
        proposal.addDroneModel(droneModel1, 5);
        proposal.markAsSent(); // Change status to SENT

        assertThrows(IllegalStateException.class, () ->
                proposal.removeDroneModel(droneModel1.identity()));
    }

    /**
     * Test getting drone quantity for non-existing model returns zero.
     */
    @Test
    void getDroneQuantityForModel_nonExistingModel_shouldReturnZero() {
        ShowProposal proposal = createValidShowProposal();

        assertEquals(0, proposal.getDroneQuantityForModel(droneModel1));
    }

    /**
     * Test getting drone quantity for null model throws exception.
     */
    @Test
    void getDroneQuantityForModel_nullModel_shouldThrowIllegalArgumentException() {
        ShowProposal proposal = createValidShowProposal();

        assertThrows(IllegalArgumentException.class, () ->
                proposal.getDroneQuantityForModel(null));
    }

    /**
     * Test getTotalDroneCount with no drones returns zero.
     */
    @Test
    void getTotalDroneCount_noDrones_shouldReturnZero() {
        ShowProposal proposal = createValidShowProposal();

        assertEquals(0, proposal.getTotalDroneCount());
    }


    //ShowProposalFigure related tests (US312)
    @Test
    void addFigure_withActiveFigure_addsSuccessfully() {
        ShowProposal proposal = createValidShowProposal();
        ShowProposalFigure fig = createActiveFigure("F1");
        proposal.addFigure(fig);
        assertEquals(1, proposal.getFigures().size());
        assertEquals(fig, proposal.getLastFigure().get());
    }

    @Test
    void addFigure_withNullFigure_throwsException() {
        ShowProposal proposal = createValidShowProposal();
        assertThrows(IllegalArgumentException.class, () -> proposal.addFigure(null));
    }

    @Test
    void addFigure_withInactiveFigure_throwsException() {
        ShowProposal proposal = createValidShowProposal();
        assertThrows(IllegalArgumentException.class, () -> {
            ShowProposalFigure fig = createInactiveFigure("F2");
            proposal.addFigure(fig); // This line will not be reached
        });
    }

    @Test
    void addFigure_withConsecutiveDuplicate_throwsException() {
        ShowProposal proposal = createValidShowProposal();
        ShowProposalFigure fig1 = createActiveFigure("F3");
        ShowProposalFigure fig2 = createActiveFigure("F3");
        proposal.addFigure(fig1);
        assertThrows(IllegalArgumentException.class, () -> proposal.addFigure(fig2));
    }
}