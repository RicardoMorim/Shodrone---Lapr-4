package eapli.shodrone.drone.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.ProposalStatus;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTOMapper;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * The type Remove drone from proposal controller.
 */
@UseCaseController
public class RemoveDroneFromProposalControllerImpl implements RemoveDroneFromProposalController {

    private static final Logger LOGGER = LoggerFactory.getLogger(RemoveDroneFromProposalControllerImpl.class);

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ShowProposalRepository proposalRepo = PersistenceContext.repositories().showProposals();
    private final ShowProposalDTOMapper dtoMapper = new ShowProposalDTOMapper();

    @Override
    public Iterable<ShowProposalDTO> listPendingProposals() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        List<ShowProposalDTO> result = new ArrayList<>();
        for (ShowProposal proposal : proposalRepo.findByStatus(ProposalStatus.PENDING)) {
            result.add(dtoMapper.toDTO(proposal));
        }
        return result;
    }

    @Override
    public ShowProposalDTO getProposalDetails(Long proposalId) throws IllegalArgumentException {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        ShowProposal proposal = proposalRepo.ofIdentity(proposalId)
                .orElseThrow(() -> new IllegalArgumentException("Proposal not found with ID: " + proposalId));
        return dtoMapper.toDTO(proposal);
    }

    @Override
    public ShowProposalDTO removeDroneQuantityFromProposal(Long proposalId, String droneModelName, int quantityToRemove)
            throws IllegalArgumentException, IllegalStateException {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);

        if (quantityToRemove <= 0) {
            throw new IllegalArgumentException("Quantity to remove must be positive.");
        }

        final TransactionalContext tx = PersistenceContext.repositories().newTransactionalContext();
        try {
            tx.beginTransaction();
            final ShowProposalRepository proposalRepoTx = PersistenceContext.repositories().showProposals(tx);

            ShowProposal proposal = proposalRepoTx.ofIdentity(proposalId)
                    .orElseThrow(() -> new IllegalArgumentException("Proposal not found with ID: " + proposalId));

            if (proposal.getStatus() != ProposalStatus.PENDING) {
                throw new IllegalStateException("Only pending proposals can be modified.");
            }

            proposal.removeDroneQuantity(droneModelName, quantityToRemove);

            ShowProposal savedProposal = proposalRepoTx.save(proposal);
            tx.commit();

            LOGGER.info("Successfully removed {} drones of model {} from proposal {}", quantityToRemove, droneModelName, proposalId);
            return dtoMapper.toDTO(savedProposal);

        } catch (IllegalArgumentException | IllegalStateException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            LOGGER.error("Error removing {} drones of model {} from proposal {}: {}", quantityToRemove, droneModelName, proposalId, e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            LOGGER.error("Unexpected error removing {} drones of model {} from proposal {}: {}", quantityToRemove, droneModelName, proposalId, e.getMessage(), e);

            throw new RuntimeException("Error processing request to remove drone model from proposal.", e);
        } finally {
            tx.close();
        }
    }
}