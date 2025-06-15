package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.show.domain.Show;
import eapli.shodrone.show.repositories.ShowRepository;
import eapli.shodrone.showproposal.domain.ProposalStatus;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ShowBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(ShowBootstrapper.class);
    private final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
    private final ShowProposalRepository proposalRepo = PersistenceContext.repositories().showProposals(txCtx);
    private final ShowRepository showRepo = PersistenceContext.repositories().show(txCtx);

    @Override
    public boolean execute() {
        try {
            txCtx.beginTransaction();

            int createdCount = 0;
            Iterable<ShowProposal> acceptedProposals = proposalRepo.findByStatus(ProposalStatus.ACCEPTED);

            for (ShowProposal proposal : acceptedProposals) {
                // Check if a Show already exists for this proposal
                if (showRepo.ofIdentity(proposal.identity()).isPresent()) {
                    LOGGER.debug("Show already exists for ShowProposal ID: {}. Skipping.", proposal.identity());
                    continue;
                }

                // Create and save the Show
                Show show = new Show(proposal);
                showRepo.save(show);
                LOGGER.info("Created Show for ShowProposal ID: {}", proposal.identity());

                // Mark proposal as SHOW_CREATED
                proposal.markShowCreated();
                proposalRepo.save(proposal);

                createdCount++;
            }

            txCtx.commit();
            LOGGER.info("Bootstrapped {} Shows from accepted ShowProposals.", createdCount);
            return true;

        } catch (final IntegrityViolationException | ConcurrencyException e) {
            LOGGER.warn("Show bootstrap encountered database conflict – {}", e.getMessage());
            try {
                txCtx.rollback();
            } catch (Exception rollbackEx) {
                LOGGER.warn("Error during rollback: {}", rollbackEx.getMessage());
            }
            return false;
        } catch (final Exception e) {
            LOGGER.error("Error bootstrapping Shows – {}", e.getMessage());
            try {
                txCtx.rollback();
            } catch (Exception rollbackEx) {
                LOGGER.warn("Error during rollback: {}", rollbackEx.getMessage());
            }
            return false;
        } finally {
            try {
                txCtx.close();
            } catch (Exception e) {
                LOGGER.warn("Error closing transaction context: {}", e.getMessage());
            }
        }
    }
}