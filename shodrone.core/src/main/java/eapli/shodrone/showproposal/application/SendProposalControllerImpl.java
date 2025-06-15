package eapli.shodrone.showproposal.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.ProposalStatus;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.showproposal.services.ProposalFormatterService;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

/**
 * The type Send proposal controller.
 */
public class SendProposalControllerImpl implements SendProposalController {
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ShowProposalRepository repository = PersistenceContext.repositories().showProposals();
    private final ProposalFormatterService formatterService = new ProposalFormatterService();

    @Override
    public Iterable<ShowProposal> listPendingProposals() {
        authz.ensureAuthenticatedUserHasAnyOf(
                ShodroneRoles.CRM_COLLABORATOR,
                ShodroneRoles.CRM_MANAGER,
                ShodroneRoles.ADMIN
        );
        return repository.findPendingProposals();
    }

    @Override
    public ShowProposal getProposalByIndex(Iterable<ShowProposal> proposals, int index) {
        int currentIndex = 0;
        for (ShowProposal proposal : proposals) {
            if (currentIndex == index) {
                return proposal;
            }
            currentIndex++;
        }
        throw new IllegalArgumentException("Invalid index: " + index);
    }

    @Override
    public void sendProposalToCustomer(ShowProposal proposal) {
        if (proposal.getStatus() != ProposalStatus.PENDING) {
            throw new IllegalStateException("Proposal must be in PENDING status to be sent.");
        }

        String formattedProposal = formatterService.formatProposal(proposal, ProposalFormatterService.Format.PDF);
        System.out.println("Formatted Proposal: " + formattedProposal);

        proposal.markAsSent();
        repository.save(proposal);

        System.out.println("Proposal sent successfully!");
    }
}