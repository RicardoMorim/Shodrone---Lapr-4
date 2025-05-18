package eapli.shodrone.showProposal.Application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.pubsub.EventPublisher;
import eapli.framework.infrastructure.pubsub.PubSubRegistry;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showProposal.Application.EventHandlers.ShowRequestAcceptedForProposalEvent;
import eapli.shodrone.showProposal.domain.ExclusivityContract;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTO;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTOMapper;
import eapli.shodrone.showrequest.domain.RequestStatus;
import eapli.shodrone.showrequest.domain.ShowRequest;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

/**
 * The type Accept show request controller eventful.
 */
@UseCaseController
@RequiredArgsConstructor
public class AcceptShowRequestControllerEventfulImpl implements AcceptShowRequestController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    // Repositories will be obtained without explicit transaction context for eventful style
    private final ShowRequestRepository showRequestRepo = PersistenceContext.repositories().showRequests();
    private final ShowProposalRepository showProposalRepo = PersistenceContext.repositories().showProposals();
    private final ShowRequestDTOMapper mapper = new ShowRequestDTOMapper();
    private final EventPublisher dispatcher = PubSubRegistry.publisher();

    @Override
    public Iterable<ShowRequestDTO> listPendingShowRequests() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);
        return mapper.toDTOList(showRequestRepo.findPendingRequests());
    }



    @Override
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
    public void initiateProposalCreationForShowRequest(Long showRequestId, ExclusivityContract contract)
            throws IllegalArgumentException, IllegalStateException, ConcurrencyException, IntegrityViolationException {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);

        if (showRequestId == null) {
            throw new IllegalArgumentException("Show Request ID cannot be null.");
        }
        if (contract == null) {
            throw new IllegalArgumentException("Exclusivity Contract cannot be null.");
        }

        Optional<ShowRequest> optRequest = showRequestRepo.ofIdentity(showRequestId);
        if (optRequest.isEmpty()) {
            throw new IllegalArgumentException("Show Request with ID " + showRequestId + " not found.");
        }

        ShowRequest request = optRequest.get();
        // Crucial Check 1: Must be PENDING
        if (request.getStatus() != RequestStatus.PENDING) {
            throw new IllegalStateException("Show Request with ID " + showRequestId + " is not in PENDING status. Current status: " + request.getStatus());
        }

        // Crucial Check 2: No existing proposal
        if (showProposalRepo.existsByShowRequestIdentity(request.identity())) {
            throw new IllegalStateException("A proposal already exists for Show Request ID " + showRequestId + ".");
        }


        request.markAsProposalCreated();
        showRequestRepo.save(request);

        // Publish the event
        final ShowRequestAcceptedForProposalEvent event = new ShowRequestAcceptedForProposalEvent(request.identity(), contract);
        dispatcher.publish(event);
    }
}