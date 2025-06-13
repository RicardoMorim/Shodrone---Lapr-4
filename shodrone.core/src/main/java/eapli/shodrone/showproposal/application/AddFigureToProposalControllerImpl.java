package eapli.shodrone.showproposal.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * The type Add figure to proposal controller.
 */
@UseCaseController
public class AddFigureToProposalControllerImpl implements AddFigureToProposalController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ShowProposalDTOMapper proposalMapper = new ShowProposalDTOMapper();

    @Override
    public Iterable<ShowProposalDTO> listAvailableProposalsForFigureAddition() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        List<ShowProposalDTO> result = new ArrayList<>();
        for (ShowProposal proposal : PersistenceContext.repositories().showProposals().findByStatus(eapli.shodrone.showproposal.domain.ProposalStatus.PENDING)) {
            result.add(proposalMapper.toDTO(proposal));
        }
        return result;
    }

    @Override
    public Iterable<Figure> listActiveFigures() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        return PersistenceContext.repositories().figures().findAllActive();
    }

    @Override
    public ShowProposalDTO addFigureToProposal(Long proposalId, FigureCode figureCode, Map<String, String> droneTypeToModelMapping) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);

        TransactionalContext tx = PersistenceContext.repositories().newTransactionalContext();
        ShowProposalRepository proposalRepo = PersistenceContext.repositories().showProposals(tx);
        FigureLibrary figureRepo = PersistenceContext.repositories().figures(tx);

        try {
            tx.beginTransaction();

            Optional<ShowProposal> proposalOpt = proposalRepo.ofIdentity(proposalId);
            if (proposalOpt.isEmpty()) {
                throw new IllegalArgumentException("Proposal not found.");
            }
            ShowProposal proposal = proposalOpt.get();

            Optional<Figure> figureOpt = figureRepo.findByCode(figureCode);
            if (figureOpt.isEmpty() || !figureOpt.get().isActive()) {
                throw new IllegalArgumentException("Figure not found or inactive.");
            }
            Figure figure = figureOpt.get();

            // STEP: Business rules: no consecutive duplicates, mapping completeness, etc.
            //ShowProposalFigure proposalFigure = new ShowProposalFigure(figure, proposal.getFigures().size() + 1, droneTypeToModelMapping);
            //proposal.addFigure(proposalFigure);

            proposalRepo.save(proposal);
            tx.commit();

            return proposalMapper.toDTO(proposal);
        } catch (Exception e) {
            tx.rollback();
            throw e;
        }
    }
}