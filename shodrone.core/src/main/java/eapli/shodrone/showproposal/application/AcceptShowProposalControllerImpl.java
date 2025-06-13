package eapli.shodrone.showproposal.application;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.pubsub.EventPublisher;
import eapli.framework.infrastructure.pubsub.PubSubRegistry;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.ProposalStatus;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTOMapper;
import eapli.shodrone.showproposal.domain.events.ShowProposalAcceptedEvent;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.ArrayList;
import java.util.List;

public class AcceptShowProposalControllerImpl {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ShowProposalDTOMapper proposalMapper = new ShowProposalDTOMapper();
    private final EventPublisher eventPublisher = PubSubRegistry.publisher();

    public AcceptShowProposalControllerImpl() {
        // Default constructor
    }

    public Iterable<ShowProposalDTO> listAcceptedProposals() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        List<ShowProposalDTO> result = new ArrayList<>();
        for (ShowProposal proposal : PersistenceContext.repositories().showProposals().findByStatus(ProposalStatus.ACCEPTED)) {
            result.add(proposalMapper.toDTO(proposal));
        }
        return result;
    }

    public Iterable<ShowProposalDTO> listAcceptedShowRequestsByClient(String number) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        List<ShowProposalDTO> result = new ArrayList<>();
        for (ShowProposal proposal : PersistenceContext.repositories().showProposals().findByAcceptedCustomerVat(VATNumber.valueOf(number))) {
            result.add(proposalMapper.toDTO(proposal));
        }
        return result;
    }

    public void initiateShowCreationFromShowPoposal(ShowProposalDTO showProposalDTO) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);

        ShowProposalRepository proposals = PersistenceContext.repositories().showProposals();

        ShowProposal proposal = proposals.findByShowProposalId(showProposalDTO.id)
                .orElseThrow(() -> new IllegalArgumentException("Show proposal not found for the given show request ID."));


        if (proposal.getStatus() != ProposalStatus.ACCEPTED) {
            throw new IllegalStateException("Show proposal is not in a PENDING state.");
        }


        TransactionalContext tx = PersistenceContext.repositories().newTransactionalContext();
        try {

            tx.beginTransaction();

            // Update the proposal status to ACCEPTED
            proposal.markShowCreated();
            proposals.save(proposal);
            
            tx.commit();
            
            eventPublisher.publish(new ShowProposalAcceptedEvent(showProposalDTO));


        } catch (Exception e) {
            tx.rollback();
            throw new RuntimeException("Error while accepting show proposal: " + e.getMessage(), e);
        }


    }

}
