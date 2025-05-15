package eapli.shodrone.showrequest.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showrequest.domain.*;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDateTime;

/**
 * Implementation of the controller for the "Register Show Request" use case.
 */
@UseCaseController
@RequiredArgsConstructor // Lombok annotation for constructor injection (optional)
public class RegisterShowRequestControllerImpl implements RegisterShowRequestController {

    private static final Logger LOGGER = LogManager.getLogger(RegisterShowRequestControllerImpl.class);

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    // Using auto-transaction repositories for simplicity in this example
    private final CustomerRepositoryInterface customerRepo = PersistenceContext.repositories().customers();
    private final ShowRequestRepository showRequestRepo = PersistenceContext.repositories().showRequests();
    // If not using auto-tx repos, inject TransactionalContext:
    // private final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();


    @Override
    public ShowRequest registerShowRequest(
            final String customerVat,
            final String placeStreet,
            final String placeCity,
            final String placeZipCode,
            final String placeCountry,
            final LocalDateTime showDateTime,
            final int requestedDroneCount,
            final int durationMinutes,
            final String showDescription,
            final String exclusivityRequirements
    ) throws IllegalArgumentException, IntegrityViolationException, ConcurrencyException, IllegalStateException {

        // 1. Authorization
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN, ShodroneRoles.CRM_MANAGER);
        LOGGER.debug("User authorized for registering show request.");

        // If not using auto-tx repos, begin transaction: txCtx.beginTransaction();

        try {
            // 2. Find Customer
            final VATNumber vat = VATNumber.valueOf(customerVat); // Validate VAT format first
            final Customer customer = customerRepo.ofIdentity(vat)
                    .orElseThrow(() -> new IllegalArgumentException("Customer with VAT " + customerVat + " not found."));
            LOGGER.debug("Found customer: {}", customer.identity());

            // 3. Create Value Objects (Validation happens inside valueOf methods)
            final Place place = Place.valueOf(placeStreet, placeCity, placeZipCode, placeCountry);
            final Time time = Time.valueOf(showDateTime);
            final RequestedDroneCount count = RequestedDroneCount.valueOf(requestedDroneCount);
            final Duration duration = Duration.valueOf(durationMinutes);
            final ShowDescription description = ShowDescription.valueOf(showDescription);
            final ExclusivityRequirements exclusivity = ExclusivityRequirements.valueOf(exclusivityRequirements);
            LOGGER.debug("Value objects created successfully.");

            // 4. Create Aggregate
            final ShowRequest newRequest = new ShowRequest(customer, place, time, count, duration, description, exclusivity);
            LOGGER.debug("ShowRequest aggregate created with PENDING status.");

            // 5. Persistence
            final ShowRequest savedRequest = showRequestRepo.save(newRequest);
            LOGGER.info("ShowRequest saved successfully with code: {}", savedRequest.identity());

            // If not using auto-tx repos, commit transaction: txCtx.commit();

            return savedRequest;

        } catch (final IllegalArgumentException | IntegrityViolationException | ConcurrencyException | IllegalStateException e) {
            // If not using auto-tx repos, rollback transaction: txCtx.rollback();
            LOGGER.error("Error registering show request: {}", e.getMessage(), e);
            throw e; // Re-throw the specific exception for the UI to handle
        } catch (final Exception e) {
            // Catch any other unexpected exceptions
            // If not using auto-tx repos, rollback transaction: txCtx.rollback();
            LOGGER.error("Unexpected error during show request registration.", e);
            // Wrap in a more generic application exception or rethrow as IllegalStateException
            throw new IllegalStateException("An unexpected error occurred during registration.", e);
        }
    }
}