package eapli.shodrone.showProposal.Application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showProposal.domain.ExclusivityContract;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.showrequest.domain.*;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTO;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTOMapper;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.Optional;

@UseCaseController
public class AcceptShowRequestControllerImpl implements AcceptShowRequestController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
    private final ShowRequestRepository showRequestRepo = PersistenceContext.repositories().showRequests(txCtx);
    private final ShowProposalRepository showProposalRepo = PersistenceContext.repositories().showProposals(txCtx);
    private final ShowRequestDTOMapper mapper = new ShowRequestDTOMapper();

    @Override
    public Iterable<ShowRequestDTO> listPendingShowRequests() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);
        return mapper.toDTOList(showRequestRepo.findPendingRequests());
    }

    @Override
    public ShowProposal acceptShowRequestAndCreateProposal(Long showRequestId, String initialExclusivityContractDetails)
            throws IllegalArgumentException, IllegalStateException, ConcurrencyException, IntegrityViolationException {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);

        if (showRequestId == null) {
            throw new IllegalArgumentException("Show Request ID cannot be null.");
        }
        if (initialExclusivityContractDetails == null || initialExclusivityContractDetails.trim().isEmpty()) {
            throw new IllegalArgumentException("Initial exclusivity contract details cannot be empty.");
        }

        txCtx.beginTransaction();

        try {
            Optional<ShowRequest> optRequest = showRequestRepo.ofIdentity(showRequestId);
            if (optRequest.isEmpty()) {
                txCtx.rollback(); // Rollback before throwing
                throw new IllegalArgumentException("Show Request with ID " + showRequestId + " not found.");
            }

            ShowRequest request = optRequest.get();
            if (request.getStatus() != RequestStatus.PENDING) {
                txCtx.rollback(); // Rollback before throwing
                throw new IllegalStateException("Show Request with ID " + showRequestId + " is not in PENDING status.");
            }

            // Check if a proposal already exists for this request (double-check, though status should prevent)
            if (showProposalRepo.existsByShowRequestIdentity(request.identity())) {
                txCtx.rollback();
                throw new IllegalStateException("A proposal already exists for Show Request ID " + showRequestId + ".");
            }

            request.markAsProposalCreated();
            showRequestRepo.save(request);

            ExclusivityContract contract = ExclusivityContract.valueOf(initialExclusivityContractDetails);
            ShowProposal newProposal = new ShowProposal(request, contract);
            newProposal = showProposalRepo.save(newProposal);

            txCtx.commit();
            return newProposal;

        } catch (IllegalArgumentException | IllegalStateException | ConcurrencyException | IntegrityViolationException e) {
            txCtx.rollback();
            throw e;
        } catch (Exception e) {
            txCtx.rollback();
            throw new RuntimeException("An unexpected error occurred while accepting show request.", e);
        }
    }

    public Iterable<ShowRequestDTO> listPendingShowRequestsByClient(String customerVatStr) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);
        VATNumber vat;
        try {
            vat = VATNumber.valueOf(customerVatStr);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid Customer VAT number format.", e);
        }
        // Assuming findPendingByCustomerVat is implemented in JpaShowRequestRepository
        return mapper.toDTOList(showRequestRepo.findPendingByCustomerVat(vat));
    }


    @Override
    public ShowProposal acceptShowRequestAndCreateProposal(Long showRequestId, ExclusivityContract contract)
            throws IllegalArgumentException, IllegalStateException, ConcurrencyException, IntegrityViolationException {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);

        if (showRequestId == null) {
            throw new IllegalArgumentException("Show Request ID cannot be null.");
        }
        if (contract == null) {
            throw new IllegalArgumentException("Exclusivity Contract cannot be null.");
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
                throw new IllegalStateException("Show Request with ID " + showRequestId + " is not in PENDING status. Current status: " + request.getStatus());
            }

            // Check if a proposal already exists for this request
            if (showProposalRepo.existsByShowRequestIdentity(request.identity())) {
                txCtx.rollback();
                throw new IllegalStateException("A proposal already exists for Show Request ID " + showRequestId + ".");
            }

            request.markAsProposalCreated();
            ShowRequest updatedRequest = showRequestRepo.save(request);

            ShowProposal newProposal = new ShowProposal(updatedRequest, contract);
            ShowProposal savedProposal = showProposalRepo.save(newProposal);

            txCtx.commit();
            return savedProposal;

        } catch (IllegalArgumentException | IllegalStateException | ConcurrencyException | IntegrityViolationException e) {
            if (txCtx.isActive()) {
                txCtx.rollback();
            }
            throw e;
        } catch (Exception e) {
            if (txCtx.isActive()) {
                txCtx.rollback();
            }
            throw new RuntimeException("An unexpected error occurred while accepting show request for proposal.", e);
        }
    }
}