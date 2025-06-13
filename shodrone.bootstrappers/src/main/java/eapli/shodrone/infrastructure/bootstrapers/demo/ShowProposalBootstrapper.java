package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.drone.repositories.DroneInventory;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.CreatedBy;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.showrequest.domain.*;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

/**
 * The type Show proposal bootstrapper.
 * Creates proposals for only some show requests, leaving others available for
 * US310 testing.
 * Fixed to handle Hibernate session management properly.
 * Updated to remove TotalDroneCount dependency.
 */
public class ShowProposalBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(ShowProposalBootstrapper.class);
    private final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
    final ShowRequestRepository rqRepo = PersistenceContext.repositories().showRequests(txCtx);
    final ShowProposalRepository ppRepo = PersistenceContext.repositories().showProposals(txCtx);
    final CustomerRepositoryInterface custRepo = PersistenceContext.repositories().customers(txCtx);

    @Override
    public boolean execute() {
        try {
            txCtx.beginTransaction();

            createTestProposal();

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

            LOGGER.info("Found {} editable show requests. Creating proposals for {} of them.", totalRequests,
                    proposalsToCreate);

            int createdCount = 0;
            for (int i = 0; i < proposalsToCreate && i < requestList.size(); i++) {
                ShowRequest req = requestList.get(i);

                // Check if proposal already exists to avoid duplicates
                if (ppRepo.existsByShowRequestId(req.identity())) {
                    LOGGER.debug("Proposal already exists for ShowRequest ID: {}. Skipping.", req.identity());
                    continue;
                }

                // Create the proposal (removed TotalDroneCount parameter)
                ShowProposal proposal = new ShowProposal(
                        req,
                        CreatedBy.valueOf("admin"));

                // Initialize with drone models based on the original request count
                try {
                    DroneInventory droneRepo = PersistenceContext.repositories().drone(txCtx);
                    List<DroneModel> availableModels = new ArrayList<>();
                    droneRepo.findAllAvailableModels().forEach(availableModels::add);
                    
                    if (!availableModels.isEmpty()) {
                        // Simple distribution: use first available model
                        DroneModel defaultModel = availableModels.get(0);
                        int requestedCount = req.getRequestedDroneCount().value();
                        
                        int availableCount = droneRepo.countActiveDronesByModel(defaultModel);
                        int toUse = Math.min(requestedCount, availableCount);
                        
                        if (toUse > 0) {
                            proposal.addDroneModel(defaultModel, toUse);
                            LOGGER.debug("Added {} drones of model {} to proposal", toUse, defaultModel.identity());
                        }
                        
                        // If we need more drones and have other models
                        int remaining = requestedCount - toUse;
                        if (remaining > 0 && availableModels.size() > 1) {
                            for (int modelIndex = 1; modelIndex < availableModels.size() && remaining > 0; modelIndex++) {
                                DroneModel additionalModel = availableModels.get(modelIndex);
                                int additionalAvailable = droneRepo.countActiveDronesByModel(additionalModel);
                                int additionalToUse = Math.min(remaining, additionalAvailable);
                                
                                if (additionalToUse > 0) {
                                    proposal.addDroneModel(additionalModel, additionalToUse);
                                    remaining -= additionalToUse;
                                    LOGGER.debug("Added {} drones of model {} to proposal", additionalToUse, additionalModel.identity());
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    LOGGER.warn("Could not initialize drone models for proposal: {}", e.getMessage());
                }

                // Mark the request as having a proposal created
                req.markProposalCreated();

                // Save both the updated request and the new proposal within the transaction
                rqRepo.save(req);
                ppRepo.save(proposal);

                createdCount++;
                LOGGER.debug("Created proposal for ShowRequest ID: {} with {} total drones", 
                    req.identity(), proposal.getTotalDroneCount());
            }

            // Log information about remaining requests for US310
            int remainingRequests = totalRequests - createdCount;
            LOGGER.info("Bootstrapped {} ShowProposals. {} show requests remain without proposals for US310 testing.",
                    createdCount, remainingRequests);

            if (remainingRequests > 0) {
                LOGGER.info("Remaining show requests (for US310 testing):");
                for (int i = proposalsToCreate; i < requestList.size(); i++) {
                    ShowRequest req = requestList.get(i);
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
     * Creates a test ShowProposal with ACCEPTED status for testing purposes.
     * This method creates a fresh ShowRequest and then a ShowProposal based on it,
     * setting the proposal status to ACCEPTED.
     * Updated to remove TotalDroneCount dependency.
     */
    private void createTestProposal() {
        try {
            // 1. Find an existing customer
            Customer customer = custRepo.findByVATNumber(VATNumber.valueOf("PT500111222")).orElse(null);
            if (customer == null) {
                // Fallback to another customer if the first is not found
                customer = custRepo.findByVATNumber(VATNumber.valueOf("ES999888777")).orElse(null);
                if (customer == null) {
                    LOGGER.warn("Required customer for creating test proposal not found. Skipping.");
                    return;
                }
            }

            // 2. Create a new ShowRequest
            ShowRequest testShowRequest = new ShowRequest(
                    customer,
                    Place.valueOf("Test Street For Accepted", "Accept City", "AC123", "Testland"),
                    Time.valueOf(LocalDateTime.now().plusDays(60)), // Ensure a future date
                    RequestedDroneCount.valueOf(25),
                    Duration.valueOf(8),
                    ShowDescription.valueOf("Test Show for an ACCEPTED Proposal"),
                    ExclusivityRequirements.valueOf("Specific terms for accepted test proposal"),
                    new HashSet<>() // Empty set of selected figures
            );            
            
            // Save the ShowRequest and commit to ensure the ID is persisted
            testShowRequest = rqRepo.save(testShowRequest);
            txCtx.commit();
            
            // Start a new transaction and reload the entity to get the persisted ID
            txCtx.beginTransaction();
            
            // Find the ShowRequest by its business attributes since ID might not be set yet
            Optional<ShowRequest> reloadedRequest = Optional.empty();
            
            // First try to get by ID if it exists
            if (testShowRequest.identity() != null) {
                reloadedRequest = rqRepo.ofIdentity(testShowRequest.identity());
            }
            
            // If ID approach failed, try to find it by unique business characteristics
            if (reloadedRequest.isEmpty()) {
                // This is a fallback - we'll search for a request that matches our test data
                Iterable<ShowRequest> allRequests = rqRepo.findAll();
                for (ShowRequest req : allRequests) {
                    if (req.getCustomer().equals(customer) && 
                        req.getDescription().toString().equals("Test Show for an ACCEPTED Proposal") &&
                        req.getPlace().toString().contains("Test Street For Accepted")) {
                        reloadedRequest = Optional.of(req);
                        break;
                    }
                }
            }
            
            testShowRequest = reloadedRequest.orElseThrow(
                () -> new IllegalStateException("Could not reload the test ShowRequest after persistence")
            );
            
            Long showRequestId = testShowRequest.identity();
            if (showRequestId == null) {
                throw new IllegalStateException("ShowRequest was not properly persisted - ID is still null after reload");
            }

            LOGGER.info("Created ShowRequest ID: {} for test proposal.", showRequestId);

            // 3. Create the ShowProposal (removed TotalDroneCount parameter)
            ShowProposal testShowProposal = new ShowProposal(
                    testShowRequest,
                    CreatedBy.valueOf("bootstrap_test_user")
            );
            
            // 4. Add drone models directly (this will set the total count)
            DroneInventory droneRepo = PersistenceContext.repositories().drone(txCtx);
            
            List<DroneModel> availableModels = new ArrayList<>();
            droneRepo.findAllAvailableModels().forEach(availableModels::add);
            
            if (!availableModels.isEmpty()) {
                DroneModel primaryModel = availableModels.get(0);
                int totalNeeded = testShowRequest.getRequestedDroneCount().value();
                
                int availableFromPrimary = droneRepo.countActiveDronesByModel(primaryModel);
                int fromPrimary = Math.min(totalNeeded, availableFromPrimary);
                
                testShowProposal.addDroneModel(primaryModel, fromPrimary);
                LOGGER.info("Added {} drones of model {} to test proposal", fromPrimary, primaryModel.identity());
                
                // Add remaining drones from other models if needed
                int remaining = totalNeeded - fromPrimary;
                if (remaining > 0 && availableModels.size() > 1) {
                    DroneModel secondaryModel = availableModels.get(1);
                    int availableFromSecondary = droneRepo.countActiveDronesByModel(secondaryModel);
                    int fromSecondary = Math.min(remaining, availableFromSecondary);
                    
                    if (fromSecondary > 0) {
                        testShowProposal.addDroneModel(secondaryModel, fromSecondary);
                        LOGGER.info("Added {} drones of model {} to test proposal", fromSecondary, secondaryModel.identity());
                    }
                }
            } else {
                LOGGER.warn("No drone models available - creating proposal without specific drone allocation");
            }
            
            // 5. Change the status to SENT first (required to reach ACCEPTED)
            testShowProposal.markAsSent();
            
            // 6. Then mark as ACCEPTED
            testShowProposal.markShowAccepted();

            // 7. Save the ShowProposal
            ppRepo.save(testShowProposal);
            
            // 8. Update the ShowRequest status to reflect that it has a proposal
            testShowRequest.markProposalCreated();
            rqRepo.save(testShowRequest);

            LOGGER.info("Successfully created ShowProposal ID: {} with ACCEPTED status and {} drone models for ShowRequest ID: {}",
                    testShowProposal.identity(), testShowProposal.getProposalDrones().size(), testShowRequest.identity());

        } catch (Exception e) {
            LOGGER.error("Error during creation of test proposal: {}", e.getMessage(), e);
            throw e; // Re-throw to trigger transaction rollback
        }
    }
}