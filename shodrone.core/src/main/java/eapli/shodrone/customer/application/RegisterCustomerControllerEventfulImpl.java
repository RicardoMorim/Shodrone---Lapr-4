package eapli.shodrone.customer.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.events.DomainEvent;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.domain.model.*;
import eapli.framework.infrastructure.pubsub.EventPublisher;
import eapli.shodrone.customer.domain.*;
import eapli.shodrone.customer.domain.events.CustomerRepresentativeRequiresUserAccountEvent;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.usermanagement.domain.ShodronePasswordPolicy;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

/**
 * Eventful implementation of the RegisterCustomerController.
 * Saves the Customer aggregate and publishes an event to trigger user creation.
 */
@UseCaseController
@RequiredArgsConstructor // Lombok annotation for constructor injection
public class RegisterCustomerControllerEventfulImpl implements RegisterCustomerController {

    private static final Logger LOGGER = LogManager.getLogger(RegisterCustomerControllerEventfulImpl.class);

    private final CustomerRepositoryInterface customerRepo;
    private final AuthorizationService authz;
    private final EventPublisher dispatcher;

    @Override
    public Customer registerCustomerAndRepresentative(
            final String customerVat, final String customerStreet, final String customerCity,
            final String customerZipCode, final String customerCountry,
            final String repFirstName, final String repLastName, final String repEmail, final String repPosition,
            final String repUsername, final String repPassword)
            throws IllegalArgumentException, IllegalStateException, IntegrityViolationException, ConcurrencyException {

        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);

        try {
            // 1. Create Customer Value Objects
            final VATNumber vat = VATNumber.valueOf(customerVat);
            final Address address = Address.valueOf(customerStreet, customerCity, customerZipCode, customerCountry);

            // 2. Create Customer Entity
            final Customer newCustomer = new Customer(vat, address);

            // 3. Create Representative Value Objects
            final RepresentativeName repName = RepresentativeName.valueOf(repFirstName, repLastName);
            final RepresentativeEmail repEmailVO = RepresentativeEmail.valueOf(repEmail);
            final Position repPosVO = Position.valueOf(repPosition);

            // 4. Add Representative VIA the Customer Aggregate Root
            final CustomerRepresentative newRep = newCustomer.addRepresentative(repName, repEmailVO, repPosVO);
            LOGGER.debug("Added representative {} to customer {}", repEmail, customerVat);

            // 5. Save the Aggregate Root
            final Customer savedCustomer = customerRepo.save(newCustomer);
            LOGGER.debug("Saved Customer aggregate with VAT: {}", vat);

            // 6. Prepare data for the event
            final Username usernameVO = Username.valueOf(repUsername);
            final Set<Role> roles = new HashSet<>();
            roles.add(ShodroneRoles.Customer);

            // 7. Create and publish the event with the RAW password
            final CustomerRepresentativeRequiresUserAccountEvent event = new CustomerRepresentativeRequiresUserAccountEvent(
                    usernameVO,
                    repPassword,
                    repName,
                    repEmailVO,
                    roles);

            dispatcher.publish(event);

            LOGGER.info("Published CustomerRepresentativeRequiresUserAccountEvent for user {}", repUsername);

            return savedCustomer;

        } catch (final IllegalArgumentException e) {
            LOGGER.warn("Data validation error during eventful registration: {}", e.getMessage());
            throw e;
        } catch (final IntegrityViolationException | ConcurrencyException e) {
            LOGGER.error("Database integrity or concurrency error during eventful registration.", e);
            throw e;
        } catch (final Exception e) {
            LOGGER.error("Unexpected error during eventful customer and representative registration.", e);
            throw new IllegalStateException("An unexpected error occurred during eventful registration.", e);
        }
    }
}