package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.CreatedBy;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.TotalDroneCount;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.showrequest.domain.ShowRequest;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.stream.StreamSupport;

/**
 * The type Show proposal bootstrapper.
 * Creates proposals for only some show requests, leaving others available for US310 testing.
 * Fixed to handle Hibernate session management properly.
 */
public class ShowProposalBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(ShowProposalBootstrapper.class);

    @Override
    public boolean execute() {
        // Use transactional context to manage Hibernate sessions properly
        final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();

        try {
            txCtx.beginTransaction();

            // Get repositories within the transaction
            final ShowRequestRepository rqRepo = PersistenceContext.repositories().showRequests(txCtx);
            final ShowProposalRepository ppRepo = PersistenceContext.repositories().showProposals(txCtx);

            // Get all show requests within the transaction
            Iterable<ShowRequest> allRequests = rqRepo.findAll();
            List<ShowRequest> requestList = StreamSupport.stream(allRequests.spliterator(), false)
                    .filter(req -> req.identity() != null && req.isEditable())
                    .toList();

            if (requestList.isEmpty()) {
                LOGGER.info("No editable show requests found for proposal creation");
                txCtx.commit();
                return true;
            }

            // Create proposals for only HALF of the requests (leaving others for US310 testing)
            int totalRequests = requestList.size();
            int proposalsToCreate = Math.max(1, totalRequests / 2); // At least 1, but only half

            LOGGER.info("Found {} editable show requests. Creating proposals for {} of them.", totalRequests, proposalsToCreate);

            int createdCount = 0;
            for (int i = 0; i < proposalsToCreate && i < requestList.size(); i++) {
                ShowRequest req = requestList.get(i);

                // Check if proposal already exists to avoid duplicates
                if (ppRepo.existsByShowRequestId(req.identity())) {
                    LOGGER.debug("Proposal already exists for ShowRequest ID: {}. Skipping.", req.identity());
                    continue;
                }

                // Create the proposal within the same transaction
                ShowProposal proposal = new ShowProposal(
                        req,
                        TotalDroneCount.valueOf(req.getRequestedDroneCount().value()),
                        CreatedBy.valueOf("admin")
                );

                // Mark the request as having a proposal created
                req.markProposalCreated();

                // Save both the updated request and the new proposal within the transaction
                rqRepo.save(req);
                ppRepo.save(proposal);

                createdCount++;
                LOGGER.debug("Created proposal for ShowRequest ID: {}", req.identity());
            }

            // Log information about remaining requests for US310 (within transaction to access customer info)
            int remainingRequests = totalRequests - createdCount;
            LOGGER.info("Bootstrapped {} ShowProposals. {} show requests remain without proposals for US310 testing.",
                    createdCount, remainingRequests);

            if (remainingRequests > 0) {
                LOGGER.info("Remaining show requests (for US310 testing):");
                for (int i = proposalsToCreate; i < requestList.size(); i++) {
                    ShowRequest req = requestList.get(i);
                    // Access customer info within the transaction to avoid lazy loading issues
                    String customerVat = req.getCustomer().identity().toString();
                    String status = req.getStatus().toString();
                    LOGGER.info("  - ShowRequest ID: {} (Customer: {}, Status: {})",
                            req.identity(), customerVat, status);
                }
            }

            // Commit the transaction
            txCtx.commit();
            return true;

        } catch (final IntegrityViolationException | ConcurrencyException e) {
            LOGGER.warn("ShowProposal bootstrap encountered database conflict – {}", e.getMessage());
            try {
                txCtx.rollback();
            } catch (Exception rollbackEx) {
                LOGGER.warn("Error during rollback: {}", rollbackEx.getMessage());
            }
            return false;
        } catch (final Exception e) {
            LOGGER.error("Error bootstrapping ShowProposals – {}", e.getMessage());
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

    /**
     * Generates different exclusivity contract details for variety in test data.
     *
     * @param index the index of the proposal being created
     * @return exclusivity contract details
     */
    private String generateExclusivityContract(int index) {
        return switch (index % 4) {
            case 0 -> "Standard exclusivity contract - no competing events within 5km";
            case 1 -> "Premium exclusivity - full city exclusivity for the event date";
            case 2 -> ""; // Empty contract (no exclusivity requirements)
            case 3 -> "Limited exclusivity - no drone shows by competitors on same date";
            default -> "Basic exclusivity terms apply";
        };
    }
}