package eapli.shodrone.showrequest.domain;

import eapli.shodrone.customer.domain.*;
import eapli.shodrone.figure.domain.FigureCode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ShowRequestTest {

    private Customer customer;
    private Place place;
    private Time time;
    private RequestedDroneCount requestedDroneCount;
    private Duration duration;
    private ShowDescription description;
    private ExclusivityRequirements exclusivityRequirements;
    private Set<FigureCode> selectedFigures;

    private static final LocalDate DUMMY_DATE = LocalDate.of(2025, 1, 1); // Define a dummy date

    @BeforeEach
    void setUp() {
        customer = new Customer(
                VATNumber.valueOf("PT123456789"),
                Address.valueOf("Street", "City", "1234-567", "Country")
        );
        place = Place.valueOf("Test Street", "Test City", "1234-567", "Test Country");
        // Corrected Time initialization
        time = Time.valueOf(LocalTime.of(10, 0).atDate(DUMMY_DATE));
        requestedDroneCount = RequestedDroneCount.valueOf(10);
        duration = Duration.valueOf(60);
        description = ShowDescription.valueOf("Test Show");
        exclusivityRequirements = ExclusivityRequirements.valueOf("None");
        selectedFigures = new HashSet<>();
        selectedFigures.add(FigureCode.valueOf("FIG001"));
    }

    private ShowRequest createValidShowRequest() {
        return new ShowRequest(customer, place, time, requestedDroneCount, duration, description, exclusivityRequirements);
    }

    private ShowRequest createValidShowRequestWithoutFigures() {
        return new ShowRequest(customer, place, time, requestedDroneCount, duration, description, exclusivityRequirements);
    }


    @Test
    void constructor_nullCustomer_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequest(null, place, time, requestedDroneCount, duration, description, exclusivityRequirements, selectedFigures));
    }

    @Test
    void constructor_nullPlace_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequest(customer, null, time, requestedDroneCount, duration, description, exclusivityRequirements, selectedFigures));
    }

    @Test
    void constructor_nullTime_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequest(customer, place, null, requestedDroneCount, duration, description, exclusivityRequirements, selectedFigures));
    }

    @Test
    void constructor_nullRequestedDroneCount_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequest(customer, place, time, null, duration, description, exclusivityRequirements, selectedFigures));
    }

    @Test
    void constructor_nullDuration_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequest(customer, place, time, requestedDroneCount, null, description, exclusivityRequirements, selectedFigures));
    }

    @Test
    void constructor_nullDescription_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequest(customer, place, time, requestedDroneCount, duration, null, exclusivityRequirements, selectedFigures));
    }

    @Test
    void constructor_nullExclusivityRequirements_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequest(customer, place, time, requestedDroneCount, duration, description, null, selectedFigures));
    }

    @Test
    void constructor_nullSelectedFigures_createsInstanceWithEmptySet() {
        ShowRequest sr = new ShowRequest(customer, place, time, requestedDroneCount, duration, description, exclusivityRequirements, null);
        assertNotNull(sr.getSelectedCatalogueFigures());
        assertTrue(sr.getSelectedCatalogueFigures().isEmpty());
    }

    @Test
    void constructor_withoutSelectedFigures_createsInstanceWithEmptySet() {
        ShowRequest sr = createValidShowRequestWithoutFigures();
        assertNotNull(sr.getSelectedCatalogueFigures());
        assertTrue(sr.getSelectedCatalogueFigures().isEmpty());
    }

    @Test
    void sameAs_sameObject_returnsTrue() {
        ShowRequest sr1 = createValidShowRequest();
        assertTrue(sr1.sameAs(sr1));
    }

    @Test
    void sameAs_differentClass_returnsFalse() {
        ShowRequest sr1 = createValidShowRequest();
        assertFalse(sr1.sameAs("not a show request"));
    }


    @Test
    void cancel_whenPending_changesStatusToCancelled() {
        ShowRequest sr = createValidShowRequest();
        sr.cancel();
        assertEquals(RequestStatus.CANCELLED, sr.getStatus());
    }

    @Test
    void cancel_whenNotPending_throwsIllegalStateException() {
        ShowRequest sr = createValidShowRequest();
        sr.markAsProposalCreated(); // Status is now PROPOSAL_CREATED
        assertThrows(IllegalStateException.class, sr::cancel);

        ShowRequest sr2 = createValidShowRequest();
        sr2.reject(); // Status is now REJECTED
        assertThrows(IllegalStateException.class, sr2::cancel);
    }

    @Test
    void markAsProposalCreated_whenPending_changesStatusToProposalCreated() {
        ShowRequest sr = createValidShowRequest();
        sr.markAsProposalCreated();
        assertEquals(RequestStatus.PROPOSAL_CREATED, sr.getStatus());
    }

    @Test
    void markAsProposalCreated_whenNotPending_throwsIllegalStateException() {
        ShowRequest sr = createValidShowRequest();
        sr.cancel(); // Status is now CANCELLED
        assertThrows(IllegalStateException.class, sr::markAsProposalCreated);

        ShowRequest sr2 = createValidShowRequest();
        sr2.reject(); // Status is now REJECTED
        assertThrows(IllegalStateException.class, sr2::markAsProposalCreated);
    }


    @Test
    void addCatalogueFigure_nullFigure_throwsIllegalArgumentException() {
        ShowRequest sr = createValidShowRequest();
        assertThrows(IllegalArgumentException.class, () -> sr.addCatalogueFigure(null));
    }

    @Test
    void addCatalogueFigure_whenNotPending_throwsIllegalStateException() {
        ShowRequest sr = createValidShowRequest();
        sr.markAsProposalCreated();
        FigureCode newFigure = FigureCode.valueOf("FIG002");
        assertThrows(IllegalStateException.class, () -> sr.addCatalogueFigure(newFigure));
    }


    @Test
    void removeCatalogueFigure_nullFigure_throwsIllegalArgumentException() {
        ShowRequest sr = createValidShowRequest();
        assertThrows(IllegalArgumentException.class, () -> sr.removeCatalogueFigure(null));
    }

    @Test
    void removeCatalogueFigure_whenNotPending_throwsIllegalStateException() {
        ShowRequest sr = createValidShowRequest();
        sr.markAsProposalCreated();
        FigureCode existingFigure = FigureCode.valueOf("FIG001");
        assertThrows(IllegalStateException.class, () -> sr.removeCatalogueFigure(existingFigure));
    }


    @Test
    void getSelectedCatalogueFigures_returnsUnmodifiableSet() {
        ShowRequest sr = createValidShowRequest();
        Set<FigureCode> figures = sr.getSelectedCatalogueFigures();
        assertThrows(UnsupportedOperationException.class, () -> figures.add(FigureCode.valueOf("FIG_TEST")));
    }


    @Test
    void clearSelectedCatalogueFigures_whenNotPending_throwsIllegalStateException() {
        ShowRequest sr = createValidShowRequest();
        sr.markAsProposalCreated();
        assertThrows(IllegalStateException.class, sr::clearSelectedCatalogueFigures);
    }

    @Test
    void reject_whenPending_changesStatusToRejected() {
        ShowRequest sr = createValidShowRequest();
        sr.reject();
        assertEquals(RequestStatus.REJECTED, sr.getStatus());
    }

    @Test
    void reject_whenNotPending_throwsIllegalStateException() {
        ShowRequest sr = createValidShowRequest();
        sr.markAsProposalCreated();
        assertThrows(IllegalStateException.class, sr::reject);

        ShowRequest sr2 = createValidShowRequest();
        sr2.cancel();
        assertThrows(IllegalStateException.class, sr2::reject);
    }

    @Test
    void equals_reflexive_returnsTrue() {
        ShowRequest sr1 = createValidShowRequest();
        assertEquals(sr1, sr1);
    }

    @Test
    void equals_nullObject_returnsFalse() {
        ShowRequest sr1 = createValidShowRequest();
        assertNotEquals(null, sr1);
    }

    @Test
    void hashCode_consistentForEqualObjects() {
        ShowRequest sr1 = createValidShowRequest();
        ShowRequest sr2 = new ShowRequest(customer, place, time, requestedDroneCount, duration, description, exclusivityRequirements, selectedFigures);
        assertEquals(sr1.hashCode(), sr2.hashCode());
    }


    @Test
    void updatePlace_validPlace_updatesPlace() {
        ShowRequest sr = createValidShowRequest();
        Place newPlace = Place.valueOf("New Street", "New City", "9876-543", "New Country");
        sr.updatePlace(newPlace);
        assertEquals(newPlace, sr.getPlace());
    }

    @Test
    void updatePlace_nullPlace_throwsIllegalArgumentException() {
        ShowRequest sr = createValidShowRequest();
        assertThrows(IllegalArgumentException.class, () -> sr.updatePlace(null));
    }

    @Test
    void updateTime_validTime_updatesTime() {
        ShowRequest sr = createValidShowRequest();
        // Corrected Time initialization
        Time newTime = Time.valueOf(LocalTime.of(15, 30).atDate(DUMMY_DATE));
        sr.updateTime(newTime);
        assertEquals(newTime, sr.getTime());
    }

    @Test
    void updateTime_nullTime_throwsIllegalArgumentException() {
        ShowRequest sr = createValidShowRequest();
        assertThrows(IllegalArgumentException.class, () -> sr.updateTime(null));
    }

    @Test
    void updateRequestedDroneCount_validCount_updatesCount() {
        ShowRequest sr = createValidShowRequest();
        RequestedDroneCount newCount = RequestedDroneCount.valueOf(20);
        sr.updateRequestedDroneCount(newCount);
        assertEquals(newCount, sr.getRequestedDroneCount());
    }

    @Test
    void updateRequestedDroneCount_nullCount_throwsIllegalArgumentException() {
        ShowRequest sr = createValidShowRequest();
        assertThrows(IllegalArgumentException.class, () -> sr.updateRequestedDroneCount(null));
    }

    @Test
    void updateDuration_validDuration_updatesDuration() {
        ShowRequest sr = createValidShowRequest();
        Duration newDuration = Duration.valueOf(90);
        sr.updateDuration(newDuration);
        assertEquals(newDuration, sr.getDuration());
    }

    @Test
    void updateDuration_nullDuration_throwsIllegalArgumentException() {
        ShowRequest sr = createValidShowRequest();
        assertThrows(IllegalArgumentException.class, () -> sr.updateDuration(null));
    }

    @Test
    void updateDescription_validDescription_updatesDescription() {
        ShowRequest sr = createValidShowRequest();
        ShowDescription newDescription = ShowDescription.valueOf("Updated Show Description");
        sr.updateDescription(newDescription);
        assertEquals(newDescription, sr.getDescription());
    }

    @Test
    void updateDescription_nullDescription_throwsIllegalArgumentException() {
        ShowRequest sr = createValidShowRequest();
        assertThrows(IllegalArgumentException.class, () -> sr.updateDescription(null));
    }

    @Test
    void updateExclusivityRequirements_validRequirements_updatesRequirements() {
        ShowRequest sr = createValidShowRequest();
        ExclusivityRequirements newExclusivity = ExclusivityRequirements.valueOf("New Exclusivity Terms");
        sr.updateExclusivityRequirements(newExclusivity);
        assertEquals(newExclusivity, sr.getExclusivityRequirements());
    }

    @Test
    void updateExclusivityRequirements_nullRequirements_throwsIllegalArgumentException() {
        ShowRequest sr = createValidShowRequest();
        assertThrows(IllegalArgumentException.class, () -> sr.updateExclusivityRequirements(null));
    }

    @Test
    void isEditable_whenPending_returnsTrue() {
        ShowRequest sr = createValidShowRequest();
        assertTrue(sr.isEditable());
    }

    @Test
    void isEditable_whenNotPending_returnsFalse() {
        ShowRequest sr = createValidShowRequest();
        sr.markAsProposalCreated();
        assertFalse(sr.isEditable());

        ShowRequest sr2 = createValidShowRequest();
        sr2.reject();
        assertFalse(sr2.isEditable());

        ShowRequest sr3 = createValidShowRequest();
        sr3.cancel();
        assertFalse(sr3.isEditable());
    }

    @Test
    void updateCity_validCity_updatesPlaceCity() {
        ShowRequest sr = createValidShowRequest();
        String newCity = "NewCityName";
        sr.updateCity(newCity);
        assertEquals(newCity, sr.getPlace().city());
        assertEquals(place.street(), sr.getPlace().street());
        assertEquals(place.zipCode(), sr.getPlace().zipCode());
        assertEquals(place.country(), sr.getPlace().country());
    }

    @Test
    void updateCity_nullCity_throwsIllegalArgumentException() {
        ShowRequest sr = createValidShowRequest();
        assertThrows(IllegalArgumentException.class, () -> sr.updateCity(null));
    }

    @Test
    void updateStreet_validStreet_updatesPlaceStreet() {
        ShowRequest sr = createValidShowRequest();
        String newStreet = "NewStreetName";
        sr.updateStreet(newStreet);
        assertEquals(newStreet, sr.getPlace().street());
        assertEquals(place.city(), sr.getPlace().city());
        assertEquals(place.zipCode(), sr.getPlace().zipCode());
        assertEquals(place.country(), sr.getPlace().country());
    }

    @Test
    void updateStreet_nullStreet_throwsIllegalArgumentException() {
        ShowRequest sr = createValidShowRequest();
        assertThrows(IllegalArgumentException.class, () -> sr.updateStreet(null));
    }

    @Test
    void updateZipCode_validZipCode_updatesPlaceZipCode() {
        ShowRequest sr = createValidShowRequest();
        String newZipCode = "9999-111";
        sr.updateZipCode(newZipCode);
        assertEquals(newZipCode, sr.getPlace().zipCode());
        assertEquals(place.street(), sr.getPlace().street());
        assertEquals(place.city(), sr.getPlace().city());
        assertEquals(place.country(), sr.getPlace().country());
    }

    @Test
    void updateZipCode_nullZipCode_throwsIllegalArgumentException() {
        ShowRequest sr = createValidShowRequest();
        assertThrows(IllegalArgumentException.class, () -> sr.updateZipCode(null));
    }

    @Test
    void updateCountry_validCountry_updatesPlaceCountry() {
        ShowRequest sr = createValidShowRequest();
        String newCountry = "NewCountryName";
        sr.updateCountry(newCountry);
        assertEquals(newCountry, sr.getPlace().country());
        assertEquals(place.street(), sr.getPlace().street());
        assertEquals(place.city(), sr.getPlace().city());
        assertEquals(place.zipCode(), sr.getPlace().zipCode());
    }

    @Test
    void updateCountry_nullCountry_throwsIllegalArgumentException() {
        ShowRequest sr = createValidShowRequest();
        assertThrows(IllegalArgumentException.class, () -> sr.updateCountry(null));
    }
}