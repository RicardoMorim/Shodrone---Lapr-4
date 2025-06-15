package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.CreatedBy;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.showrequest.domain.*;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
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
        LOGGER.info("Starting ShowProposal bootstrapping...");
        
        // Follow the exact same pattern as ShowRequestBootstrapper
        System.out.println("Initializing repositories...");
        final CustomerRepositoryInterface custRepo = PersistenceContext.repositories().customers();
        final ShowRequestRepository rqRepo = PersistenceContext.repositories().showRequests();
        final ShowProposalRepository ppRepo = PersistenceContext.repositories().showProposals();
        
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
            LOGGER.debug("Created test show request: {}", savedTestRequest.identity());

            // Create proposal from the test request
            System.out.println("Creating proposal from test request...");
            ShowProposal testProposal = new ShowProposal(
                    savedTestRequest,
                    CreatedBy.valueOf("admin")
            );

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