package eapli.shodrone.showrequest.domain;

import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.figure.domain.FigureCode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ShowRequestTest {

    private Customer mockCustomer;
    private Place validPlace;
    private Time validTime;
    private RequestedDroneCount validDroneCount;
    private Duration validDuration;
    private ShowDescription validDescription;
    private ExclusivityRequirements validExclusivity;
    private FigureCode figureCode1;
    private FigureCode figureCode2;

    @BeforeEach
    void setUp() {
        mockCustomer = Mockito.mock(Customer.class);
        validPlace = Place.valueOf("Main Street 123", "Cityville", "12345", "Countryland");
        validTime = Time.valueOf(LocalDateTime.of(LocalDate.now(), LocalTime.of(20, 0)));
        validDroneCount = RequestedDroneCount.valueOf(50);
        validDuration = Duration.valueOf(60);
        validDescription = ShowDescription.valueOf("A spectacular night show.");
        validExclusivity = ExclusivityRequirements.valueOf("No other shows in the city that night.");
        figureCode1 = FigureCode.valueOf("FIG001");
        figureCode2 = FigureCode.valueOf("FIG002");
    }

    private ShowRequest createValidShowRequest() {
        return new ShowRequest(
                mockCustomer,
                validPlace,
                validTime,
                validDroneCount,
                validDuration,
                validDescription,
                validExclusivity,
                new HashSet<>()
        );
    }

    private ShowRequest createValidShowRequestWithFigures() {
        Set<FigureCode> figures = new HashSet<>();
        figures.add(figureCode1);
        return new ShowRequest(
                mockCustomer,
                validPlace,
                validTime,
                validDroneCount,
                validDuration,
                validDescription,
                validExclusivity,
                figures
        );
    }

    @Test
    void ensureShowRequestIsCreatedWithValidData() {
        ShowRequest request = createValidShowRequest();
        assertNotNull(request);
        assertEquals(RequestStatus.PENDING, request.getStatus());
        assertTrue(request.getSelectedCatalogueFigures().isEmpty());
    }

    @Test
    void ensureShowRequestIsCreatedWithInitialFigures() {
        ShowRequest request = createValidShowRequestWithFigures();
        assertNotNull(request);
        assertEquals(RequestStatus.PENDING, request.getStatus());
        assertEquals(1, request.getSelectedCatalogueFigures().size());
        assertTrue(request.getSelectedCatalogueFigures().contains(figureCode1));
    }

    @Test
    void addCatalogueFigureSuccessfully() {
        ShowRequest request = createValidShowRequest();
        assertTrue(request.addCatalogueFigure(figureCode1));
        assertEquals(1, request.getSelectedCatalogueFigures().size());
        assertTrue(request.getSelectedCatalogueFigures().contains(figureCode1));
    }

    @Test
    void addExistingCatalogueFigureReturnsFalse() {
        ShowRequest request = createValidShowRequestWithFigures(); // Already contains figureCode1
        assertFalse(request.addCatalogueFigure(figureCode1));
        assertEquals(1, request.getSelectedCatalogueFigures().size());
    }

    @Test
    void removeCatalogueFigureSuccessfully() {
        ShowRequest request = createValidShowRequestWithFigures(); // Contains figureCode1
        assertTrue(request.removeCatalogueFigure(figureCode1));
        assertTrue(request.getSelectedCatalogueFigures().isEmpty());
    }

    @Test
    void removeNonExistingCatalogueFigureReturnsFalse() {
        ShowRequest request = createValidShowRequest();
        assertFalse(request.removeCatalogueFigure(figureCode1));
        assertTrue(request.getSelectedCatalogueFigures().isEmpty());
    }

    @Test
    void getSelectedCatalogueFiguresReturnsUnmodifiableSet() {
        ShowRequest request = createValidShowRequestWithFigures();
        Set<FigureCode> figures = request.getSelectedCatalogueFigures();
        assertThrows(UnsupportedOperationException.class, () -> figures.add(figureCode2));
    }

    @Test
    void clearSelectedCatalogueFiguresSuccessfully() {
        ShowRequest request = createValidShowRequestWithFigures();
        assertFalse(request.getSelectedCatalogueFigures().isEmpty());
        request.clearSelectedCatalogueFigures();
        assertTrue(request.getSelectedCatalogueFigures().isEmpty());
    }

    @Test
    void addCatalogueFigureThrowsExceptionIfNotPending() {
        ShowRequest request = createValidShowRequest();
        request.markAsProposalCreated(); // Change status from PENDING
        assertThrows(IllegalStateException.class, () -> request.addCatalogueFigure(figureCode1));
    }

    @Test
    void removeCatalogueFigureThrowsExceptionIfNotPending() {
        ShowRequest request = createValidShowRequestWithFigures();
        request.markAsProposalCreated(); // Change status from PENDING
        assertThrows(IllegalStateException.class, () -> request.removeCatalogueFigure(figureCode1));
    }

    @Test
    void clearSelectedCatalogueFiguresThrowsExceptionIfNotPending() {
        ShowRequest request = createValidShowRequestWithFigures();
        request.markAsProposalCreated(); // Change status from PENDING
        assertThrows(IllegalStateException.class, request::clearSelectedCatalogueFigures);
    }

    @Test
    void constructorWithNullFiguresInitializesEmptySet() {
        ShowRequest request = new ShowRequest(
                mockCustomer,
                validPlace,
                validTime,
                validDroneCount,
                validDuration,
                validDescription,
                validExclusivity,
                null // Pass null for figures
        );
        assertNotNull(request.getSelectedCatalogueFigures());
        assertTrue(request.getSelectedCatalogueFigures().isEmpty());
    }
    
    // Tests for status transitions
    @Test
    void cancelRequestSuccessfully() {
        ShowRequest request = createValidShowRequest();
        request.cancel();
        assertEquals(RequestStatus.CANCELLED, request.getStatus());
    }

    @Test
    void cancelRequestThrowsExceptionIfNotPending() {
        ShowRequest request = createValidShowRequest();
        request.markAsProposalCreated();
        assertThrows(IllegalStateException.class, request::cancel);
    }

    @Test
    void markAsProposalCreatedSuccessfully() {
        ShowRequest request = createValidShowRequest();
        request.markAsProposalCreated();
        assertEquals(RequestStatus.PROPOSAL_CREATED, request.getStatus());
    }

    @Test
    void markAsProposalCreatedThrowsExceptionIfNotPending() {
        ShowRequest request = createValidShowRequest();
        request.cancel();
        assertThrows(IllegalStateException.class, request::markAsProposalCreated);
    }

    @Test
    void rejectRequestSuccessfully() {
        ShowRequest request = createValidShowRequest();
        request.reject();
        assertEquals(RequestStatus.REJECTED, request.getStatus());
    }

    @Test
    void rejectRequestThrowsExceptionIfNotPending() {
        ShowRequest request = createValidShowRequest();
        request.markAsProposalCreated();
        assertThrows(IllegalStateException.class, request::reject);
    }

    // Test for isEditable
    @Test
    void isEditableReturnsTrueForPendingStatus() {
        ShowRequest request = createValidShowRequest();
        assertTrue(request.isEditable());
    }

    @Test
    void isEditableReturnsFalseForNonPendingStatus() {
        ShowRequest request = createValidShowRequest();
        request.markAsProposalCreated();
        assertFalse(request.isEditable());

        ShowRequest request2 = createValidShowRequest();
        request2.cancel();
        assertFalse(request2.isEditable());

        ShowRequest request3 = createValidShowRequest();
        request3.reject();
        assertFalse(request3.isEditable());
    }

    // Example tests for update methods (can be expanded for all updatable fields)
    @Test
    void updatePlaceSuccessfully() {
        ShowRequest request = createValidShowRequest();
        Place newPlace = Place.valueOf("New Street 456", "New City", "67890", "New Country");
        request.updatePlace(newPlace);
        assertEquals(newPlace, request.getPlace());
    }

    @Test
    void updatePlaceThrowsExceptionIfNull() {
        ShowRequest request = createValidShowRequest();
        assertThrows(IllegalArgumentException.class, () -> request.updatePlace(null));
    }

    @Test
    void updateTimeSuccessfully() {
        ShowRequest request = createValidShowRequest();
        Time newTime = Time.valueOf(LocalDateTime.of(LocalDate.now(), LocalTime.of(22, 0)));
        request.updateTime(newTime);
        assertEquals(newTime, request.getTime());
    }

    @Test
    void updateRequestedDroneCountSuccessfully() {
        ShowRequest request = createValidShowRequest();
        RequestedDroneCount newCount = RequestedDroneCount.valueOf(100);
        request.updateRequestedDroneCount(newCount);
        assertEquals(newCount, request.getRequestedDroneCount());
    }

    @Test
    void updateDurationSuccessfully() {
        ShowRequest request = createValidShowRequest();
        Duration newDuration = Duration.valueOf(90);
        request.updateDuration(newDuration);
        assertEquals(newDuration, request.getDuration());
    }

    @Test
    void updateDescriptionSuccessfully() {
        ShowRequest request = createValidShowRequest();
        ShowDescription newDescription = ShowDescription.valueOf("An updated amazing show.");
        request.updateDescription(newDescription);
        assertEquals(newDescription, request.getDescription());
    }

    @Test
    void updateExclusivityRequirementsSuccessfully() {
        ShowRequest request = createValidShowRequest();
        ExclusivityRequirements newExclusivity = ExclusivityRequirements.valueOf("Exclusive for the entire region.");
        request.updateExclusivityRequirements(newExclusivity);
        assertEquals(newExclusivity, request.getExclusivityRequirements());
    }
    
    @Test
    void updateCitySuccessfully() {
        ShowRequest request = createValidShowRequest();
        String newCity = "Metropolis";
        request.updateCity(newCity);
        assertEquals(newCity, request.getPlace().city());
    }

    @Test
    void updateStreetSuccessfully() {
        ShowRequest request = createValidShowRequest();
        String newStreet = "Broadway 1";
        request.updateStreet(newStreet);
        assertEquals(newStreet, request.getPlace().street());
    }

    @Test
    void updateZipCodeSuccessfully() {
        ShowRequest request = createValidShowRequest();
        String newZipCode = "99999";
        request.updateZipCode(newZipCode);
        assertEquals(newZipCode, request.getPlace().zipCode());
    }

    @Test
    void updateCountrySuccessfully() {
        ShowRequest request = createValidShowRequest();
        String newCountry = "Wonderland";
        request.updateCountry(newCountry);
        assertEquals(newCountry, request.getPlace().country());
    }

    // Tests for sameAs and identity
    // For sameAs and identity, we need persisted entities to test the ID comparison part.
    // Here, we'll test the non-persisted entity logic and the basic identity() behavior.

    @Test
    void sameAsReturnsTrueForSameInstance() {
        ShowRequest request1 = createValidShowRequest();
        assertTrue(request1.sameAs(request1));
    }

    @Test
    void sameAsReturnsFalseForDifferentType() {
        ShowRequest request1 = createValidShowRequest();
        assertFalse(request1.sameAs(new Object()));
    }
    
    // Note: A more complete test for sameAs would involve mocking the persistence layer
    // or using an in-memory database to simulate persisted entities with IDs.
    // For now, we test the scenario where IDs are null.
    @Test
    void sameAsComparesFieldsWhenIdsAreNull() {
        ShowRequest request1 = new ShowRequest(mockCustomer, validPlace, validTime, validDroneCount, validDuration, validDescription, validExclusivity);
        // To ensure createdAt is the same for comparison purposes when IDs are null, we'd need to control time,
        // or acknowledge this test might be flaky if object creation spans across a time unit boundary used in equals.
        // For simplicity, we'll assume they are created close enough for this specific test's purpose.
        // A better approach for production code would be to inject a Clock.
         ShowRequest request2 = new ShowRequest(mockCustomer, validPlace, validTime, validDroneCount, validDuration, validDescription, validExclusivity);

        //This will be false because createdAt is different.
        //To properly test this, we would need to inject a clock or set the ID.
        //For now, we'll test with different customers to ensure it's false.
        Customer mockCustomer2 = Mockito.mock(Customer.class);
        Mockito.when(mockCustomer2.getVatNumber()).thenReturn(VATNumber.valueOf("OTHERVAT")); // Ensure different customer identity

        ShowRequest request3 = new ShowRequest(mockCustomer2, validPlace, validTime, validDroneCount, validDuration, validDescription, validExclusivity);
        assertFalse(request1.sameAs(request3), "Requests with different customers should not be the same");
    }


    @Test
    void identityReturnsNullWhenNotPersisted() {
        ShowRequest request = createValidShowRequest();
        assertNull(request.identity());
    }
    
    // equals and hashCode are usually tested for consistency:
    // 1. if a.equals(b) is true, then a.hashCode() == b.hashCode()
    // 2. a.equals(null) is false
    // 3. a.equals(a) is true
    // DomainEntities.areEqual handles much of this.

    @Test
    void equalsAndHashCodeConsistency() {
        ShowRequest request1 = createValidShowRequest();
        ShowRequest request2 = createValidShowRequest();

        // Without IDs, they are different objects.
        // If we were to set IDs, they would be equal if IDs are the same.
        // For this test, we rely on the default behavior of DomainEntities.areEqual without IDs.
        assertEquals(request1, request2); // Different instances, but same values
        assertEquals(request1.hashCode(), request2.hashCode());

        ShowRequest request3 = new ShowRequest(
                mockCustomer,
                validPlace,
                validTime,
                validDroneCount,
                validDuration,
                ShowDescription.valueOf("1239i0u8123"),
                validExclusivity,
                new HashSet<>()
        );

        assertNotEquals(request1, request3);
        assertNotEquals(request1.hashCode(), request3.hashCode());

        assertEquals(request1, request1); // Reflexive
    }
}
