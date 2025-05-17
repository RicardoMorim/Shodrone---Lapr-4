package eapli.shodrone.showrequest.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.DTO.FigureDTOMapper;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.figure.repositories.FigureRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.showrequest.domain.*;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTO;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTOMapper;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestUpdateDTO;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.time.LocalDateTime;
import java.util.*;

@UseCaseController
public class EditShowRequestControllerImpl implements EditShowRequestController {

    private final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
    private final ShowRequestRepository showRequestRepoView = PersistenceContext.repositories().showRequests();

    private AuthorizationService authz;
    private ShowRequestRepository showRequestRepo;
    private ShowProposalRepository showProposalRepo;
    private CustomerRepositoryInterface customerRepo;
    private FigureRepository figureRepository;

    private final ShowRequestDTOMapper mapper = new ShowRequestDTOMapper();
    private final FigureDTOMapper figureDTOMapper = new FigureDTOMapper();

    /**
     * Default constructor for normal application use.
     */
    public EditShowRequestControllerImpl() {
        ShowRequestRepository showRequestRepo = PersistenceContext.repositories().showRequests(txCtx);
        ShowProposalRepository showProposalRepo = PersistenceContext.repositories().showProposals(txCtx);
        CustomerRepositoryInterface customerRepo = PersistenceContext.repositories().customers(txCtx);
        FigureRepository figureRepository = PersistenceContext.repositories().figures();
        AuthorizationService authz = AuthzRegistry.authorizationService();
    }

    EditShowRequestControllerImpl(
            CustomerRepositoryInterface customerRepository,
            ShowRequestRepository showRequestRepository,
            ShowProposalRepository showProposalRepository,
            FigureRepository figureRepository,
            AuthorizationService authzService
    ) {
        this.customerRepo = customerRepository;
        this.showRequestRepo = showRequestRepository;
        this.showProposalRepo = showProposalRepository;
        this.figureRepository = figureRepository;
        this.authz = authzService;
    }

    @Override
    public Iterable<ShowRequestDTO> listEditableShowRequestsByClient(String customerVatStr) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);
        VATNumber vat;
        try {
            vat = VATNumber.valueOf(customerVatStr);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid Customer VAT number format.", e);
        }

        if (!customerRepo.containsOfIdentity(vat)) {
            throw new IllegalArgumentException("Customer with VAT " + customerVatStr + " not found.");
        }
        return mapper.toDTOList(showRequestRepo.findEditableByCustomerVat(vat));
    }

    @Override
    public ShowRequest updateShowRequest(Long showRequestId, ShowRequestUpdateDTO updateDTO)
            throws IllegalArgumentException, ConcurrencyException, IntegrityViolationException {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);

        if (showRequestId == null) {
            throw new IllegalArgumentException("Show Request ID cannot be null.");
        }
        if (updateDTO == null) {
            throw new IllegalArgumentException("Update DTO cannot be null.");
        }

        txCtx.beginTransaction();
        boolean committed = false; // Flag to track if commit was successful
        try {
            Optional<ShowRequest> optRequest = showRequestRepo.ofIdentity(showRequestId);
            if (optRequest.isEmpty()) {
                // Removed txCtx.rollback(); from here
                throw new IllegalArgumentException("Show Request with ID " + showRequestId + " not found.");
            }

            ShowRequest request = optRequest.get();

            if (request.getStatus() != RequestStatus.PENDING) {
                // Removed txCtx.rollback(); from here
                throw new IllegalStateException("Show Request is not in PENDING status and cannot be edited.");
            }
            if (showProposalRepo.existsByShowRequestIdentity(request.identity())) {
                // Removed txCtx.rollback(); from here
                throw new IllegalStateException("Show Request cannot be edited as it already has associated proposals.");
            }

            if (updateDTO.isPlaceBeingUpdated()) {
                updateDTO.getNewStreet().ifPresent(request::updateStreet);
                updateDTO.getNewCity().ifPresent(request::updateCity);
                updateDTO.getNewZipCode().ifPresent(request::updateZipCode);
                updateDTO.getNewCountry().ifPresent(request::updateCountry);
            }

            // Validate and update show date/time
            final LocalDateTime[] newShowDateTimeHolder = {null}; // Holder for effective new date/time
            updateDTO.getNewShowDateTime().ifPresent(val -> {
                if (val.isBefore(LocalDateTime.now().plusHours(24))) {
                    // Removed txCtx.rollback(); but the exception will be caught and finally will rollback
                    throw new IllegalArgumentException("Show date and time must be at least 24 hours in the future.");
                }
                newShowDateTimeHolder[0] = val; // Store for update after all validations pass
            });
            if (newShowDateTimeHolder[0] != null) {
                request.updateTime(Time.valueOf(newShowDateTimeHolder[0]));
            }


            updateDTO.getNewRequestedDroneCount().ifPresent(val -> request.updateRequestedDroneCount(RequestedDroneCount.valueOf(val)));
            updateDTO.getNewDurationMinutes().ifPresent(val -> request.updateDuration(Duration.valueOf(val)));
            updateDTO.getNewShowDescription().ifPresent(val -> request.updateDescription(ShowDescription.valueOf(val)));
            updateDTO.getNewExclusivityRequirements().ifPresent(val -> request.updateExclusivityRequirements(ExclusivityRequirements.valueOf(val)));

            Optional<Set<FigureCode>> figuresOpt = updateDTO.getNewSelectedCatalogueFigures();
            if (figuresOpt.isPresent()) {
                request.clearSelectedCatalogueFigures();
                Set<FigureCode> finalFigures = figuresOpt.get();
                // if just for readability, as it wil always be true, even tough it's an optional
                if (finalFigures != null) {
                    for (FigureCode fc : finalFigures) {
                        request.addCatalogueFigure(fc);
                    }
                }
            }

            ShowRequest savedRequest = showRequestRepo.save(request);
            txCtx.commit(); // Commit only on full success
            committed = true; // Mark as committed
            return savedRequest;

        } catch (IllegalArgumentException | IllegalStateException | ConcurrencyException |
                 IntegrityViolationException e) {
            // These are "expected" application exceptions.
            // The transaction will be rolled back by the finally block if not committed.
            throw e; // Rethrow the original exception
        } catch (Exception e) {
            // This catches other unexpected runtime exceptions.
            // The transaction will be rolled back by the finally block if not committed.
            // Consider logging the original exception e here
            throw new RuntimeException("An unexpected error occurred while updating show request.", e);
        } finally {
            if (!committed && txCtx.isActive()) {
                txCtx.rollback();
            }
        }
    }

    @Override
    public ShowRequestDTO getShowRequestDetails(Long showRequestId) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);

        if (showRequestId == null) {
            throw new IllegalArgumentException("Show Request ID cannot be null.");
        }


        Optional<ShowRequest> optRequest = showRequestRepoView.ofIdentity(showRequestId);
        if (optRequest.isEmpty()) {
            throw new IllegalArgumentException("Show Request with ID " + showRequestId + " not found.");
        }

        ShowRequest request = optRequest.get();

        return mapper.toDTO(request);
    }

    @Override
    public Iterable<FigureDTO> getFiguresByCodes(Set<FigureCode> figureCodes) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);
        if (figureCodes == null || figureCodes.isEmpty()) {
            return Collections.emptyList();
        }
        List<Figure> figures = new ArrayList<>();
        for (FigureCode code : figureCodes) {
            // Assuming FigureRepository has ofIdentity method
            figureRepository.ofIdentity(code).ifPresent(figures::add);
        }
        return figureDTOMapper.toDTOList(figures);
    }

    @Override
    public Set<FigureCode> getSelectedFiguresForShowRequest(Long showRequestId) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);
        if (showRequestId == null) {
            throw new IllegalArgumentException("Show Request ID cannot be null.");
        }

        Optional<ShowRequest> optRequest = showRequestRepoView.ofIdentity(showRequestId);
        if (optRequest.isEmpty()) {
            // Or return empty set if preferred for "not found"
            throw new IllegalArgumentException("Show Request with ID " + showRequestId + " not found.");
        }

        return optRequest.get().getSelectedCatalogueFigures();
    }
}