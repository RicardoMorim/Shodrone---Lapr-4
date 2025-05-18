package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showrequest.domain.*;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDateTime;

/**
 * The type Show request bootstrapper.
 */
public class ShowRequestBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(ShowRequestBootstrapper.class);

    @Override
    public boolean execute() {
        final CustomerRepositoryInterface crRepo = PersistenceContext.repositories().customers();
        final ShowRequestRepository rqRepo = PersistenceContext.repositories().showRequests();

        try {
            // look up an existing customer
            Customer c1 = crRepo.findByVATNumber(VATNumber.valueOf("PT500111222")).orElseThrow();
            ShowRequest r1 = new ShowRequest(
                    c1,
                    Place.valueOf("Rua das Flores 123", "Porto", "4000-123", "Portugal"),
                    Time.valueOf(LocalDateTime.now().plusDays(7)),
                    RequestedDroneCount.valueOf(10),
                    Duration.valueOf(5),
                    ShowDescription.valueOf("Anniversary show"),
                    ExclusivityRequirements.valueOf("No lasers")
            );
            rqRepo.save(r1);

            Customer c2 = crRepo.findByVATNumber(VATNumber.valueOf("ES999888777")).orElseThrow();
            ShowRequest r2 = new ShowRequest(
                    c2,
                    Place.valueOf("Calle Sol 45", "Madrid", "28001", "Spain"),
                    Time.valueOf(LocalDateTime.now().plusDays(14)),
                    RequestedDroneCount.valueOf(20),
                    Duration.valueOf(8),
                    ShowDescription.valueOf("Brand launch"),
                    ExclusivityRequirements.valueOf("Full exclusivity")
            );
            rqRepo.save(r2);

            LOGGER.info("Bootstrapped ShowRequests");
            return true;
        } catch (final IntegrityViolationException | ConcurrencyException e) {
            LOGGER.warn("ShowRequest bootstrap skipped (already exists?) – {}", e.getMessage());
            return false;
        } catch (final Exception e) {
            LOGGER.error("Error bootstrapping ShowRequests – {}", e.getMessage());
            return false;
        }
    }
}