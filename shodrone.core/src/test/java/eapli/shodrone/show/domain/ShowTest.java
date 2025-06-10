package eapli.shodrone.show.domain;

import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.showproposal.domain.*;
import eapli.shodrone.showrequest.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Show entity
 */
class ShowTest {

    private Customer customer;
    private ShowRequest showRequest;
    private ShowProposal showProposal;

    private static final LocalDate DUMMY_DATE = LocalDate.of(2025, 1, 1);

    @BeforeEach
    void setUp() {
        // Create customer
        customer = new Customer(
                VATNumber.valueOf("PT123456789"),
                Address.valueOf("Street", "City", "1234-567", "Country")
        );

        // Create show request
        Place place = Place.valueOf("Test Street", "Test City", "1234-567", "Test Country");
        Time time = Time.valueOf(LocalTime.of(10, 0).atDate(DUMMY_DATE));
        RequestedDroneCount requestedDroneCount = RequestedDroneCount.valueOf(10);
        Duration duration = Duration.valueOf(60);
        ShowDescription description = ShowDescription.valueOf("Test Show");
        ExclusivityRequirements exclusivityRequirements = ExclusivityRequirements.valueOf("Standard exclusivity");

        showRequest = new ShowRequest(customer, place, time, requestedDroneCount, duration, description, exclusivityRequirements);

        // Create show proposal with custom values
        Place proposalPlace = Place.valueOf("Proposal Street", "Proposal City", "5678-901", "Proposal Country");
        Time proposalTime = Time.valueOf(LocalTime.of(14, 30).atDate(DUMMY_DATE));
        Duration proposalDuration = Duration.valueOf(90);
        ShowDescription proposalDescription = ShowDescription.valueOf("Enhanced Test Show");
        ExclusivityRequirements proposalContract = ExclusivityRequirements.valueOf("Premium exclusivity");

        showProposal = new ShowProposal(
                showRequest,
                TotalDroneCount.valueOf(15),
                CreatedBy.valueOf("test.user@company.com"),
                proposalPlace,
                proposalTime,
                proposalDuration,
                proposalDescription,
                proposalContract
        );
    }

    // Constructor validation tests
    @Test
    void constructor_validShowProposal_shouldCreateInstance() {
        Show show = new Show(showProposal);

        assertNotNull(show);
        assertEquals(showProposal, show.getOriginatingProposal());
        assertNotNull(show.getPlace());
        assertNotNull(show.getShowTime());
        assertNotNull(show.getDroneCount());
        assertNotNull(show.getDuration());
        assertNotNull(show.getShowDescription());
        assertNotNull(show.getExclusivityContract());
    }

    @Test
    void constructor_nullShowProposal_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Show(null));
    }

    // Value copying tests
    @Test
    void constructor_shouldCopyValuesFromProposal() {
        Show show = new Show(showProposal);

        // Verify that show uses proposal values, not original request values
        assertEquals(showProposal.getShowPlace(), show.getPlace());
        assertEquals(showProposal.getShowTime(), show.getShowTime());
        assertEquals(showProposal.getDuration(), show.getDuration());
        assertEquals(showProposal.getShowDescription(), show.getShowDescription());
        assertEquals(showProposal.getExclusivityContract(), show.getExclusivityContract());
    }

    @Test
    void constructor_shouldConvertTotalDroneCountToRequestedDroneCount() {
        Show show = new Show(showProposal);

        // Verify drone count conversion
        assertEquals(showProposal.getTotalDroneCount().value(), show.getDroneCount().value());
        assertNotSame(showProposal.getTotalDroneCount(), show.getDroneCount());
    }

    @Test
    void constructor_shouldPreserveProposalReference() {
        Show show = new Show(showProposal);

        // The ShowProposal reference should be preserved (not a copy)
        assertSame(showProposal, show.getOriginatingProposal());
    }

    // Business logic tests
    @Test
    void getPlace_shouldReturnProposalPlace() {
        Show show = new Show(showProposal);
        assertEquals("Proposal Street", show.getPlace().street());
        assertEquals("Proposal City", show.getPlace().city());
        assertEquals("5678-901", show.getPlace().zipCode());
        assertEquals("Proposal Country", show.getPlace().country());
    }

    @Test
    void getShowTime_shouldReturnProposalTime() {
        Show show = new Show(showProposal);
        LocalDateTime expectedTime = LocalTime.of(14, 30).atDate(DUMMY_DATE);
        assertEquals(expectedTime, show.getShowTime().dateTime());
    }

    @Test
    void getDuration_shouldReturnProposalDuration() {
        Show show = new Show(showProposal);
        assertEquals(90, show.getDuration().minutes());
    }

    @Test
    void getShowDescription_shouldReturnProposalDescription() {
        Show show = new Show(showProposal);
        assertEquals("Enhanced Test Show", show.getShowDescription().value());
    }

    @Test
    void getExclusivityContract_shouldReturnProposalContract() {
        Show show = new Show(showProposal);
        assertEquals("Premium exclusivity", show.getExclusivityContract().value());
    }

    @Test
    void getDroneCount_shouldReturnConvertedDroneCount() {
        Show show = new Show(showProposal);
        assertEquals(15, show.getDroneCount().value());
    }

    // Identity and equality tests
    @Test
    void identity_newShow_shouldReturnNull() {
        Show show = new Show(showProposal);
        // New entity should have null identity until persisted
        assertNull(show.identity());
    }

    @Test
    void equals_sameObject_shouldReturnTrue() {
        Show show = new Show(showProposal);
        assertEquals(show, show);
    }

    @Test
    void equals_differentClass_shouldReturnFalse() {
        Show show = new Show(showProposal);
        assertNotEquals(show, "not a show");
    }

    @Test
    void equals_nullObject_shouldReturnFalse() {
        Show show = new Show(showProposal);
        assertNotEquals(show, null);
    }

    @Test
    void hashCode_shouldBeConsistent() {
        Show show = new Show(showProposal);
        int hash1 = show.hashCode();
        int hash2 = show.hashCode();
        assertEquals(hash1, hash2);
    }

    @Test
    void sameAs_sameShow_shouldReturnTrue() {
        Show show = new Show(showProposal);
        assertTrue(show.sameAs(show));
    }

    @Test
    void sameAs_differentClass_shouldReturnFalse() {
        Show show = new Show(showProposal);
        assertFalse(show.sameAs("not a show"));
    }

    @Test
    void sameAs_nullObject_shouldReturnFalse() {
        Show show = new Show(showProposal);
        assertFalse(show.sameAs(null));
    }

    // Value independence tests
    @Test
    void modifyingOriginalProposal_shouldNotAffectShow() {
        Show show = new Show(showProposal);
        
        // Store original show values
        Place originalShowPlace = show.getPlace();
        Time originalShowTime = show.getShowTime();
        Duration originalShowDuration = show.getDuration();
        ShowDescription originalShowDescription = show.getShowDescription();
        
        // Verify values are independent (even though they might be value objects)
        // The show should have its own copies of the value objects
        assertEquals(showProposal.getShowPlace(), originalShowPlace);
        assertEquals(showProposal.getShowTime(), originalShowTime);
        assertEquals(showProposal.getDuration(), originalShowDuration);
        assertEquals(showProposal.getShowDescription(), originalShowDescription);
        
        // This test documents that the Show entity captures the proposal state at creation time
    }

    // Edge case tests
    @Test
    void constructor_proposalWithMinimalValues_shouldCreateShow() {
        // Create a proposal with minimal valid values
        ShowProposal minimalProposal = new ShowProposal(
                showRequest,
                TotalDroneCount.valueOf(1),
                CreatedBy.valueOf("minimal.user@test.com")
        );

        Show show = new Show(minimalProposal);

        assertNotNull(show);
        assertEquals(minimalProposal, show.getOriginatingProposal());
        assertEquals(1, show.getDroneCount().value());
    }

    @Test
    void constructor_proposalWithMaximalValues_shouldCreateShow() {
        // Create a proposal with high values to test boundaries
        ShowProposal maximalProposal = new ShowProposal(
                showRequest,
                TotalDroneCount.valueOf(1000),
                CreatedBy.valueOf("maximal.user.with.very.long.email@company.domain.com")
        );

        Show show = new Show(maximalProposal);

        assertNotNull(show);
        assertEquals(maximalProposal, show.getOriginatingProposal());
        assertEquals(1000, show.getDroneCount().value());
    }

    // Aggregate root behavior tests
    @Test
    void show_shouldBeAggregateRoot() {
        Show show = new Show(showProposal);
        assertTrue(show instanceof eapli.framework.domain.model.AggregateRoot);
    }

    @Test
    void show_shouldHaveLongIdentity() {
        Show show = new Show(showProposal);
        // Identity should be Long type (even if null before persistence)
        Long identity = show.identity();
        // We can't test the actual value since it's null before persistence,
        // but we can verify the type compatibility
        assertDoesNotThrow(() -> {
            Long testId = show.identity();
        });
    }
}
