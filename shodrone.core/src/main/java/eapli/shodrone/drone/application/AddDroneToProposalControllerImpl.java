package eapli.shodrone.drone.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.drone.domain.Drone;
import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.drone.repositories.DroneInventory;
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
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * The type Add drone to proposal controller.
 */
@UseCaseController
public class AddDroneToProposalControllerImpl implements AddDroneToProposalController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AddDroneToProposalControllerImpl.class);

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ShowProposalDTOMapper dtoMapper = new ShowProposalDTOMapper();
    private final ShowProposalRepository proposalRepoBase = PersistenceContext.repositories().showProposals();
    private final DroneInventory droneInventoryBase = PersistenceContext.repositories().drone();


    @Override
    public Iterable<ShowProposalDTO> listProposalsForDroneAddition() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);

        List<ShowProposalDTO> result = new ArrayList<>();
        for (ShowProposal proposal : proposalRepoBase.findByStatus(ProposalStatus.PENDING)) {
            result.add(dtoMapper.toDTO(proposal));
        }
        return result;
    }

    @Override
    public Iterable<DroneModel> listAvailableDroneModels() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        return droneInventoryBase.findAllAvailableModels();
    }

    @Override
    public Map<DroneModel, Integer> getInventoryCount() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        Iterable<Drone> activeDrones = droneInventoryBase.findAllActive();

        return StreamSupport.stream(activeDrones.spliterator(), false)
                .collect(Collectors.groupingBy(
                        Drone::getDroneModel,
                        Collectors.summingInt(drone -> 1)
                ));
    }

    @Override
    public ShowProposalDTO addDroneModelToProposal(Long proposalId, String droneModelName, int quantity)
            throws IllegalArgumentException, IllegalStateException {

        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        final TransactionalContext tx = PersistenceContext.repositories().newTransactionalContext();
        try {
            tx.beginTransaction();

            final ShowProposalRepository proposalRepoTx = PersistenceContext.repositories().showProposals(tx);
            final DroneInventory droneInventoryTx = PersistenceContext.repositories().drone(tx);

            ShowProposal proposal = proposalRepoTx.ofIdentity(proposalId)
                    .orElseThrow(() -> new IllegalArgumentException("Proposal not found with ID: " + proposalId));

            if (proposal.getStatus() != ProposalStatus.PENDING) {
                throw new IllegalStateException("Only pending proposals can be modified");
            }

            DroneModel droneModel = droneInventoryTx.findModelByName(droneModelName)
                    .orElseThrow(() -> new IllegalArgumentException("Drone model not found: " + droneModelName));

            int availableCountInSystem = droneInventoryTx.countActiveDronesByModel(droneModel);

            if (quantity > availableCountInSystem) {
                throw new IllegalStateException(String.format(
                        "Not enough drones of model %s available. Requested total for this proposal: %d, Total available in system: %d",
                        droneModel.identity(), quantity, availableCountInSystem));
            }

            proposal.addDroneModel(droneModel, quantity);

            ShowProposal savedProposal = proposalRepoTx.save(proposal);
            tx.commit();

            LOGGER.info("Set quantity of drones of model {} to {} for proposal {}", droneModelName, quantity, proposalId);
            return dtoMapper.toDTO(savedProposal);

        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            LOGGER.error("Error adding/updating drone model in proposal with ID {}: {}", proposalId, e.getMessage(), e);
            if (e instanceof IllegalArgumentException || e instanceof IllegalStateException) {
                throw e;
            }
            throw new RuntimeException("Error processing request to add drone model to proposal.", e);
        } finally {
            tx.close();
        }
    }
}