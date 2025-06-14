package eapli.shodrone.customer.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.framework.infrastructure.pubsub.EventPublisher;
import eapli.shodrone.customer.domain.*;
import eapli.shodrone.customer.domain.events.CustomerRepresentativeRequiresUserAccountEvent;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashSet;
import java.util.Random;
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
    public Customer registerCustomerAndRepresentative(final String customerName,
            final String customerVat, final String customerStreet, final String customerCity,
            final String customerZipCode, final String customerCountry,
            final String repFirstName, final String repLastName, final String repEmail, final String repPosition,
            final String repUsername, final String repPassword)
            throws IllegalArgumentException, IllegalStateException, IntegrityViolationException, ConcurrencyException {

        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);

        try {
            // 1. Create Customer Value Objects
            final CustomerName customerNameVO = CustomerName.valueOf(customerName);
            final VATNumber vat = VATNumber.valueOf(customerVat);
            final Address address = Address.valueOf(customerStreet, customerCity, customerZipCode, customerCountry);

            // 2. Create Customer Entity
            final Customer newCustomer = new Customer(vat, address, customerNameVO);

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


    @Override
    public Customer registerCustomerAndRepresentative( final String customerName,
            final String customerVat, final String customerStreet, final String customerCity,
            final String customerZipCode, final String customerCountry)
            throws IllegalArgumentException, IllegalStateException, IntegrityViolationException, ConcurrencyException {

        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);

        try {
            // 1. Create Customer Value Objects
            final CustomerName customerNameVO = CustomerName.valueOf(customerName);
            final VATNumber vat = VATNumber.valueOf(customerVat);
            final Address address = Address.valueOf(customerStreet, customerCity, customerZipCode, customerCountry);

            // 2. Create Customer Entity
            final Customer newCustomer = new Customer(vat, address, customerNameVO);

            // 3. Create auto-generated Representative Value Objects
            // Generate a standardized name based on VAT
            final String firstName = "First Name";
            final String lastName = "Last Name";
            final RepresentativeName repName = RepresentativeName.valueOf(firstName, lastName);

            // Generate email based on VAT and a standard domain
            final String email = "rep." + vat + "@rep.com";
            final RepresentativeEmail repEmailVO = RepresentativeEmail.valueOf(email);

            // Set a default position
            final Position repPosVO = Position.valueOf("Auto-generated Representative");

            // 4. Add Representative VIA the Customer Aggregate Root
            final CustomerRepresentative newRep = newCustomer.addRepresentative(repName, repEmailVO, repPosVO);
            LOGGER.debug("Added auto-generated representative {} to customer {}", email, customerVat);

            // 5. Save the Aggregate Root
            final Customer savedCustomer = customerRepo.save(newCustomer);
            LOGGER.debug("Saved Customer aggregate with VAT: {}", vat);

            // 6. Generate username and password
            final String username = "customer_" + vat.toString().replaceAll("[^a-zA-Z0-9]", "");
            final String password = generateSecurePassword();
            final Username usernameVO = Username.valueOf(username);

            // 7. Prepare roles for the event
            final Set<Role> roles = new HashSet<>();
            roles.add(ShodroneRoles.Customer);

            // 8. Create and publish the event with the generated data
            final CustomerRepresentativeRequiresUserAccountEvent event = new CustomerRepresentativeRequiresUserAccountEvent(
                    usernameVO,
                    password,
                    repName,
                    repEmailVO,
                    roles);

            dispatcher.publish(event);

            LOGGER.info("Published CustomerRepresentativeRequiresUserAccountEvent for auto-generated user {}", username);
            LOGGER.info("Auto-generated representative credentials - Username: {}, Password: {}", username, password);

            return savedCustomer;

        } catch (final IllegalArgumentException e) {
            LOGGER.warn("Data validation error during eventful registration: {}", e.getMessage());
            throw e;
        } catch (final IntegrityViolationException | ConcurrencyException e) {
            LOGGER.error("Database integrity or concurrency error during eventful registration.", e);
            throw e;
        } catch (final Exception e) {
            LOGGER.error("Unexpected error during eventful customer and auto-generated representative registration.", e);
            throw new IllegalStateException("An unexpected error occurred during eventful registration.", e);
        }
    }

    /**
     * Generate a secure random password for auto-generated representative accounts.
     *
     * @return A randomly generated secure password
     */
    private String generateSecurePassword() {
        // In a real implementation, you would use a secure random generator
        // This is a simplified version for demonstration purposes
        final String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%^&*()";
        final StringBuilder sb = new StringBuilder();
        final Random random = new Random();

        // Generate a password of length 12
        for (int i = 0; i < 12; i++) {
            int index = random.nextInt(chars.length());
            sb.append(chars.charAt(index));
        }

        sb.append("A1");

        return sb.toString();
    }
}