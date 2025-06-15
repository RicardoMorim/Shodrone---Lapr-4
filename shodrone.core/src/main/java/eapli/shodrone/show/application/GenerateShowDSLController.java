package eapli.shodrone.show.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.show.services.ShowDSLGeneratorService;
import eapli.shodrone.show.services.ShowDSLGeneratorServiceImpl;
import eapli.shodrone.showproposal.domain.ProposalStatus;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.Optional;

/**
 * Controller for generating show DSL from show proposals (US348).
 * This controller is responsible for coordinating the generation of
 * high-level show DSL descriptions from accepted show proposals.
 */
@UseCaseController
public class GenerateShowDSLController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ShowProposalRepository showProposalRepository = PersistenceContext.repositories().showProposals();
    private final ShowDSLGeneratorService dslGeneratorService = new ShowDSLGeneratorServiceImpl();

    /**
     * Generates a show DSL from a show proposal by its ID.
     * Only Drone Techs can perform this operation.
     *
     * @param proposalId the ID of the show proposal
     * @return the generated show DSL as a string
     * @throws IllegalArgumentException if the proposal is not found or invalid
     * @throws IllegalStateException    if the proposal cannot be used to generate DSL
     */
    public String generateShowDSL(Long proposalId) {
        // Authorization - only Drone Techs can generate show DSL
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN);

        // Find the show proposal
        Optional<ShowProposal> proposalOpt = showProposalRepository.ofIdentity(proposalId);
        if (proposalOpt.isEmpty()) {
            throw new IllegalArgumentException("Show proposal with ID " + proposalId + " not found");
        }

        ShowProposal proposal = proposalOpt.get();

        // Check if proposal is accepted (only accepted proposals can be used for DSL generation)
        if (proposal.getStatus() != ProposalStatus.ACCEPTED) {
            throw new IllegalStateException("Only accepted show proposals can be used to generate show DSL");
        }

        // Generate and return the DSL
        return dslGeneratorService.generateShowDSL(proposal);
    }

    /**
     * Validates that a show proposal can be used to generate a valid show DSL.
     * Only Drone Techs can perform this operation.
     *
     * @param proposalId the ID of the show proposal to validate
     * @throws IllegalArgumentException if the proposal is not found or validation fails
     */
    public void validateShowProposal(Long proposalId) {
        // Authorization - only Drone Techs can validate show proposals for DSL generation
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN);

        // Find the show proposal
        Optional<ShowProposal> proposalOpt = showProposalRepository.ofIdentity(proposalId);
        if (proposalOpt.isEmpty()) {
            throw new IllegalArgumentException("Show proposal with ID " + proposalId + " not found");
        }

        ShowProposal proposal = proposalOpt.get();

        // Validate the proposal
        dslGeneratorService.validateShowProposal(proposal);
    }

    /**
     * Generates a show DSL directly from a show proposal object.
     * This method is useful for internal operations or when the proposal is already loaded.
     *
     * @param showProposal the show proposal
     * @return the generated show DSL as a string
     * @throws IllegalArgumentException if the proposal is invalid
     * @throws IllegalStateException    if the proposal cannot be used to generate DSL
     */
    public String generateShowDSL(ShowProposal showProposal) {
        // Authorization - only Drone Techs can generate show DSL
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN);

        if (showProposal == null) {
            throw new IllegalArgumentException("Show proposal cannot be null");
        }

        // Check if proposal is accepted
        if (showProposal.getStatus() != ProposalStatus.ACCEPTED) {
            throw new IllegalStateException("Only accepted show proposals can be used to generate show DSL");
        }

        // Generate and return the DSL
        return dslGeneratorService.generateShowDSL(showProposal);
    }

    /**
     * Lists all accepted show proposals that can be used for DSL generation.
     * Only Drone Techs can perform this operation.
     *
     * @return iterable of accepted show proposals
     */
    public Iterable<ShowProposal> listAcceptedProposalsForDSLGeneration() {
        // Authorization - only Drone Techs can list proposals for DSL generation
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN);

        return showProposalRepository.findByStatus(ProposalStatus.ACCEPTED);
    }
}