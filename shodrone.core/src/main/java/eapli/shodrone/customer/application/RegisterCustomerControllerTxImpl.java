package eapli.shodrone.customer.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.shodrone.customer.domain.*;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.infrastructure.persistence.RepositoryFactory;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
 * Transactional implementation of the RegisterCustomerController.
 * Performs all operations within a single database transaction.
 */
@UseCaseController
public class RegisterCustomerControllerTxImpl implements RegisterCustomerController { // Implement interface

    private static final Logger LOGGER = LogManager.getLogger(RegisterCustomerControllerTxImpl.class);

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userSvc = AuthzRegistry.userService();
    // No need for factory here, get context directly if needed, or get repos directly
    private final RepositoryFactory repoFactory = PersistenceContext.repositories();


    @Override // Add Override annotation
    public Customer registerCustomerAndRepresentative(
            final String customerVat, final String customerStreet, final String customerCity,
            final String customerZipCode, final String customerCountry,
            final String repFirstName, final String repLastName, final String repEmail, final String repPosition,
            final String repUsername, final String repPassword)
            throws IllegalArgumentException, IllegalStateException, IntegrityViolationException, ConcurrencyException {

        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);

        // Obtain a transactional context
        final TransactionalContext txCtx = repoFactory.newTransactionalContext();
        // Get repositories within the transaction
        final CustomerRepositoryInterface customerRepo = repoFactory.customers(txCtx);
        // No need for representativeRepo here if using cascade

        txCtx.beginTransaction();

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

            // 5. Create System User for Representative (Directly in this transaction)
            final Set<Role> roles = new HashSet<>();
            roles.add(ShodroneRoles.Customer); // Assign the specific Customer role
            final SystemUser repUser = userSvc.registerNewUser(repUsername, repPassword, repFirstName, repLastName, repEmail, roles);
            LOGGER.debug("Registered SystemUser for representative: {}", repUsername);
            // Optionally: Link repUser.username() back to CustomerRepresentative entity if needed

            // 6. Save the Aggregate Root - Cascade will handle the representative
            customerRepo.save(newCustomer);
            LOGGER.debug("Saved Customer aggregate with VAT: {}", vat);

            // 7. Commit Transaction
            txCtx.commit();
            LOGGER.info("Successfully registered Customer {} and Representative User {} (Transactional)", vat, repUsername);

            return newCustomer;

        } catch (final IllegalArgumentException e) {
            txCtx.rollback();
            LOGGER.warn("Data validation error during transactional registration: {}", e.getMessage());
            throw e;
        } catch (final IntegrityViolationException | ConcurrencyException e) {
            txCtx.rollback();
            LOGGER.error("Database integrity or concurrency error during transactional registration.", e);
            throw e;
        } catch (final Exception e) {
            txCtx.rollback();
            LOGGER.error("Unexpected error during transactional customer and representative registration.", e);
            throw new IllegalStateException("An unexpected error occurred during transactional registration.", e);
        }
    }

    /**
     * @param customerVat
     * @param customerStreet
     * @param customerCity
     * @param customerZipCode
     * @param customerCountry
     * @return
     * @throws IllegalArgumentException
     * @throws IllegalStateException
     * @throws IntegrityViolationException
     * @throws ConcurrencyException
     */
    @Override
    public Customer registerCustomerAndRepresentative(String customerVat, String customerStreet, String customerCity, String customerZipCode, String customerCountry) throws IllegalArgumentException, IllegalStateException, IntegrityViolationException, ConcurrencyException {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);

        // Obtain a transactional context
        final TransactionalContext txCtx = repoFactory.newTransactionalContext();
        // Get repositories within the transaction
        final CustomerRepositoryInterface customerRepo = repoFactory.customers(txCtx);

        txCtx.beginTransaction();

        try {
            // 1. Create Customer Value Objects
            final VATNumber vat = VATNumber.valueOf(customerVat);
            final Address address = Address.valueOf(customerStreet, customerCity, customerZipCode, customerCountry);

            // 2. Create Customer Entity
            final Customer newCustomer = new Customer(vat, address);

            // 3. Create auto-generated Representative Value Objects
            // Generate a standardized name based on VAT
            final String firstName = "Representative";
            final String lastName = vat.toString().substring(0, Math.min(vat.toString().length(), 8));
            final RepresentativeName repName = RepresentativeName.valueOf(firstName, lastName);

            // Generate email based on VAT and a standard domain
            final String email = "rep." + vat.toString() + "@customer.shodrone.com";
            final RepresentativeEmail repEmailVO = RepresentativeEmail.valueOf(email);

            // Set a default position
            final Position repPosVO = Position.valueOf("Auto-generated Representative");

            // 4. Add Representative VIA the Customer Aggregate Root
            final CustomerRepresentative newRep = newCustomer.addRepresentative(repName, repEmailVO, repPosVO);
            LOGGER.debug("Added auto-generated representative {} to customer {}", email, customerVat);

            // 5. Create System User for Representative
            final Set<Role> roles = new HashSet<>();
            roles.add(ShodroneRoles.Customer); // Assign the Customer role

            // Generate username and password based on VAT
            final String username = "customer_" + vat.toString().replaceAll("[^a-zA-Z0-9]", "");
            // Generate a random secure password (in production, this should be sent to the customer)
            final String password = generateSecurePassword();

            final SystemUser repUser = userSvc.registerNewUser(username, password, firstName, lastName, email, roles);
            LOGGER.debug("Registered SystemUser for auto-generated representative: {}", username);
            LOGGER.info("Auto-generated representative credentials - Username: {}, Password: {}", username, password);

            // 6. Save the Aggregate Root - Cascade will handle the representative
            customerRepo.save(newCustomer);
            LOGGER.debug("Saved Customer aggregate with VAT: {}", vat);

            // 7. Commit Transaction
            txCtx.commit();
            LOGGER.info("Successfully registered Customer {} with auto-generated Representative User {} (Transactional)", vat, username);

            return newCustomer;

        } catch (final IllegalArgumentException e) {
            txCtx.rollback();
            LOGGER.warn("Data validation error during transactional registration: {}", e.getMessage());
            throw e;
        } catch (final IntegrityViolationException | ConcurrencyException e) {
            txCtx.rollback();
            LOGGER.error("Database integrity or concurrency error during transactional registration.", e);
            throw e;
        } catch (final Exception e) {
            txCtx.rollback();
            LOGGER.error("Unexpected error during transactional customer and representative registration.", e);
            throw new IllegalStateException("An unexpected error occurred during transactional registration.", e);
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

        // Generate a password of length 6 + 2
        for (int i = 0; i < 6; i++) {
            int index = random.nextInt(chars.length());
            sb.append(chars.charAt(index));
        }

        sb.append("A1"); // Ensure at least one digit and one uppercase letter

        return sb.toString();
    }

}