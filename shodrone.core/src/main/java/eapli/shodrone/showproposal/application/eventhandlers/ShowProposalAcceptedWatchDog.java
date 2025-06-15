package eapli.shodrone.showproposal.application.eventhandlers;

import eapli.framework.domain.events.DomainEvent;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.pubsub.EventHandler;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.show.domain.Show;
import eapli.shodrone.show.repositories.ShowRepository;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.events.ShowProposalAcceptedEvent;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The type Show proposal accepted watch dog.
 */
public class ShowProposalAcceptedWatchDog implements EventHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(ShowProposalAcceptedWatchDog.class);

    @Override
    public void onEvent(DomainEvent domainevent) {
        LOGGER.debug("ShowProposalAcceptedWatchDog received event: {}", domainevent.getClass().getSimpleName());

        ShowProposalAcceptedEvent event;
        if (domainevent instanceof ShowProposalAcceptedEvent) {
            event = (ShowProposalAcceptedEvent) domainevent;
        } else {
            LOGGER.warn("Unexpected event type: {}", domainevent.getClass().getName());
            return;
        }

        LOGGER.debug("Processing ShowProposalAcceptedEvent for proposal ID: {}", event.getShowProposal().id);

        // Use proper transaction management
        TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
        try {
            txCtx.beginTransaction();
            
            ShowRepository showRepository = PersistenceContext.repositories().show(txCtx);
            ShowProposalRepository proposalRepository = PersistenceContext.repositories().showProposals(txCtx);

            // Check if show already exists
            if (showRepository.ofIdentity(event.getShowProposal().id).isPresent()) {
                LOGGER.warn("Show already exists for proposal ID: {}", event.getShowProposal().id);
                txCtx.rollback();
                return;
            }

            // Get the proposal
            ShowProposal proposal = proposalRepository.ofIdentity(event.getShowProposal().id)
                .orElseThrow(() -> new IllegalStateException("ShowProposal with ID " + event.getShowProposal().id + " not found"));

            LOGGER.debug("Found proposal: {}, Status: {}", proposal.identity(), proposal.getStatus());

            // Create the show
            Show newShow = new Show(proposal);
            LOGGER.debug("Created new Show entity");

            // Save the show
            Show savedShow = showRepository.save(newShow);
            LOGGER.debug("Saved Show with ID: {}", savedShow.identity());

            txCtx.commit();
            LOGGER.debug("Successfully created Show for proposal ID: {}", event.getShowProposal().id);

        } catch (Exception e) {
            LOGGER.error("Error creating Show for proposal ID: {}", event.getShowProposal().id, e);
            try {
                txCtx.rollback();
            } catch (Exception rollbackEx) {
                LOGGER.error("Error during rollback", rollbackEx);
            }
        } finally {
            try {
                txCtx.close();
            } catch (Exception closeEx) {
                LOGGER.warn("Error closing transaction context", closeEx);
            }
        }
    }
}
