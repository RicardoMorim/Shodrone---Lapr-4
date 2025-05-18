package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showProposal.domain.ExclusivityContract;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.showrequest.domain.ShowRequest;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * The type Show proposal bootstrapper.
 */
public class ShowProposalBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(ShowProposalBootstrapper.class);

    @Override
    public boolean execute() {
        final ShowRequestRepository rqRepo = PersistenceContext.repositories().showRequests();
        final ShowProposalRepository ppRepo = PersistenceContext.repositories().showProposals();

        try {
            for (ShowRequest req : rqRepo.findAll()) {
                if (req.identity() != null && req.isEditable()) {
                    ShowProposal p = new ShowProposal(req, ExclusivityContract.valueOf("Standard contract"));
                    req.markAsProposalCreated();
                    ppRepo.save(p);

                }
            }
            LOGGER.info("Bootstrapped ShowProposals (one per pending request)");
            return true;
        } catch (final IntegrityViolationException | ConcurrencyException e) {
            LOGGER.warn("ShowProposal bootstrap skipped – {}", e.getMessage());
            return false;
        } catch (final Exception e) {
            LOGGER.error("Error bootstrapping ShowProposals – {}", e.getMessage());
            return false;
        }
    }
}