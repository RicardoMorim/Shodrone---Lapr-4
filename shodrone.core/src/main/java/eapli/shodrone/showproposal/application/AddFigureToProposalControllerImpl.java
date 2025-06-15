package eapli.shodrone.showproposal.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.drone.domain.DroneType;
import eapli.shodrone.drone.domain.dto.DroneModelDTO;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.figure.repositories.FigureLibrary;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.ShowProposalFigure;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTOMapper;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

/**
 * The type Add figure to proposal controller.
 */
@UseCaseController
public class AddFigureToProposalControllerImpl implements AddFigureToProposalController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AddFigureToProposalControllerImpl.class);

    private final TransactionalContext tx = PersistenceContext.repositories().newTransactionalContext();
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ShowProposalRepository proposalRepo = PersistenceContext.repositories().showProposals(tx);
    private final FigureLibrary figureRepo = PersistenceContext.repositories().figures(tx);
    private final ShowProposalDTOMapper dtoMapper = new ShowProposalDTOMapper();

    @Override
    public Iterable<ShowProposalDTO> listAvailableProposalsForFigureAddition() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        List<ShowProposalDTO> result = new ArrayList<>();
        for (ShowProposal proposal : proposalRepo.findByStatus(eapli.shodrone.showproposal.domain.ProposalStatus.PENDING)) {
            result.add(dtoMapper.toDTO(proposal));
        }
        return result;
    }

    @Override
    public Iterable<Figure> listActiveFigures() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        List<Figure> result = new ArrayList<>();
        for (Figure figure : figureRepo.findAllActive()) {
            if (figure.isActive()) {
                result.add(figure);
            }
        }
        return result;
    }

    @Override
    public Set<DroneType> getRequiredDroneTypesForFigure(FigureCode figureCode) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);

        try {
            tx.beginTransaction();

            Set<DroneType> drones = figureRepo.findByCode(figureCode).orElseThrow(() -> new IllegalArgumentException("Figure not found: " + figureCode)).droneTypes();

            tx.commit();
            return drones;

        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            LOGGER.error("Error getting required drone types for figure {}: {}", figureCode, e.getMessage(), e);
            throw e;
        }

    }

    @Override
    public Iterable<DroneModel> listAvailableDroneModels() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        return PersistenceContext.repositories().drone().findAllAvailableModels();
    }

    @Override
    public ShowProposalDTO addFigureToProposal(Long proposalId, FigureCode figureCode, Map<String, String> droneTypeToModelMapping) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);

        if (proposalId == null || figureCode == null || droneTypeToModelMapping == null || droneTypeToModelMapping.isEmpty()) {
            throw new IllegalArgumentException("Proposal, figure, and mapping must be provided.");
        }
        try {
            tx.beginTransaction();
            ShowProposal proposal = proposalRepo.ofIdentity(proposalId)
                    .orElseThrow(() -> new IllegalArgumentException("Proposal not found with ID: " + proposalId));
            if (proposal.getStatus() != eapli.shodrone.showproposal.domain.ProposalStatus.PENDING) {
                throw new IllegalStateException("Only pending proposals can be modified.");
            }

            Figure figure = figureRepo.findByCode(figureCode)
                    .orElseThrow(() -> new IllegalArgumentException("Figure not found: " + figureCode));
            if (!figure.isActive()) {
                throw new IllegalArgumentException("Figure is not active.");
            }

            // Validate mapping covers all required drone types
            Set<String> requiredTypes = new HashSet<>();
            figure.droneTypes().forEach(dt -> requiredTypes.add(dt.toString()));
            if (!droneTypeToModelMapping.keySet().containsAll(requiredTypes)) {
                throw new IllegalArgumentException("Mapping must cover all required drone types: " + requiredTypes);
            }

            // Determine position (next in sequence)
            int position = proposal.getFigures().size() + 1;

            ShowProposalFigure proposalFigure = ShowProposalFigure.valueOf(figure, position, droneTypeToModelMapping);
            proposal.addFigure(proposalFigure);

            ShowProposal savedProposal = proposalRepo.save(proposal);
            tx.commit();

            LOGGER.info("Added figure {} to proposal {}", figureCode, proposalId);
            return dtoMapper.toDTO(savedProposal);

        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            LOGGER.error("Error adding figure {} to proposal {}: {}", figureCode, proposalId, e.getMessage(), e);
            throw e;
        } finally {
            tx.close();
        }
    }
}