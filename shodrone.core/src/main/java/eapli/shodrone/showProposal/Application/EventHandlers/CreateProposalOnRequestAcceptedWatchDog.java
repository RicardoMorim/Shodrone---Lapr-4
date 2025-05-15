package eapli.shodrone.showProposal.Application.EventHandlers;

import eapli.framework.domain.events.DomainEvent;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.pubsub.EventHandler;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.showrequest.domain.ShowRequest;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Optional;

/**
 * Event handler for {@link ShowRequestAcceptedForProposalEvent}.
 * This watchdog creates a {@link ShowProposal} when a {@link ShowRequest}
 * has been accepted and marked for proposal creation.
 */
public class CreateProposalOnRequestAcceptedWatchDog implements EventHandler {
    private static final Logger LOGGER = LogManager.getLogger(CreateProposalOnRequestAcceptedWatchDog.class);

    @Override
    public void onEvent(final DomainEvent domainEvent) {
        Preconditions.ensure(domainEvent instanceof ShowRequestAcceptedForProposalEvent,
                "Unknown event type received by CreateProposalOnRequestAcceptedWatchDog. Expected ShowRequestAcceptedForProposalEvent.");
        
        final ShowRequestAcceptedForProposalEvent event = (ShowRequestAcceptedForProposalEvent) domainEvent;
        LOGGER.info("Handling ShowRequestAcceptedForProposalEvent for ShowRequest ID: {}", event.showRequestId());

        final ShowRequestRepository showRequestRepo = PersistenceContext.repositories().showRequests();
        final ShowProposalRepository showProposalRepo = PersistenceContext.repositories().showProposals();

        try {
            Optional<ShowRequest> optRequest = showRequestRepo.ofIdentity(event.showRequestId());
            if (optRequest.isEmpty()) {
                LOGGER.error("ShowRequest with ID {} not found while handling ShowRequestAcceptedForProposalEvent. Proposal cannot be created.", event.showRequestId());
                // Depending on business rules, you might want to publish a compensating event or alert.
                return;
            }
            ShowRequest request = optRequest.get();

            // Check if a proposal already exists (defensive check, controller ALREADY checks this)
            if (showProposalRepo.existsByShowRequestIdentity(request.identity())) {
                LOGGER.warn("A proposal already exists for Show Request ID {}. Skipping creation.", request.identity());
                return;
            }

            ShowProposal newProposal = new ShowProposal(request, event.exclusivityContract());
            showProposalRepo.save(newProposal);

            LOGGER.info("Successfully created ShowProposal ID: {} for ShowRequest ID: {}", newProposal.identity(), request.identity());


        } catch (final ConcurrencyException | IntegrityViolationException e) {
            LOGGER.error("Database error while creating ShowProposal for ShowRequest ID {}: {}. Event: {}", event.showRequestId(), e.getMessage(), event, e);
            // Consider retry mechanisms or compensating actions based on the nature of the error.
        } catch (final IllegalArgumentException e) {
            // This might catch issues from the ShowProposal constructor if preconditions are still there or other VO creations fail.
            LOGGER.error("Invalid argument while creating ShowProposal for ShowRequest ID {}: {}. Event: {}", event.showRequestId(), e.getMessage(), event, e);
        } catch (final Exception e) {
            // Catch-all for unexpected errors
            LOGGER.error("Unexpected error while creating ShowProposal for ShowRequest ID {}: {}. Event: {}", event.showRequestId(), e.getMessage(), event, e);
        }
    }
}