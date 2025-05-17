package eapli.shodrone.showrequest.application;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthenticationService;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserSession;
import eapli.framework.infrastructure.authz.domain.model.*;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.infrastructure.persistence.RepositoryFactory;
import eapli.shodrone.showrequest.domain.*;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import eapli.shodrone.usermanagement.domain.ShodronePasswordPolicy;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import eapli.shodrone.usermanagement.domain.UserBuilderHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class RegisterShowRequestControllerImplTest {
    @Mock
    private UserRepository mockUserRepo;
    @Mock
    private AuthorizationService mockAuthz;
    @Mock
    private CustomerRepositoryInterface mockCustomerRepo;
    @Mock
    private ShowRequestRepository mockShowRequestRepo;
    @Mock
    private TransactionalContext mockTxCtx;
    @Mock
    private RepositoryFactory mockRepositoryFactory;


    private RegisterShowRequestControllerImpl controller;

    private String customerVatStr;
    private VATNumber customerVat;
    private Customer mockCustomer;
    private LocalDateTime showDateTime;
    private Set<FigureCode> selectedFigures;
    private FigureCode figureCode1;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        AuthzRegistry.configure(mockUserRepo, new ShodronePasswordPolicy(), new PlainTextEncoder());
        PersistenceContext.setRepositoryFactory(mockRepositoryFactory);

        final AuthenticationService authenticationService = AuthzRegistry.authenticationService();
        final Username testUsername = Username.valueOf("testuser");
        final String testPasswordStr = "Password1"; // Ensure this meets ShodronePasswordPolicy

        // Define roles for the test user
        Role crmCollaboratorRole = ShodroneRoles.CRM_COLLABORATOR;
        Role adminRole = ShodroneRoles.ADMIN;
        Role crmManagerRole = ShodroneRoles.CRM_MANAGER;
        Set<Role> testUserRoles = Set.of(crmCollaboratorRole, adminRole, crmManagerRole);

        // Create a SystemUser instance for testing
        SystemUserBuilder userBuilder = UserBuilderHelper.builder(); // Uses ShodronePasswordPolicy and PlainTextEncoder

        userBuilder.withUsername(testUsername)
                .withPassword(testPasswordStr) // Raw password, builder will encode it
                .withName("Test", "User")
                .withEmail("testuser@shodrone.com")
                .withRoles(testUserRoles);

        SystemUser testSystemUser = userBuilder.build();

        // Configure the mock UserRepository to return this testSystemUser
        when(mockUserRepo.ofIdentity(testUsername)).thenReturn(Optional.of(testSystemUser));
        // If UserManagementService.registerNewUser is called, it might also save to mockUserRepo.
        // If so, ensure it's consistent or mock save if necessary.

        // Authenticate the user - this should establish the session
        Optional<UserSession> authenticatedUserSession = authenticationService.authenticate(
                String.valueOf(testUsername),
                testPasswordStr,
                adminRole // Role to check during authentication, user must have it
        );
        assertTrue(authenticatedUserSession.isPresent(), "Authentication failed in setUp. Check password policy and role assignment for 'testuser'. Password used: '" + testPasswordStr + "'");

        when(mockRepositoryFactory.customers()).thenReturn(mockCustomerRepo);
        when(mockRepositoryFactory.showRequests()).thenReturn(mockShowRequestRepo);
        when(mockRepositoryFactory.newTransactionalContext()).thenReturn(mockTxCtx);

        // Re-initialize controller to pick up mocked static contexts if it relies on them for field initialization
        // or ensure constructor injection handles all dependencies.
        // The @InjectMocks and @Mock annotations with MockitoAnnotations.openMocks(this) should handle this.
        controller = new RegisterShowRequestControllerImpl();

        customerVatStr = "PT123456789";
        customerVat = VATNumber.valueOf(customerVatStr);
        mockCustomer = mock(Customer.class);
        when(mockCustomer.identity()).thenReturn(customerVat);

        showDateTime = LocalDateTime.of(2025, 12, 24, 20, 0, 0);
        figureCode1 = FigureCode.valueOf("FIG001");
        selectedFigures = new HashSet<>();
        selectedFigures.add(figureCode1);
    }

    private ShowRequest buildExpectedShowRequest() {
        Place place = Place.valueOf("Main St", "Cityville", "12345", "Countryland");
        Time time = Time.valueOf(showDateTime);
        RequestedDroneCount count = RequestedDroneCount.valueOf(50);
        Duration duration = Duration.valueOf(60);
        ShowDescription description = ShowDescription.valueOf("Christmas Show");
        ExclusivityRequirements exclusivity = ExclusivityRequirements.valueOf("None");
        return new ShowRequest(mockCustomer, place, time, count, duration, description, exclusivity, selectedFigures);
    }

    @Test
    void registerShowRequest_Success() throws IntegrityViolationException, ConcurrencyException {
        when(mockCustomerRepo.ofIdentity(customerVat)).thenReturn(Optional.of(mockCustomer));
        ShowRequest expectedRequest = buildExpectedShowRequest();
        when(mockShowRequestRepo.save(any(ShowRequest.class))).thenReturn(expectedRequest);

        ShowRequest result = controller.registerShowRequest(
                customerVatStr, "Main St", "Cityville", "12345", "Countryland",
                showDateTime, 50, 60, "Christmas Show", "None", selectedFigures
        );

        assertNotNull(result);
        assertEquals(expectedRequest.getCustomer(), result.getCustomer());
        assertEquals(expectedRequest.getPlace(), result.getPlace());
        assertEquals(expectedRequest.getSelectedCatalogueFigures().size(), result.getSelectedCatalogueFigures().size());
        assertTrue(result.getSelectedCatalogueFigures().contains(figureCode1));

        verify(mockTxCtx).beginTransaction();
        verify(mockCustomerRepo).ofIdentity(customerVat);
        verify(mockShowRequestRepo).save(any(ShowRequest.class));
        verify(mockTxCtx).commit();
        verify(mockTxCtx, never()).rollback();
    }

    @Test
    void registerShowRequest_CustomerNotFound_ThrowsIllegalArgumentException() {
        when(mockCustomerRepo.ofIdentity(customerVat)).thenReturn(Optional.empty());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            controller.registerShowRequest(
                    customerVatStr, "Main St", "Cityville", "12345", "Countryland",
                    showDateTime, 50, 60, "Christmas Show", "None", selectedFigures
            );
        });

        assertTrue(exception.getMessage().contains("Customer with VAT " + customerVatStr + " not found."));
        verify(mockTxCtx).beginTransaction();
        verify(mockTxCtx).rollback();
        verify(mockShowRequestRepo, never()).save(any(ShowRequest.class));
        verify(mockTxCtx, never()).commit();
    }

    @Test
    void registerShowRequest_InvalidVatFormat_ThrowsIllegalArgumentException() {
        String invalidVat = "INVALID";
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            controller.registerShowRequest(
                    invalidVat, "Main St", "Cityville", "12345", "Countryland",
                    showDateTime, 50, 60, "Christmas Show", "None", selectedFigures
            );
        });
        // VATNumber.valueOf() throws IllegalArgumentException, which is caught and re-thrown by the controller's catch block.
        // The message might be from VATNumber or a generic one from the controller's catch-all.
        // For this test, we ensure it's an IllegalArgumentException.
        assertTrue(exception instanceof IllegalArgumentException);
        verify(mockTxCtx).beginTransaction();
        verify(mockTxCtx).rollback();
        verify(mockShowRequestRepo, never()).save(any(ShowRequest.class));
    }

    @Test
    void registerShowRequest_InvalidDroneCount_ThrowsIllegalArgumentException() {
        // Add this line to ensure the customer is found, so drone count validation can be reached
        when(mockCustomerRepo.ofIdentity(customerVat)).thenReturn(Optional.of(mockCustomer));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            controller.registerShowRequest(
                    customerVatStr, "Main St", "Cityville", "12345", "Countryland",
                    showDateTime, -5, 60, "Christmas Show", "None", selectedFigures // Invalid drone count
            );
        });
        assertTrue(exception.getMessage().contains("Requested drone count"));
        verify(mockTxCtx).beginTransaction();
        // The customer repo is called, and it should find the customer now
        verify(mockCustomerRepo).ofIdentity(customerVat);
        verify(mockTxCtx).rollback();
        verify(mockShowRequestRepo, never()).save(any(ShowRequest.class));
    }

    @Test
    void registerShowRequest_RepositorySaveFails_ThrowsIntegrityViolationExceptionAndRollsBack() throws IntegrityViolationException, ConcurrencyException {
        when(mockCustomerRepo.ofIdentity(customerVat)).thenReturn(Optional.of(mockCustomer));
        when(mockShowRequestRepo.save(any(ShowRequest.class))).thenThrow(new IntegrityViolationException("DB error"));

        Exception exception = assertThrows(IntegrityViolationException.class, () -> {
            controller.registerShowRequest(
                    customerVatStr, "Main St", "Cityville", "12345", "Countryland",
                    showDateTime, 50, 60, "Christmas Show", "None", selectedFigures
            );
        });

        assertEquals("DB error", exception.getMessage());
        verify(mockTxCtx).beginTransaction();
        verify(mockCustomerRepo).ofIdentity(customerVat);
        verify(mockShowRequestRepo).save(any(ShowRequest.class));
        verify(mockTxCtx).rollback();
        verify(mockTxCtx, never()).commit();
    }

    @Test
    void registerShowRequest_UnexpectedExceptionDuringProcessing_RollsBackAndThrowsIllegalStateException() {
        when(mockCustomerRepo.ofIdentity(customerVat)).thenReturn(Optional.of(mockCustomer));
        // Simulate an unexpected runtime exception during VO creation or aggregate creation
        // For example, by making a VO constructor throw a RuntimeException when it normally shouldn't
        // Here, we'll mock the Place.valueOf to throw it for simplicity of the test setup.
        // This requires a way to mock static methods or use PowerMockito, or refactor Place.valueOf if it's complex.
        // For this example, let's assume the error happens after customer lookup but before repo.save()
        // and is not an IllegalArgumentException, IntegrityViolationException, or ConcurrencyException.

        // A simpler way to test the generic catch block is to make a mock throw a generic RuntimeException.
        when(mockShowRequestRepo.save(any(ShowRequest.class))).thenThrow(new RuntimeException("Unexpected internal error"));

        Exception exception = assertThrows(IllegalStateException.class, () -> {
            controller.registerShowRequest(
                    customerVatStr, "Main St", "Cityville", "12345", "Countryland",
                    showDateTime, 50, 60, "Christmas Show", "None", selectedFigures
            );
        });

        assertTrue(exception.getMessage().contains("An unexpected error occurred during registration."));
        assertNotNull(exception.getCause());
        assertEquals("Unexpected internal error", exception.getCause().getMessage());

        verify(mockTxCtx).beginTransaction();
        verify(mockCustomerRepo).ofIdentity(customerVat);
        verify(mockShowRequestRepo).save(any(ShowRequest.class)); // save is attempted
        verify(mockTxCtx).rollback();
        verify(mockTxCtx, never()).commit();
    }

    @Test
    void registerShowRequest_NullSelectedFigures_InitializesEmptySetInShowRequest() throws IntegrityViolationException, ConcurrencyException {
        when(mockCustomerRepo.ofIdentity(customerVat)).thenReturn(Optional.of(mockCustomer));
        ShowRequest expectedRequest = buildExpectedShowRequest(); // This builds with non-null figures
        // We need to ensure the actual ShowRequest passed to save has an empty set if null is passed to controller

        when(mockShowRequestRepo.save(any(ShowRequest.class))).thenAnswer(invocation -> {
            ShowRequest saved = invocation.getArgument(0);
            assertNotNull(saved.getSelectedCatalogueFigures(), "Selected figures should be an empty set, not null, in ShowRequest");
            assertTrue(saved.getSelectedCatalogueFigures().isEmpty(), "Selected figures should be empty if null was passed to controller");
            return saved; // or return a mock representing the saved entity
        });

        controller.registerShowRequest(
                customerVatStr, "Main St", "Cityville", "12345", "Countryland",
                showDateTime, 50, 60, "Christmas Show", "None", null // Pass null for selectedFigures
        );

        verify(mockShowRequestRepo).save(any(ShowRequest.class));
        verify(mockTxCtx).commit(); // Ensure commit happens if save is successful
    }
}
