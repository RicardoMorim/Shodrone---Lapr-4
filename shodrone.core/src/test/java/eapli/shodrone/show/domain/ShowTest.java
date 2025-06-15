package eapli.shodrone.show.domain;

import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.CustomerName;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.showproposal.domain.CreatedBy;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showrequest.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Show} entity.
 * <p>
 * This test class validates the correct behavior of the Show domain entity,
 * including constructor validation, value copying from ShowProposal,
 * identity management, and equality/comparison operations.
 * </p>
 * <p>
 * The tests ensure that Show entities are properly created from accepted
 * ShowProposal instances and that all business rules are enforced.
 * </p>
 */
class ShowTest {

    private ShowProposal validProposal;
    private ShowProposal proposalWithDifferentDetails;
    private Customer customer;
    private ShowRequest showRequest;
    private DroneModel droneModel;

    /**
     * Sets up test fixtures before each test method execution.
     * <p>
     * Creates:
     * <ul>
     *     <li>A valid customer with address and VAT number</li>
     *     <li>A show request with all required details</li>
     *     <li>A valid show proposal in ACCEPTED state with drones assigned</li>
     *     <li>An alternative proposal with different details for comparison tests</li>
     * </ul>
     * </p>
     * <p>
     * The proposals are progressed through their lifecycle (SENT → ACCEPTED)
     * to ensure they are in a valid state for Show creation.
     * </p>
     */
    @BeforeEach
    void setUp() {
        Address addr = new Address("Main Street", "Showville", "12345", "CountryX");
        VATNumber vatNumber = VATNumber.valueOf("PT123456789");

        customer = new Customer(vatNumber, addr, CustomerName.valueOf("John Doe"));
        showRequest = new ShowRequest(
                customer,
                Place.valueOf("Main Street", "Showville", "12345", "CountryX"),
                Time.valueOf(LocalDateTime.of(2025, 10, 20, 19, 0)),
                RequestedDroneCount.valueOf(50),
                Duration.valueOf(30),
                ShowDescription.valueOf("A grand spectacle"),
                ExclusivityRequirements.valueOf("No exclusivity")
        );
        CreatedBy createdBy = CreatedBy.valueOf("user@shodrone.com");
        droneModel = new DroneModel("DJI-Mavic 3");

        validProposal = new ShowProposal(showRequest, createdBy);
        validProposal.addDroneModel(droneModel, 10); // Add some drones to get a total count
        // Simulate proposal progression to be accepted
        validProposal.markAsSent();
        validProposal.markShowAccepted();


        // For testing sameAs with different proposal details
        ShowRequest anotherShowRequest = new ShowRequest(
                customer,
                Place.valueOf("Second Avenue", "Metropolis", "54321", "CountryY"),
                Time.valueOf(LocalDateTime.of(2026, 11, 21, 20, 0)),
                RequestedDroneCount.valueOf(75),
                Duration.valueOf(45),
                ShowDescription.valueOf("An even grander spectacle"),
                ExclusivityRequirements.valueOf("Full exclusivity")
        );
        proposalWithDifferentDetails = new ShowProposal(anotherShowRequest, createdBy);
        proposalWithDifferentDetails.addDroneModel(new DroneModel("Autel Evo II"), 15);
        proposalWithDifferentDetails.markAsSent();
        proposalWithDifferentDetails.markShowAccepted();

    }

    /**
     * Tests that a Show can be created from a valid ShowProposal and that all
     * fields are correctly copied from the proposal to the show.
     * <p>
     * This test validates the main constructor behavior and ensures that the
     * Show entity properly inherits all necessary data from its originating proposal.
     * </p>
     */
    @Test
    void constructor_validProposal_shouldCreateInstanceAndCopyFields() {
        Show show = new Show(validProposal);

        assertNotNull(show);
        assertEquals(validProposal, show.getOriginatingProposal());
        assertEquals(validProposal.getShowPlace(), show.getPlace());
        assertEquals(validProposal.getShowTime(), show.getShowTime());
        assertEquals(validProposal.getTotalDroneCount(), show.getDroneCount().value());
        assertEquals(validProposal.getDuration(), show.getDuration());
        assertEquals(validProposal.getShowDescription(), show.getShowDescription());
        assertEquals(validProposal.getExclusivityContract(), show.getExclusivityContract());
    }

    /**
     * Tests that the constructor properly validates input by throwing an
     * IllegalArgumentException when a null proposal is provided.
     * <p>
     * This ensures defensive programming practices and prevents invalid
     * Show instances from being created.
     * </p>
     */
    @Test
    void constructor_nullProposal_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Show(null));
    }

    /**
     * Tests that a newly created Show has a null identity until it is persisted.
     * <p>
     * This validates the JPA entity lifecycle behavior where the ID is generated
     * upon persistence, not at object creation time.
     * </p>
     */
    @Test
    void identity_newShow_shouldBeNullUntilPersisted() {
        Show show = new Show(validProposal);
        // The Show's ID is generated by JPA, so it will be null before persistence.
        assertNull(show.identity());
    }

    /**
     * Tests the reflexive property of equals: an object should be equal to itself.
     * <p>
     * This is a fundamental requirement of the equals contract.
     * </p>
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        Show show = new Show(validProposal);
        assertTrue(show.equals(show));
    }

    /**
     * Tests that equals returns false when compared with null.
     * <p>
     * This validates the null-safety requirement of the equals contract.
     * </p>
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        Show show = new Show(validProposal);
        assertFalse(show.equals(null));
    }

    /**
     * Tests that equals returns false when compared with objects of different classes.
     * <p>
     * This validates the type-safety requirement of the equals contract.
     * </p>
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        Show show = new Show(validProposal);
        assertFalse(show.equals(new Object()));
    }

    /**
     * Tests that hashCode returns consistent values across multiple calls.
     * <p>
     * This validates the consistency requirement of the hashCode contract:
     * multiple invocations of hashCode on the same object should return
     * the same value during the object's lifetime.
     * </p>
     */
    @Test
    void hashCode_consistency_multipleCallsReturnSame() {
        Show show = new Show(validProposal);
        int initialHashCode = show.hashCode();
        assertEquals(initialHashCode, show.hashCode());
        assertEquals(initialHashCode, show.hashCode());
    }

    /**
     * Tests the reflexive property of sameAs: an object should be the same as itself.
     * <p>
     * This validates the domain-specific equality comparison method.
     * </p>
     */
    @Test
    void sameAs_sameInstance_shouldReturnTrue() {
        Show show = new Show(validProposal);
        assertTrue(show.sameAs(show));
    }

    /**
     * Tests that sameAs returns false when compared with null.
     * <p>
     * This validates the null-safety of the domain-specific equality method.
     * </p>
     */
    @Test
    void sameAs_nullObject_shouldReturnFalse() {
        Show show = new Show(validProposal);
        assertFalse(show.sameAs(null));
    }

    /**
     * Tests that sameAs returns false when compared with objects of different classes.
     * <p>
     * This validates the type-safety of the domain-specific equality method.
     * </p>
     */
    @Test
    void sameAs_differentClass_shouldReturnFalse() {
        Show show = new Show(validProposal);
        assertFalse(show.sameAs(new Object()));
    }

    /**
     * Tests that getOriginatingProposal returns the ShowProposal used to create the Show.
     * <p>
     * This validates the traceability between a Show and its originating proposal,
     * which is important for audit and business logic purposes.
     * </p>
     */
    @Test
    void getOriginatingProposal_shouldReturnCorrectProposal() {
        Show show = new Show(validProposal);
        assertEquals(validProposal, show.getOriginatingProposal());
    }

    /**
     * Tests that getPlace returns the correct place copied from the originating proposal.
     * <p>
     * Validates that Show properly inherits location information from its proposal.
     * </p>
     */
    @Test
    void getPlace_shouldReturnCorrectPlaceFromProposal() {
        Show show = new Show(validProposal);
        assertEquals(validProposal.getShowPlace(), show.getPlace());
    }

    /**
     * Tests that getShowTime returns the correct time copied from the originating proposal.
     * <p>
     * Validates that Show properly inherits timing information from its proposal.
     * </p>
     */
    @Test
    void getShowTime_shouldReturnCorrectTimeFromProposal() {
        Show show = new Show(validProposal);
        assertEquals(validProposal.getShowTime(), show.getShowTime());
    }

    /**
     * Tests that getDuration returns the correct duration copied from the originating proposal.
     * <p>
     * Validates that Show properly inherits duration information from its proposal.
     * </p>
     */
    @Test
    void getDuration_shouldReturnCorrectDurationFromProposal() {
        Show show = new Show(validProposal);
        assertEquals(validProposal.getDuration(), show.getDuration());
    }

    /**
     * Tests that getShowDescription returns the correct description copied from the originating proposal.
     * <p>
     * Validates that Show properly inherits description information from its proposal.
     * </p>
     */
    @Test
    void getShowDescription_shouldReturnCorrectDescriptionFromProposal() {
        Show show = new Show(validProposal);
        assertEquals(validProposal.getShowDescription(), show.getShowDescription());
    }

    /**
     * Tests that getExclusivityContract returns the correct contract copied from the originating proposal.
     * <p>
     * Validates that Show properly inherits exclusivity requirements from its proposal.
     * </p>
     */
    @Test
    void getExclusivityContract_shouldReturnCorrectContractFromProposal() {
        Show show = new Show(validProposal);
        assertEquals(validProposal.getExclusivityContract(), show.getExclusivityContract());
    }
}