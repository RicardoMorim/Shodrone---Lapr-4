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

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();

    private final ShowRequestRepository showRequestRepoView = PersistenceContext.repositories().showRequests();
    private final ShowRequestRepository showRequestRepo = PersistenceContext.repositories().showRequests(txCtx);
    private final ShowProposalRepository showProposalRepo = PersistenceContext.repositories().showProposals(txCtx);
    private final CustomerRepositoryInterface customerRepo = PersistenceContext.repositories().customers(txCtx);
    private final ShowRequestDTOMapper mapper = new ShowRequestDTOMapper();


    private final FigureRepository figureRepository = PersistenceContext.repositories().figures();
    private final FigureDTOMapper figureDTOMapper = new FigureDTOMapper();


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
        try {
            Optional<ShowRequest> optRequest = showRequestRepo.ofIdentity(showRequestId);
            if (optRequest.isEmpty()) {
                txCtx.rollback();
                throw new IllegalArgumentException("Show Request with ID " + showRequestId + " not found.");
            }

            ShowRequest request = optRequest.get();

            if (request.getStatus() != RequestStatus.PENDING) {
                txCtx.rollback();
                throw new IllegalStateException("Show Request is not in PENDING status and cannot be edited.");
            }
            if (showProposalRepo.existsByShowRequestIdentity(request.identity())) {
                txCtx.rollback();
                throw new IllegalStateException("Show Request cannot be edited as it already has associated proposals.");
            }

            if (updateDTO.isPlaceBeingUpdated()) {
                updateDTO.getNewStreet().ifPresent(request::updateStreet);
                updateDTO.getNewCity().ifPresent(request::updateCity);
                updateDTO.getNewZipCode().ifPresent(request::updateZipCode);
                updateDTO.getNewCountry().ifPresent(request::updateCountry);
            }

            updateDTO.getNewShowDateTime().ifPresent(val -> {
                if (val.isBefore(LocalDateTime.now().plusHours(24))) {
                    throw new IllegalArgumentException("Show date and time must be at least 24 hours in the future.");
                }
                request.updateTime(Time.valueOf(val));
            });
            updateDTO.getNewRequestedDroneCount().ifPresent(val -> request.updateRequestedDroneCount(RequestedDroneCount.valueOf(val)));
            updateDTO.getNewDurationMinutes().ifPresent(val -> request.updateDuration(Duration.valueOf(val)));
            updateDTO.getNewShowDescription().ifPresent(val -> request.updateDescription(ShowDescription.valueOf(val)));
            updateDTO.getNewExclusivityRequirements().ifPresent(val -> request.updateExclusivityRequirements(ExclusivityRequirements.valueOf(val)));


            Optional<Set<FigureCode>> figuresOpt = updateDTO.getNewSelectedCatalogueFigures();
            // If figuresOpt is empty, it means the figures part of DTO was not set,
            // implying no change to figures was intended via this DTO field.
            // If an empty set is passed, it means "remove all figures".
            // so we clear all the figures and add the new ones if any only if figuresOpt is present.
            if (figuresOpt.isPresent()) {
                request.clearSelectedCatalogueFigures(); // Clear existing figures
                Set<FigureCode> finalFigures = figuresOpt.get();
                if (finalFigures != null) {
                    for (FigureCode fc : finalFigures) {
                        request.addCatalogueFigure(fc); // Add new figures
                    }
                }
            }


            ShowRequest savedRequest = showRequestRepo.save(request);
            txCtx.commit();
            return savedRequest;

        } catch (IllegalArgumentException | IllegalStateException | ConcurrencyException | IntegrityViolationException e) {
            txCtx.rollback();
            throw e;
        } catch (Exception e) {
            txCtx.rollback();
            throw new RuntimeException("An unexpected error occurred while updating show request.", e);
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
}