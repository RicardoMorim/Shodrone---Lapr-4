package eapli.shodrone.showproposal.domain;

import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.showrequest.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for ShowProposal entity (US310 and US315)
 * Tests for ShowProposal entity (US310 and US312)
 */
class ShowProposalTest {

    private Customer customer;
    private ShowRequest showRequest;
    private ExclusivityRequirements exclusivityContract;
    private String createdBy;
    private CreatedBy createdByInstance;

    private static final LocalDate DUMMY_DATE = LocalDate.of(2025, 1, 1);
    private static final String CREATED_BY_USER = "test.user@company.com";

    @BeforeEach
    void setUp() {
        customer = new Customer(
                VATNumber.valueOf("PT123456789"),
                Address.valueOf("Street", "City", "1234-567", "Country")
        );

        Place place = Place.valueOf("Test Street", "Test City", "1234-567", "Test Country");
        Time time = Time.valueOf(LocalTime.of(10, 0).atDate(DUMMY_DATE));
        RequestedDroneCount requestedDroneCount = RequestedDroneCount.valueOf(10);
        Duration duration = Duration.valueOf(60);
        ShowDescription description = ShowDescription.valueOf("Test Show");
        ExclusivityRequirements exclusivityRequirements = ExclusivityRequirements.valueOf("Standard exclusivity");
        createdByInstance = CreatedBy.valueOf(CREATED_BY_USER);

        showRequest = new ShowRequest(customer, place, time, requestedDroneCount, duration, description, exclusivityRequirements);
        exclusivityContract = ExclusivityRequirements.valueOf("Standard contract terms");
        createdBy = "test.user@company.com";
    }

    private ShowProposal createValidShowProposal() {
        CreatedBy creator = CreatedBy.valueOf("test.user@company.com");
        return new ShowProposal(showRequest, creator);
    }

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
    @Test
    void constructor_nullShowRequest_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(null, CreatedBy.valueOf(createdBy)));
    }

    @Test
    void constructor_nullCreatedBy_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(showRequest, null));
    }

    @Test
    void constructor_emptyCreatedBy_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(showRequest, CreatedBy.valueOf("")));
    }

    @Test
    void constructor_blankCreatedBy_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(showRequest, CreatedBy.valueOf("   ")));
    }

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

    // Reference preservation tests
    @Test
    void constructor_shouldPreserveShowRequestReference() {
        ShowProposal proposal = createValidShowProposal();

        // The ShowRequest reference should be preserved (not a copy)
        assertSame(showRequest, proposal.getShowRequest());
        assertEquals(showRequest.identity(), proposal.getShowRequest().identity());
    }

    @Test
    void getCustomerVat_shouldReturnCorrectVatFromRequest() {
        ShowProposal proposal = createValidShowProposal();
        VATNumber expectedVat = showRequest.getCustomer().identity();
        assertEquals(expectedVat, proposal.getCustomerVat());
    }

    // Business logic tests
    @Test
    void constructor_shouldSetStatusToPending() {
        ShowProposal proposal = createValidShowProposal();
        assertEquals(ProposalStatus.PENDING, proposal.getStatus());
    }

    @Test
    void constructor_shouldSetCreationDate() {
        LocalDateTime beforeCreation = LocalDateTime.now().minusSeconds(1);
        ShowProposal proposal = createValidShowProposal();
        LocalDateTime afterCreation = LocalDateTime.now().plusSeconds(1);

        assertNotNull(proposal.getCreationDate());
        assertTrue(proposal.getCreationDate().isAfter(CreationDate.valueOf(beforeCreation)));
        assertTrue(proposal.getCreationDate().isBefore(CreationDate.valueOf(afterCreation)));
    }

    // Identity and equality tests
    @Test
    void equals_sameObject_shouldReturnTrue() {
        ShowProposal proposal = createValidShowProposal();
        assertEquals(proposal, proposal);
    }

    @Test
    void equals_differentClass_shouldReturnFalse() {
        ShowProposal proposal = createValidShowProposal();
        assertNotEquals(proposal, "not a proposal");
    }

    @Test
    void hashCode_shouldBeConsistent() {
        ShowProposal proposal = createValidShowProposal();
        int hash1 = proposal.hashCode();
        int hash2 = proposal.hashCode();
        assertEquals(hash1, hash2);
    }


    // Status transition tests
    @Test
    void markAsSent_fromPendingStatus_shouldChangeStatusToSent() {
        ShowProposal proposal = createValidShowProposal();
        assertEquals(ProposalStatus.PENDING, proposal.getStatus());

        proposal.markAsSent();

        assertEquals(ProposalStatus.SENT, proposal.getStatus());
    }

    @Test
    void markAsSent_fromNonPendingStatus_shouldThrowIllegalStateException() {
        ShowProposal proposal = createValidShowProposal();
        proposal.markAsSent(); // Now it's SENT

        assertThrows(IllegalStateException.class, () -> proposal.markAsSent());
    }

    @Test
    void markShowAccepted_fromSentStatus_shouldChangeStatusToAccepted() {
        ShowProposal proposal = createValidShowProposal();
        proposal.markAsSent(); // First make it SENT
        assertEquals(ProposalStatus.SENT, proposal.getStatus());

        proposal.markShowAccepted();

        assertEquals(ProposalStatus.ACCEPTED, proposal.getStatus());
    }

    @Test
    void markShowAccepted_fromNonSentStatus_shouldThrowIllegalStateException() {
        ShowProposal proposal = createValidShowProposal();
        assertEquals(ProposalStatus.PENDING, proposal.getStatus());

        assertThrows(IllegalStateException.class, () -> proposal.markShowAccepted());
    }

    @Test
    void markShowCreated_fromAcceptedStatus_shouldChangeStatusToShowCreated() {
        ShowProposal proposal = createValidShowProposal();
        proposal.markAsSent(); // PENDING -> SENT
        proposal.markShowAccepted(); // SENT -> ACCEPTED
        assertEquals(ProposalStatus.ACCEPTED, proposal.getStatus());

        proposal.markShowCreated();

        assertEquals(ProposalStatus.SHOW_CREATED, proposal.getStatus());
    }

    @Test
    void markShowCreated_fromNonAcceptedStatus_shouldThrowIllegalStateException() {
        ShowProposal proposal = createValidShowProposal();
        assertEquals(ProposalStatus.PENDING, proposal.getStatus());

        assertThrows(IllegalStateException.class, () -> proposal.markShowCreated());
    }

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

    @Test
    void sendToClient_fromPendingStatus_shouldChangeStatusToSent() {
        ShowProposal proposal = createValidShowProposal();
        assertEquals(ProposalStatus.PENDING, proposal.getStatus());

        proposal.sendToClient();

        assertEquals(ProposalStatus.SENT, proposal.getStatus());
    }

    @Test
    void sendToClient_fromNonPendingStatus_shouldThrowIllegalStateException() {
        ShowProposal proposal = createValidShowProposal();
        proposal.markAsSent(); // Now it's SENT

        assertThrows(IllegalStateException.class, () -> proposal.sendToClient());
    }

    /* ShowProposalFigure related tests (US312)
    @Test
    void addFigure_validActiveFigureWithCompleteMapping_shouldAddSuccessfully() {
        Map<String, String> mapping = Map.of("TYPE1", "MODEL1", "TYPE2", "MODEL2");
        ShowProposalFigure proposalFigure = new ShowProposalFigure(activeFigure, 1, mapping);

        proposal.addFigure(proposalFigure);

        assertEquals(1, proposal.getFigures().size());
        assertEquals(activeFigure, proposal.getFigures().get(0).getFigure());
    }

    @Test
    void addFigure_inactiveFigure_shouldThrowException() {
        Map<String, String> mapping = Map.of("TYPE1", "MODEL1");
        assertThrows(IllegalArgumentException.class, () -> {
            ShowProposalFigure proposalFigure = new ShowProposalFigure(inactiveFigure, 1, mapping);
            proposal.addFigure(proposalFigure);
        });
    }

    @Test
    void addFigure_sameFigureTwiceConsecutively_shouldThrowException() {
        Map<String, String> mapping = Map.of("TYPE1", "MODEL1");
        ShowProposalFigure proposalFigure1 = new ShowProposalFigure(activeFigure, 1, mapping);
        ShowProposalFigure proposalFigure2 = new ShowProposalFigure(activeFigure, 2, mapping);

        proposal.addFigure(proposalFigure1);
        assertThrows(IllegalArgumentException.class, () -> proposal.addFigure(proposalFigure2));
    }

    @Test
    void addFigure_incompleteMapping_shouldThrowException() {
        Map<String, String> incompleteMapping = Map.of(); // Empty mapping
        assertThrows(IllegalArgumentException.class, () -> {
            ShowProposalFigure proposalFigure = new ShowProposalFigure(activeFigure, 1, incompleteMapping);
            proposal.addFigure(proposalFigure);
        });
    }*/
}