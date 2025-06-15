package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.CreatedBy;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.showrequest.domain.*;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import eapli.shodrone.drone.repositories.DroneInventory;
import eapli.shodrone.drone.domain.DroneModel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

/**
 * The type Show proposal bootstrapper.
 * Creates proposals for only some show requests, leaving others available for
 * US310 testing.
 */
public class ShowProposalBootstrapper implements Action {

    private static final Logger LOGGER = LogManager.getLogger(ShowProposalBootstrapper.class);

    @Override
    public boolean execute() {
        System.out.println("=== ShowProposalBootstrapper: Starting execution ===");
        LOGGER.info("Starting ShowProposal bootstrapping...");        // Follow the exact same pattern as ShowRequestBootstrapper
        System.out.println("Initializing repositories...");
        final CustomerRepositoryInterface custRepo = PersistenceContext.repositories().customers();
        final ShowRequestRepository rqRepo = PersistenceContext.repositories().showRequests();
        final ShowProposalRepository ppRepo = PersistenceContext.repositories().showProposals();
        final DroneInventory droneRepo = PersistenceContext.repositories().drone();

        try {
            // **First Transaction: Create a new ShowRequest and ShowProposal**
            System.out.println("Creating test show request and proposal...");
            LOGGER.debug("Creating test show request and proposal...");

            // Look up an existing customer (same as ShowRequestBootstrapper)
            System.out.println("Looking up customer with VAT PT500111222...");
            Optional<Customer> customerOpt = custRepo.findByVATNumber(VATNumber.valueOf("PT500111222"));
            if (customerOpt.isEmpty()) {
                System.out.println("❌ Test customer PT500111222 not found, aborting");
                LOGGER.warn("Test customer PT500111222 not found, skipping test proposal creation");
                return false;
            }

            System.out.println("✅ Customer found: " + customerOpt.get().identity());
            Customer customer = customerOpt.get();

            // Create a NEW show request specifically for proposal testing
            System.out.println("Creating new test show request...");
            ShowRequest testRequest = new ShowRequest(
                    customer,
                    Place.valueOf("Test Proposal Street 456", "Lisbon", "1000-100", "Portugal"),
                    Time.valueOf(LocalDateTime.now().plusDays(45)), // Different date
                    RequestedDroneCount.valueOf(15), // Different count
                    Duration.valueOf(20), // Different duration
                    ShowDescription.valueOf("Bootstrap Test Proposal Show"),
                    ExclusivityRequirements.valueOf("Test proposal requirements")
            );

            // Save the test request
            System.out.println("Saving test show request...");
            ShowRequest savedTestRequest = rqRepo.save(testRequest);
            System.out.println("✅ Test show request saved with ID: " + savedTestRequest.identity());
            LOGGER.debug("Created test show request: {}", savedTestRequest.identity());            // Create proposal from the test request
            System.out.println("Creating proposal from test request...");
            ShowProposal testProposal = new ShowProposal(
                    savedTestRequest,
                    CreatedBy.valueOf("admin")
            );

            // Add drones to the test proposal
            System.out.println("Adding drones to the test proposal...");
            try {
                // Get available drone models
                Iterable<DroneModel> availableModels = droneRepo.findAllAvailableModels();
                DroneModel firstAvailableModel = availableModels.iterator().hasNext() ?
                        availableModels.iterator().next() : null;

                if (firstAvailableModel != null) {
                    System.out.println("Adding drone model: " + firstAvailableModel.getModelName() + " to test proposal...");
                    testProposal.addDroneModel(firstAvailableModel, 3); // Add 3 drones of this model
                    System.out.println("✅ Added 3 drones of model " + firstAvailableModel.getModelName() + " to test proposal");
                } else {
                    System.out.println("⚠️ No drone models available in inventory for test proposal.");
                    LOGGER.warn("No drone models available in inventory for test proposal");
                }
            } catch (Exception e) {
                System.out.println("⚠️ Failed to add drones to test proposal: " + e.getMessage());
                LOGGER.warn("Failed to add drones to test proposal: {}", e.getMessage());
            }

            // Mark the request as having a proposal
            System.out.println("Marking request as having proposal...");
            savedTestRequest.markProposalCreated();
            rqRepo.save(savedTestRequest);

            // Save the proposal
            System.out.println("Saving test proposal...");
            ppRepo.save(testProposal);
            System.out.println("✅ Test proposal created: " + testProposal.identity() + " for request: " + savedTestRequest.identity());
            LOGGER.info("✅ Created test proposal: {} for request: {}", testProposal.identity(), savedTestRequest.identity());

            // **Second Transaction: Create proposals for SOME existing requests**
            System.out.println("\n--- Processing existing show requests ---");
            LOGGER.debug("Creating proposals for existing show requests...");

            // Get all existing PENDING show requests
            System.out.println("Fetching pending show requests...");
            Iterable<ShowRequest> allRequests = rqRepo.findPendingRequests();
            List<ShowRequest> pendingRequests = StreamSupport.stream(allRequests.spliterator(), false)
                    .filter(req -> req.identity() != null && req.isEditable())
                    .toList();

            if (pendingRequests.isEmpty()) {
                System.out.println("ℹ️ No pending show requests found");
                LOGGER.info("No pending show requests found for proposal creation");
                return true;
            }

            System.out.println("Found " + pendingRequests.size() + " pending show requests");
            LOGGER.info("Found {} pending show requests", pendingRequests.size());


            // Create proposals for only the FIRST request (leaving others for US310 testing)
            int successCount = 0;
            ShowRequest firstRequest = pendingRequests.get(0);
            System.out.println("Processing first request: " + firstRequest.identity());

            try {
                // Check if proposal already exists
                System.out.println("Checking if proposal already exists for request " + firstRequest.identity() + "...");
                if (ppRepo.findByShowRequestId(firstRequest.identity()).isPresent()) {
                    System.out.println("⚠️ Proposal already exists for request " + firstRequest.identity() + ", skipping");
                    LOGGER.debug("Proposal already exists for request {}, skipping", firstRequest.identity());
                } else {
                    System.out.println("Creating proposal for request " + firstRequest.identity() + "...");
                    // Create proposal from the first request
                    ShowProposal proposal = new ShowProposal(
                            firstRequest,
                            CreatedBy.valueOf("system-bootstrap")
                    );

                    // Add drones to the proposal for existing request
                    System.out.println("Adding drones to the proposal for existing request...");
                    try {
                        // Get available drone models
                        Iterable<DroneModel> availableModels = droneRepo.findAllAvailableModels();
                        DroneModel firstAvailableModel = availableModels.iterator().hasNext() ?
                                availableModels.iterator().next() : null;

                        if (firstAvailableModel != null) {
                            System.out.println("Adding drone model: " + firstAvailableModel.getModelName() + " to existing request proposal...");
                            proposal.addDroneModel(firstAvailableModel, 4); // Add 4 drones of this model
                            System.out.println("✅ Added 4 drones of model " + firstAvailableModel.getModelName() + " to existing request proposal");
                        } else {
                            System.out.println("⚠️ No drone models available in inventory for existing request proposal.");
                            LOGGER.warn("No drone models available in inventory for existing request proposal");
                        }
                    } catch (Exception e) {
                        System.out.println("⚠️ Failed to add drones to existing request proposal: " + e.getMessage());
                        LOGGER.warn("Failed to add drones to existing request proposal: {}", e.getMessage());
                    }

                    // Mark the request as having a proposal
                    System.out.println("Marking request as having proposal...");
                    firstRequest.markProposalCreated();
                    rqRepo.save(firstRequest);

                    // Save the proposal
                    System.out.println("Saving proposal...");
                    ppRepo.save(proposal);

                    successCount++;
                    System.out.println("✅ Created proposal " + proposal.identity() + " for request " + firstRequest.identity());
                    LOGGER.info("✅ Created proposal {} for request {}", proposal.identity(), firstRequest.identity());
                }
            } catch (Exception e) {
                System.out.println("❌ Failed to create proposal for request " + firstRequest.identity() + ": " + e.getMessage());
                LOGGER.warn("Failed to create proposal for request {}: {}", firstRequest.identity(), e.getMessage());
            }

            System.out.println("\n--- Creating ACCEPTED proposal for testing ---");
            LOGGER.debug("Creating ACCEPTED proposal for testing...");

            try {
                // Create another NEW show request for the accepted proposal
                System.out.println("Creating new show request for accepted proposal...");
                ShowRequest acceptedTestRequest = new ShowRequest(
                        customer,
                        Place.valueOf("Accepted Proposal Avenue 789", "Porto", "4000-200", "Portugal"),
                        Time.valueOf(LocalDateTime.now().plusDays(60)), // Different date
                        RequestedDroneCount.valueOf(25), // Different count
                        Duration.valueOf(30), // Different duration
                        ShowDescription.valueOf("Bootstrap Accepted Test Proposal Show"),
                        ExclusivityRequirements.valueOf("Accepted test proposal requirements")
                );

                // Save the accepted test request
                System.out.println("Saving show request for accepted proposal...");
                ShowRequest savedAcceptedRequest = rqRepo.save(acceptedTestRequest);
                System.out.println("✅ Accepted test show request saved with ID: " + savedAcceptedRequest.identity());
                LOGGER.debug("Created accepted test show request: {}", savedAcceptedRequest.identity());
                System.out.println("Creating ACCEPTED proposal from new request...");
                ShowProposal acceptedProposal = new ShowProposal(
                        savedAcceptedRequest,
                        CreatedBy.valueOf("admin")
                );

                // IMPORTANT: Add drones to the proposal BEFORE changing status
                System.out.println("Adding drones to the accepted proposal...");
                try {
                    // Get available drone models
                    Iterable<DroneModel> availableModels = droneRepo.findAllAvailableModels();
                    DroneModel firstAvailableModel = availableModels.iterator().hasNext() ?
                            availableModels.iterator().next() : null;

                    if (firstAvailableModel != null) {
                        System.out.println("Adding drone model: " + firstAvailableModel.getModelName() + " to proposal...");
                        acceptedProposal.addDroneModel(firstAvailableModel, 5); // Add 5 drones of this model
                        System.out.println("✅ Added 5 drones of model " + firstAvailableModel.getModelName() + " to proposal");
                    } else {
                        System.out.println("⚠️ No drone models available in inventory. Creating proposal without drones.");
                        LOGGER.warn("No drone models available in inventory for proposal");
                    }
                } catch (Exception e) {
                    System.out.println("⚠️ Failed to add drones to proposal: " + e.getMessage());
                    LOGGER.warn("Failed to add drones to proposal: {}", e.getMessage());
                }                // Follow the proper state progression: PENDING → SENT → ACCEPTED
                // STOP HERE: Do not create shows automatically
                System.out.println("Setting proposal to SENT status...");
                acceptedProposal.markAsSent(); // First transition to SENT

                System.out.println("Setting proposal to ACCEPTED status...");
                acceptedProposal.markShowAccepted(); // Then transition to ACCEPTED
                // DO NOT call markShowCreated() - let the ShowBootstrapper handle show creation

                // Mark the request as having a proposal
                System.out.println("Marking accepted request as having proposal...");
                savedAcceptedRequest.markProposalCreated();
                rqRepo.save(savedAcceptedRequest);

                // Save the accepted proposal
                System.out.println("Saving accepted proposal...");
                ppRepo.save(acceptedProposal);
                System.out.println("✅ Accepted proposal created: " + acceptedProposal.identity() + " for request: " + savedAcceptedRequest.identity());
                LOGGER.info("✅ Created accepted proposal: {} for request: {}", acceptedProposal.identity(), savedAcceptedRequest.identity());

                successCount++;
            } catch (Exception e) {
                System.out.println("❌ Failed to create accepted proposal: " + e.getMessage());
                LOGGER.warn("Failed to create accepted proposal: {}", e.getMessage());
            }

            System.out.println("\n=== ShowProposalBootstrapper: Completed successfully ===");
            System.out.println("Total proposals created: " + (successCount + 1));
            LOGGER.info("ShowProposal bootstrapping completed successfully. Created {} proposals total.", successCount + 1);
            return true;

        } catch (IntegrityViolationException | ConcurrencyException e) {
            System.out.println("⚠️ ShowProposal bootstrap skipped (integrity/concurrency issue): " + e.getMessage());
            LOGGER.warn("ShowProposal bootstrap skipped (integrity/concurrency issue) – {}", e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("❌ Error bootstrapping ShowProposals: " + e.getMessage());
            e.printStackTrace();
            LOGGER.error("Error bootstrapping ShowProposals", e);
            return false;
        }
    }
}