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
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTO;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTOMapper;
import eapli.shodrone.showrequest.domain.RequestStatus;
import eapli.shodrone.showrequest.domain.ShowRequest;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.Optional;

/**
 * The type Accept show request controller.
 */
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

    /**
     * Validates a show request, marks it for proposal creation.
     * This implementation uses a transactional context.
     *
     * @param showRequestId The ID of the ShowRequest to accept.
     * @param contract      The exclusivity contract details for the proposal (used by event handler, not directly here).
     * @throws IllegalArgumentException if inputs are invalid, request not found/not pending, etc.
     * @throws IllegalStateException    if the request is not in a valid state or a proposal already exists.
     * @throws ConcurrencyException     if a data concurrency issue occurs.
     * @throws IntegrityViolationException if a data integrity issue occurs.
     */
    @Override
    public void initiateProposalCreationForShowRequest(Long showRequestId, ExclusivityContract contract)
            throws IllegalArgumentException, IllegalStateException, ConcurrencyException, IntegrityViolationException {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);

        if (showRequestId == null) {
            throw new IllegalArgumentException("Show Request ID cannot be null.");
        }
        // Although 'contract' is not directly used to create the proposal in *this* method
        // (as per the event-driven version's logic which this adapts),
        // it's kept for signature consistency and potential future use or validation.
        if (contract == null) {
            throw new IllegalArgumentException("Exclusivity Contract cannot be null.");
        }

        txCtx.beginTransaction();
        try {
            Optional<ShowRequest> optRequest = showRequestRepo.ofIdentity(showRequestId);
            if (optRequest.isEmpty()) {
                txCtx.rollback(); // Rollback before throwing
                throw new IllegalArgumentException("Show Request with ID " + showRequestId + " not found.");
            }

            ShowRequest request = optRequest.get();
            // Crucial Check 1: Must be PENDING
            if (request.getStatus() != RequestStatus.PENDING) {
                txCtx.rollback(); // Rollback before throwing
                throw new IllegalStateException("Show Request with ID " + showRequestId + " is not in PENDING status. Current status: " + request.getStatus());
            }

            // Crucial Check 2: No existing proposal
            // This check might need to be adapted if the proposal creation is now synchronous within this method
            // or if it's still handled by a separate process/event listener.
            // For now, keeping it as per the original logic.
            if (showProposalRepo.existsByShowRequestIdentity(request.identity())) {
                txCtx.rollback(); // Rollback before throwing
                throw new IllegalStateException("A proposal already exists for Show Request ID " + showRequestId + ".");
            }

            request.markAsProposalCreated();
            showRequestRepo.save(request);

            txCtx.commit();
        } catch (final ConcurrencyException | IntegrityViolationException e) {
            txCtx.rollback();
            // Log or handle more specifically if needed
            throw e; // Re-throw to allow UI to handle
        } catch (final IllegalArgumentException | IllegalStateException e) {
            // Rollback was already called for these specific exceptions if they originated within the try block
            // If they are thrown by authz or input validation before txCtx.beginTransaction(), no rollback is needed.
            if (txCtx.isActive()) { // Check if transaction was active before re-throwing
                txCtx.rollback();
            }
            throw e;
        } catch (final Exception e) { // Catch any other unexpected exception
            if (txCtx.isActive()) {
                txCtx.rollback();
            }
            // Wrap in a runtime exception or handle as appropriate
            throw new RuntimeException("An unexpected error occurred during proposal initiation.", e);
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



}