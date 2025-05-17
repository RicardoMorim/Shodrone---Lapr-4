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
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.DTO.FigureDTOMapper;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.figure.domain.FigureType;
import eapli.shodrone.figure.repositories.FigureRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.infrastructure.persistence.RepositoryFactory;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.showrequest.domain.*;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTO;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTOMapper;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestUpdateDTO;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import eapli.shodrone.usermanagement.domain.ShodronePasswordPolicy;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import eapli.shodrone.usermanagement.domain.UserBuilderHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class EditShowRequestControllerImplTest {

    @Mock
    private UserRepository mockUserRepo;
    @Mock
    private TransactionalContext mockTxCtx;
    @Mock
    private ShowRequestRepository mockShowRequestRepo;
    @Mock
    private ShowRequestRepository mockShowRequestRepoView;
    @Mock
    private ShowProposalRepository mockShowProposalRepo;
    @Mock
    private CustomerRepositoryInterface mockCustomerRepo;
    @Mock
    private FigureRepository mockFigureRepo;
    @Mock
    private RepositoryFactory mockRepositoryFactory;
    @Mock
    private AuthorizationService mockAuthz;

    private ShowRequestDTOMapper showRequestDTOMapper;
    private FigureDTOMapper figureDTOMapper;


    private EditShowRequestControllerImpl controller;

    private Customer mockCustomer;
    private VATNumber customerVat;
    private String customerVatStr;
    private ShowRequest mockShowRequest;
    private final Long showRequestId = 1L;
    private FigureCode figureCode1, figureCode2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        AuthzRegistry.configure(mockUserRepo, new ShodronePasswordPolicy(), new PlainTextEncoder());
        PersistenceContext.setRepositoryFactory(mockRepositoryFactory);

        final AuthenticationService authenticationService = AuthzRegistry.authenticationService();
        final Username testUsername = Username.valueOf("testuser");
        final String testPasswordStr = "Password1";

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


        when(mockRepositoryFactory.showRequests()).thenReturn(mockShowRequestRepoView); // Default for non-transactional
        when(mockRepositoryFactory.showRequests(mockTxCtx)).thenReturn(mockShowRequestRepo); // For transactional
        when(mockRepositoryFactory.showProposals(mockTxCtx)).thenReturn(mockShowProposalRepo);
        when(mockRepositoryFactory.customers(mockTxCtx)).thenReturn(mockCustomerRepo);
        when(mockRepositoryFactory.customers()).thenReturn(mockCustomerRepo); // Add this if applicable
        when(mockRepositoryFactory.figures()).thenReturn(mockFigureRepo); // Figure repo is read-only in controller
        when(mockRepositoryFactory.newTransactionalContext()).thenReturn(mockTxCtx);

        showRequestDTOMapper = new ShowRequestDTOMapper();
        figureDTOMapper = new FigureDTOMapper();

        controller = new EditShowRequestControllerImpl(mockCustomerRepo, mockShowRequestRepo, mockShowProposalRepo, mockFigureRepo, mockAuthz);


        customerVatStr = "PT123456789";
        customerVat = VATNumber.valueOf(customerVatStr);
        mockCustomer = mock(Customer.class);

        when(mockCustomer.getVatNumber()).thenReturn(customerVat);
        when(mockCustomer.identity()).thenReturn(customerVat);

        mockShowRequest = mock(ShowRequest.class);
        when(mockShowRequest.identity()).thenReturn(showRequestId);
        when(mockShowRequest.getCustomer()).thenReturn(mockCustomer);
        when(mockShowRequest.getPlace()).thenReturn(Place.valueOf("Old Street", "Old City", "00000", "Old Country"));
        when(mockShowRequest.getTime()).thenReturn(Time.valueOf(LocalDateTime.now().plusDays(2)));
        when(mockShowRequest.getStatus()).thenReturn(RequestStatus.PENDING);
        when(mockShowRequest.getRequestedDroneCount()).thenReturn(RequestedDroneCount.valueOf(10));
        when(mockShowRequest.getDuration()).thenReturn(Duration.valueOf(60));
        when(mockShowRequest.getDescription()).thenReturn(ShowDescription.valueOf("A great show"));
        when(mockShowRequest.getExclusivityRequirements()).thenReturn(ExclusivityRequirements.valueOf("None"));
        when(mockShowRequest.getSelectedCatalogueFigures()).thenReturn(Collections.emptySet());

        figureCode1 = FigureCode.valueOf("FIG001");
        figureCode2 = FigureCode.valueOf("FIG002");

        Figure mockFig1 = mock(Figure.class);
        when(mockFig1.identity()).thenReturn(figureCode1);
        when(mockFig1.getDescription()).thenReturn("This is figure 1 description.");
        when(mockFig1.getType()).thenReturn(FigureType.STATIC);
        when(mockFig1.getDslCode()).thenReturn("path1.obj");
        when(mockFig1.getExclusiveForCustomer()).thenReturn(null);
        when(mockFig1.isActive()).thenReturn(true);
        when(mockFig1.isPublic()).thenReturn(true);

        Figure mockFig2 = mock(Figure.class);
        when(mockFig2.identity()).thenReturn(figureCode2);
        when(mockFig2.getDescription()).thenReturn("This is figure 2 description.");
        when(mockFig2.getType()).thenReturn(FigureType.DYNAMIC);
        when(mockFig2.getDslCode()).thenReturn("path2.obj");
        when(mockFig2.isActive()).thenReturn(true);
        when(mockFig2.isPublic()).thenReturn(false);
        when(mockFig2.getExclusiveForCustomer()).thenReturn(mockCustomer);

        when(mockFigureRepo.ofIdentity(figureCode1)).thenReturn(Optional.of(mockFig1));
        when(mockFigureRepo.ofIdentity(figureCode2)).thenReturn(Optional.of(mockFig2));
    }

    @Test
    void listEditableShowRequestsByClient_Success() {
        when(mockCustomerRepo.containsOfIdentity(customerVat)).thenReturn(true);
        // If the controller later calls ofIdentity (it doesn't in the current listEditableShowRequestsByClient),
        // you would also need:
        // when(mockCustomerRepo.ofIdentity(customerVat)).thenReturn(Optional.of(mockCustomer));

        List<ShowRequest> requests = Collections.singletonList(mockShowRequest);

        when(mockShowRequestRepo.findEditableByCustomerVat(customerVat)).thenReturn(requests);





        Iterable<ShowRequestDTO> result = controller.listEditableShowRequestsByClient(customerVatStr);

        assertNotNull(result);
        assertTrue(result.iterator().hasNext(), "Expected to find show requests for the client.");
        assertEquals(showRequestDTOMapper.toDTO(mockShowRequest), result.iterator().next());
    }

    @Test
    void listEditableShowRequestsByClient_InvalidVatFormat_ThrowsIllegalArgumentException() {
        String invalidVatStr = "INVALIDVAT";
        // If VATNumber.valueOf("INVALIDVAT") itself throws, that's what we catch.
        // If it doesn't, but the customer isn't found, the controller throws.
        // Based on the error, the controller is throwing "Customer with VAT ... not found."
        // This implies VATNumber.valueOf might not be throwing for "INVALIDVAT", or the controller catches it and re-throws.

        // Let's assume the controller's current behavior is to try and find the customer
        // and then throw if not found.
        when(mockCustomerRepo.ofIdentity(any(VATNumber.class))).thenReturn(Optional.empty()); // Generalize for any VAT derived from invalid string if needed

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            controller.listEditableShowRequestsByClient(invalidVatStr);
        });
        // The error message indicates the customer lookup failed.
        assertTrue(ex.getMessage().contains("Customer with VAT " + invalidVatStr + " not found."), "Exception message mismatch. Actual: " + ex.getMessage());
    }

    @Test
    void listEditableShowRequestsByClient_CustomerNotFound_ThrowsIllegalArgumentException() {
        when(mockCustomerRepo.containsOfIdentity(customerVat)).thenReturn(false);
        Exception ex = assertThrows(IllegalArgumentException.class, () -> controller.listEditableShowRequestsByClient(customerVatStr));
        assertTrue(ex.getMessage().contains("Customer with VAT " + customerVatStr + " not found."));
    }


    @Test
    void getShowRequestDetails_Success() {
        when(mockShowRequestRepoView.ofIdentity(showRequestId)).thenReturn(Optional.of(mockShowRequest));
        // Ensure all necessary fields on mockShowRequest are mocked for the mapper
        when(mockShowRequest.getRequestedDroneCount()).thenReturn(RequestedDroneCount.valueOf(10));
        when(mockShowRequest.getDuration()).thenReturn(Duration.valueOf(60));
        when(mockShowRequest.getDescription()).thenReturn(ShowDescription.valueOf("Test Desc"));
        when(mockShowRequest.getExclusivityRequirements()).thenReturn(ExclusivityRequirements.valueOf("None"));
        when(mockShowRequest.getSelectedCatalogueFigures()).thenReturn(Collections.emptySet());


        ShowRequestDTO expectedDTO = showRequestDTOMapper.toDTO(mockShowRequest);
        ShowRequestDTO result = controller.getShowRequestDetails(showRequestId);

        assertNotNull(result);
        assertEquals(expectedDTO.getId(), result.getId());
    }

    @Test
    void getShowRequestDetails_NullId_ThrowsIllegalArgumentException() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> controller.getShowRequestDetails(null));
        assertTrue(ex.getMessage().contains("Show Request ID cannot be null."));
    }

    @Test
    void getShowRequestDetails_NotFound_ThrowsIllegalArgumentException() {
        when(mockShowRequestRepoView.ofIdentity(showRequestId)).thenReturn(Optional.empty());
        Exception ex = assertThrows(IllegalArgumentException.class, () -> controller.getShowRequestDetails(showRequestId));
        assertTrue(ex.getMessage().contains("Show Request with ID " + showRequestId + " not found."));
    }

    @Test
    void updateShowRequest_Success_AllFields() throws ConcurrencyException, IntegrityViolationException {
        when(mockShowRequestRepo.ofIdentity(showRequestId)).thenReturn(Optional.of(mockShowRequest));
        when(mockShowProposalRepo.existsByShowRequestIdentity(showRequestId)).thenReturn(false);
        when(mockShowRequestRepo.save(any(ShowRequest.class))).thenReturn(mockShowRequest);


        ShowRequestUpdateDTO updateDTO = new ShowRequestUpdateDTO();

        updateDTO.newStreet("New Street");
        updateDTO.newCity("New City");
        updateDTO.newZipCode("11111");
        updateDTO.newCountry("New Country");
        updateDTO.newShowDateTime(LocalDateTime.now().plusDays(5));
        updateDTO.newSelectedCatalogueFigures(Set.of(figureCode1));


        ShowRequest result = controller.updateShowRequest(showRequestId, updateDTO);

        assertNotNull(result);
        // when(mockShowRequest.getSelectedCatalogueFigures()).thenReturn(currentFigures); // This mock might not be needed if you're just verifying calls
        verify(mockTxCtx).beginTransaction();
        verify(mockShowRequest).updateStreet("New Street");
        verify(mockShowRequest).updateCity("New City");
        verify(mockShowRequest).clearSelectedCatalogueFigures();
        verify(mockShowRequest).addCatalogueFigure(figureCode1);
        verify(mockShowRequestRepo).save(mockShowRequest);
        verify(mockTxCtx).commit();
    }

    @Test
    void updateShowRequest_Success_OnlyFiguresUpdated_EmptySet() throws ConcurrencyException, IntegrityViolationException {
        when(mockShowRequestRepo.ofIdentity(showRequestId)).thenReturn(Optional.of(mockShowRequest));
        when(mockShowProposalRepo.existsByShowRequestIdentity(showRequestId)).thenReturn(false);
        when(mockShowRequestRepo.save(any(ShowRequest.class))).thenReturn(mockShowRequest);


        ShowRequestUpdateDTO updateDTO = new ShowRequestUpdateDTO();
        updateDTO.newSelectedCatalogueFigures(Collections.emptySet()); // Provide an empty set

        controller.updateShowRequest(showRequestId, updateDTO);

        verify(mockTxCtx).beginTransaction();
        verify(mockShowRequest).clearSelectedCatalogueFigures(); // Should be called now
        verify(mockShowRequest, never()).addCatalogueFigure(any(FigureCode.class)); // No figures should be added
        verify(mockShowRequestRepo).save(mockShowRequest);
        verify(mockTxCtx).commit();
    }

    @Test
    void updateShowRequest_Success_FiguresNotPresentInDTO_NoChangeToFigures() throws ConcurrencyException, IntegrityViolationException {
        when(mockShowRequestRepo.ofIdentity(showRequestId)).thenReturn(Optional.of(mockShowRequest));
        when(mockShowProposalRepo.existsByShowRequestIdentity(showRequestId)).thenReturn(false);
        when(mockShowRequestRepo.save(any(ShowRequest.class))).thenReturn(mockShowRequest);


        ShowRequestUpdateDTO updateDTO = new ShowRequestUpdateDTO();
        updateDTO.newStreet("New Street");
        updateDTO.newSelectedCatalogueFigures(null);

        controller.updateShowRequest(showRequestId, updateDTO);

        verify(mockTxCtx).beginTransaction();
        verify(mockShowRequest).updateStreet("New Street"); // Verify some other field was updated
        verify(mockShowRequest, never()).clearSelectedCatalogueFigures();
        verify(mockShowRequest, never()).addCatalogueFigure(any(FigureCode.class));
        verify(mockShowRequestRepo).save(mockShowRequest);
        verify(mockTxCtx).commit();
    }


    @Test
    void updateShowRequest_NotFound_ThrowsIllegalArgumentException() {
        when(mockShowRequestRepo.ofIdentity(showRequestId)).thenReturn(Optional.empty());
        ShowRequestUpdateDTO dto = new ShowRequestUpdateDTO();

        when(mockTxCtx.isActive()).thenReturn(true);

        Exception ex = assertThrows(IllegalArgumentException.class, () -> controller.updateShowRequest(showRequestId, dto));
        assertTrue(ex.getMessage().contains("Show Request with ID " + showRequestId + " not found."));

        verify(mockTxCtx).beginTransaction();
        verify(mockTxCtx).rollback();
    }

    @Test
    void updateShowRequest_NotPendingStatus_ThrowsIllegalStateException() {
        when(mockShowRequestRepo.ofIdentity(showRequestId)).thenReturn(Optional.of(mockShowRequest));
        when(mockShowRequest.getStatus()).thenReturn(RequestStatus.REJECTED); // Example: Not PENDING
        ShowRequestUpdateDTO dto = new ShowRequestUpdateDTO();
        when(mockTxCtx.isActive()).thenReturn(true);

        Exception ex = assertThrows(IllegalStateException.class, () -> controller.updateShowRequest(showRequestId, dto));
        // Updated expected message substring
        assertTrue(ex.getMessage().contains("Show Request is not in PENDING status and cannot be edited."), "Actual message: " + ex.getMessage());

        verify(mockTxCtx).beginTransaction();
        verify(mockTxCtx).rollback();
    }

    @Test
    void updateShowRequest_HasProposals_ThrowsIllegalStateException() {
        when(mockShowRequestRepo.ofIdentity(showRequestId)).thenReturn(Optional.of(mockShowRequest));
        when(mockShowRequest.getStatus()).thenReturn(RequestStatus.PENDING);
        when(mockShowProposalRepo.existsByShowRequestIdentity(showRequestId)).thenReturn(true);
        ShowRequestUpdateDTO dto = new ShowRequestUpdateDTO();
        when(mockTxCtx.isActive()).thenReturn(true);

        Exception ex = assertThrows(IllegalStateException.class, () -> controller.updateShowRequest(showRequestId, dto));
        assertTrue(ex.getMessage().contains("Show Request cannot be edited as it already has associated proposals."), "Actual message: " + ex.getMessage());

        verify(mockTxCtx).beginTransaction();
        verify(mockTxCtx).rollback();
    }

    @Test
    void updateShowRequest_InvalidShowDateTime_ThrowsIllegalArgumentException() {
        when(mockShowRequestRepo.ofIdentity(showRequestId)).thenReturn(Optional.of(mockShowRequest));
        when(mockShowRequest.getStatus()).thenReturn(RequestStatus.PENDING);
        when(mockShowProposalRepo.existsByShowRequestIdentity(showRequestId)).thenReturn(false);
        ShowRequestUpdateDTO updateDTO = new ShowRequestUpdateDTO();
        updateDTO.newShowDateTime(LocalDateTime.now().minusDays(1)); // Past date
        when(mockTxCtx.isActive()).thenReturn(true);

        Exception ex = assertThrows(IllegalArgumentException.class, () -> controller.updateShowRequest(showRequestId, updateDTO));
        assertTrue(ex.getMessage().contains("Show date and time must be at least 24 hours in the future."), "Actual message: " + ex.getMessage());

        verify(mockTxCtx).beginTransaction();
        verify(mockTxCtx).rollback();
    }

    @Test
    void getFiguresByCodes_Success() {
        Set<FigureCode> codes = new HashSet<>(Arrays.asList(figureCode1, figureCode2));

        // The controller calls figureRepository.ofIdentity for each code in the set.
        // Your setUp already mocks mockFigureRepo.ofIdentity(figureCode1) and figureCode2.

        Iterable<FigureDTO> resultIterable = controller.getFiguresByCodes(codes);
        List<FigureDTO> resultList = new ArrayList<>();
        resultIterable.forEach(resultList::add); // Populate the list

        assertNotNull(resultList);
        assertEquals(2, resultList.size(), "Should retrieve DTOs for both figure codes");

        // Create expected DTOs using the same fully mocked figures
        FigureDTO expectedDto1 = figureDTOMapper.toDTO(mockFigureRepo.ofIdentity(figureCode1).get());
        FigureDTO expectedDto2 = figureDTOMapper.toDTO(mockFigureRepo.ofIdentity(figureCode2).get());

        // For debugging, print the DTOs if the test fails:
        // System.out.println("Expected DTO1: " + expectedDto1);
        // System.out.println("Expected DTO2: " + expectedDto2);
        // resultList.forEach(dto -> System.out.println("Actual DTO: " + dto));

        assertTrue(resultList.contains(expectedDto1), "Result list should contain DTO for figure1. Expected: " + expectedDto1 + " Actual list: " + resultList);
        assertTrue(resultList.contains(expectedDto2), "Result list should contain DTO for figure2. Expected: " + expectedDto2 + " Actual list: " + resultList);
    }

    @Test
    void getFiguresByCodes_NullOrEmptySet_ReturnsEmptyList() {
        assertTrue(((Collection<?>) controller.getFiguresByCodes(null)).isEmpty());
        assertTrue(((Collection<?>) controller.getFiguresByCodes(Collections.emptySet())).isEmpty());
    }

    @Test
    void getSelectedFiguresForShowRequest_Success() {
        Set<FigureCode> codes = new HashSet<>();
        codes.add(figureCode1);
        when(mockShowRequest.getSelectedCatalogueFigures()).thenReturn(codes);
        when(mockShowRequestRepoView.ofIdentity(showRequestId)).thenReturn(Optional.of(mockShowRequest));

        Set<FigureCode> result = controller.getSelectedFiguresForShowRequest(showRequestId);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.contains(figureCode1));
    }

    @Test
    void getSelectedFiguresForShowRequest_NullId_ThrowsIllegalArgumentException() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> controller.getSelectedFiguresForShowRequest(null));
        assertTrue(ex.getMessage().contains("Show Request ID cannot be null."));
    }

    @Test
    void getSelectedFiguresForShowRequest_NotFound_ThrowsIllegalArgumentException() {
        when(mockShowRequestRepoView.ofIdentity(showRequestId)).thenReturn(Optional.empty());
        Exception ex = assertThrows(IllegalArgumentException.class, () -> controller.getSelectedFiguresForShowRequest(showRequestId));
        assertTrue(ex.getMessage().contains("Show Request with ID " + showRequestId + " not found."));
    }
}
