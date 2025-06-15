package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.drone.repositories.DroneInventory;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.*;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.showrequest.domain.*;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDateTime;

/**
 * The type Show bootstrapper.
 */
public class ShowBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(ShowBootstrapper.class);    private final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
    private final ShowProposalRepository proposalRepo = PersistenceContext.repositories().showProposals(txCtx);
    private final ShowRequestRepository requestRepo = PersistenceContext.repositories().showRequests(txCtx);
    private final CustomerRepositoryInterface customerRepo = PersistenceContext.repositories().customers(txCtx);
    private final DroneInventory droneRepo = PersistenceContext.repositories().drone(txCtx);@Override
    public boolean execute() {
        try {
            txCtx.beginTransaction();

            System.out.println("\n=== ShowBootstrapper: Starting ===");
            LOGGER.info("Starting ShowBootstrapper...");

            // Create independent test proposal (but NOT the show)
            boolean testProposalCreated = createIndependentTestProposal();
            
            // Note: We're intentionally NOT creating shows automatically
            // Shows will be created manually when needed or through the UI workflow
            System.out.println("Note: ShowBootstrapper creates test proposals but NOT shows");
            System.out.println("      Shows can be created manually when needed");
            LOGGER.info("ShowBootstrapper creates test proposals but NOT shows");

            txCtx.commit();
              if (testProposalCreated) {
                System.out.println("✅ ShowBootstrapper completed successfully - Created independent test proposal");
                LOGGER.info("ShowBootstrapper completed successfully - Created independent test proposal");
                return true;
            } else {
                System.out.println("⚠️ ShowBootstrapper completed but no test proposal was created");
                LOGGER.warn("ShowBootstrapper completed but no test proposal was created");
                return false;
            }

        } catch (final IntegrityViolationException | ConcurrencyException e) {
            LOGGER.warn("Show bootstrap encountered database conflict – {}", e.getMessage());
            System.out.println("⚠️ Show bootstrap skipped due to database conflict: " + e.getMessage());
            try {
                txCtx.rollback();
            } catch (Exception rollbackEx) {
                LOGGER.warn("Error during rollback: {}", rollbackEx.getMessage());
            }
            return false;
        } catch (final Exception e) {
            LOGGER.error("Error bootstrapping Shows – {}", e.getMessage());
            System.out.println("❌ Error bootstrapping Shows: " + e.getMessage());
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
    }    private boolean createIndependentTestProposal() {
        try {
            System.out.println("\n--- Creating independent test proposal (ready for manual show creation) ---");
            
            // Get a customer for the test proposal
            Iterable<Customer> customers = customerRepo.findAllActive();
            Customer customer = customers.iterator().hasNext() ? customers.iterator().next() : null;
            
            if (customer == null) {
                System.out.println("⚠️ No customers available for test proposal creation");
                LOGGER.warn("No customers available for test proposal creation");
                return false;
            }
            
            System.out.println("Using customer: " + customer.identity() + " for test proposal");
            
            // Create a unique show request for the test proposal
            System.out.println("Creating show request for independent test proposal...");
            ShowRequest testShowRequest = new ShowRequest(
                    customer,
                    Place.valueOf("ShowBootstrapper Test Arena 999", "Lisboa", "1000-100", "Portugal"),
                    Time.valueOf(LocalDateTime.now().plusDays(120)), // Far in future
                    RequestedDroneCount.valueOf(40),
                    Duration.valueOf(50),
                    ShowDescription.valueOf("ShowBootstrapper Test Proposal - Ready for Manual Show Creation"),
                    ExclusivityRequirements.valueOf("This test proposal can be used for manual show creation")
            );
            
            // Save the test show request
            ShowRequest savedTestRequest = requestRepo.save(testShowRequest);
            System.out.println("✅ Test show request created: " + savedTestRequest.identity());
            
            // Create a proposal for this request
            System.out.println("Creating proposal for test...");
            ShowProposal testProposal = new ShowProposal(
                    savedTestRequest,
                    CreatedBy.valueOf("show-bootstrap-test")
            );
            
            // Add drones to the proposal
            System.out.println("Adding drones to test proposal...");
            try {
                Iterable<DroneModel> availableModels = droneRepo.findAllAvailableModels();
                DroneModel firstAvailableModel = availableModels.iterator().hasNext() ?
                        availableModels.iterator().next() : null;

                if (firstAvailableModel != null) {
                    System.out.println("Adding drone model: " + firstAvailableModel.getModelName() + " to test proposal...");
                    testProposal.addDroneModel(firstAvailableModel, 8); // Add 8 drones
                    System.out.println("✅ Added 8 drones of model " + firstAvailableModel.getModelName() + " to test proposal");
                } else {
                    System.out.println("⚠️ No drone models available for test proposal.");
                    LOGGER.warn("No drone models available for test proposal");
                }
            } catch (Exception e) {
                System.out.println("⚠️ Failed to add drones to test proposal: " + e.getMessage());
                LOGGER.warn("Failed to add drones to test proposal: {}", e.getMessage());
            }
            
            // Progress proposal through states to ACCEPTED (but DO NOT create show)
            System.out.println("Setting test proposal to SENT status...");
            testProposal.markAsSent();
            
            System.out.println("Setting test proposal to ACCEPTED status...");
            testProposal.markShowAccepted();
            
            // Mark request as having proposal
            System.out.println("Marking test request as having proposal...");
            savedTestRequest.markProposalCreated();
            requestRepo.save(savedTestRequest);
            
            // Save the proposal (in ACCEPTED status, ready for manual show creation)
            System.out.println("Saving test proposal...");
            proposalRepo.save(testProposal);
            System.out.println("✅ Test proposal created and accepted: " + testProposal.identity());
            
            // DO NOT create the show automatically - leave it for manual creation
            System.out.println("ℹ️ Proposal is ready in ACCEPTED status for manual show creation");
            System.out.println("   Use the UI or manual commands to create a show when needed");
            
            System.out.println("✅ Independent test proposal workflow completed successfully!");
            LOGGER.info("Created independent test proposal: {} (ready for manual show creation)", testProposal.identity());
            
            return true;
            
        } catch (Exception e) {
            System.out.println("❌ Failed to create independent test proposal: " + e.getMessage());
            LOGGER.error("Failed to create independent test proposal: {}", e.getMessage(), e);
            return false;
        }
    }
}