
package eapli.shodrone.usermanagement.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.framework.time.util.CurrentTimeCalendars;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneInternalEmailPolicy;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUserBuilder;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.usermanagement.domain.EmailPolicy;
import eapli.shodrone.usermanagement.domain.PhoneNumber;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.Calendar;
import java.util.Set;


/**
 * The type Add user controller.
 */
@UseCaseController
public class AddUserController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userSvc = AuthzRegistry.userService();
    private final EmailPolicy internalEmailPolicy = new ShodroneInternalEmailPolicy();
    private final ShodroneUserRepository shodroneUserRepository = PersistenceContext.repositories().shodroneUsers();

    /**
     * Get role types role [ ].
     *
     * @return the role [ ]
     */
    public Role[] getRoleTypes() {
        return ShodroneRoles.nonUserValues();
    }


    /**
     * Adds a SystemUser with an associated ShodroneUser (and thus a phone number).
     * Intended for users like Drone Pilots.
     *
     * @param usernameStr    the username for the SystemUser (PK)
     * @param password       the raw password
     * @param firstName      the user's first name
     * @param lastName       the user's last name
     * @param emailStr       the user's email address
     * @param roles          the set of roles for the user (e.g., ShodroneRoles.Customer)
     * @param phoneNumberStr the user's phone number
     * @param createdOn      the date when the user was created
     * @return the created SystemUser
     */
    public SystemUser addUser(final String usernameStr, final String password, final String firstName,
                              final String lastName, final String emailStr, final Set<Role> roles,
                              final String phoneNumberStr,
                              final Calendar createdOn) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        // Validate email for internal staff (e.g., @shodrone.com domain)
        if (!internalEmailPolicy.isSatisfiedBy(emailStr)) {
            throw new IllegalArgumentException("User email for internal staff must belong to the @shodrone.com domain and be a valid format.");
        }
        // The check for usernameStr.equalsIgnoreCase(emailStr) is removed to allow distinct username and email.

        if (phoneNumberStr == null || phoneNumberStr.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number is required for users with a Shodrone profile.");
        }

        final Username username = Username.valueOf(usernameStr);
        final PhoneNumber phoneNumber = PhoneNumber.valueOf(phoneNumberStr);

        // Obtain a transactional context
        final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
        // Obtain ShodroneUserRepository with the transactional context
        final ShodroneUserRepository shodroneUserRepoWithTx = PersistenceContext.repositories().shodroneUsers(txCtx);

        SystemUser newSystemUser = null;
        try {
            txCtx.beginTransaction();

            newSystemUser = userSvc.registerNewUser(String.valueOf(username), password, firstName, lastName, emailStr, roles,
                    createdOn);

            // If SystemUser creation is successful, create ShodroneUser
            if (newSystemUser != null) {
                final ShodroneUserBuilder shodroneUserBuilder = new ShodroneUserBuilder();
                shodroneUserBuilder.withSystemUser(newSystemUser)
                        .withPhoneNumber(phoneNumber);
                ShodroneUser newShodroneUser = shodroneUserBuilder.build();
                shodroneUserRepoWithTx.save(newShodroneUser);
            } else {
                // Should not happen if registerNewUser throws exception on failure
                throw new RuntimeException("SystemUser creation failed silently.");
            }

            txCtx.commit();
        } catch (final IllegalArgumentException | ConcurrencyException | IntegrityViolationException e) {
            // Rollback transaction on known domain/persistence exceptions
            if (txCtx.isActive()) {
                txCtx.rollback();
            }
            throw e; // Re-throw the original exception
        } catch (final Exception e) {
            // Rollback transaction on any other unexpected exception
            if (txCtx.isActive()) {
                txCtx.rollback();
            }
            // Wrap and re-throw as a runtime exception if it's not already one
            throw new RuntimeException("An unexpected error occurred during user creation: " + e.getMessage(), e);
        }
        return newSystemUser; // newSystemUser will be null if an exception occurred before assignment and was caught
    }

    /**
     * Add user system user.
     *
     * @param username       the username
     * @param password       the password
     * @param firstName      the first name
     * @param lastName       the last name
     * @param email          the email
     * @param roles          the roles
     * @param phoneNumberStr the phone number str
     * @return the system user
     */
    public SystemUser addUser(final String username, final String password, final String firstName,
                              final String lastName, final String email, final Set<Role> roles,
                              final String phoneNumberStr) {
        return addUser(username, password, firstName, lastName, email, roles, phoneNumberStr, CurrentTimeCalendars.now());
    }

    /**
     * Adds a SystemUser without an associated ShodroneUser (and thus no phone number).
     * Intended for users like Customer Representatives. This operation is also transactional.
     *
     * @param usernameStr the username for the SystemUser (PK)
     * @param password    the raw password
     * @param firstName   the user's first name
     * @param lastName    the user's last name
     * @param emailStr    the user's email address
     * @param roles       the set of roles for the user (e.g., ShodroneRoles.Customer)
     * @return the created SystemUser
     */
    public SystemUser addUser(String usernameStr, String password, String firstName, String lastName, String emailStr, Set<Role> roles) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN, ShodroneRoles.CRM_MANAGER);

        final Username username = Username.valueOf(usernameStr);

        // For a single operation, explicit transaction management here is less critical
        // if userSvc.registerNewUser is already transactional. However, for consistency:
        final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
        SystemUser newSystemUser = null;
        try {
            txCtx.beginTransaction();
            newSystemUser = userSvc.registerNewUser(String.valueOf(username), password, firstName, lastName, emailStr, roles, CurrentTimeCalendars.now());
            txCtx.commit();
        } catch (final IllegalArgumentException | ConcurrencyException | IntegrityViolationException e) {
            if (txCtx.isActive()) {
                txCtx.rollback();
            }
            throw e;
        } catch (final Exception e) {
            if (txCtx.isActive()) {
                txCtx.rollback();
            }
            throw new RuntimeException("An unexpected error occurred during SystemUser-only creation: " + e.getMessage(), e);
        }
        return newSystemUser;
    }
}