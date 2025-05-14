// filepath: c:\Users\Ricar\Desktop\sem4pi-2024-2025-sem4pi_2024_2025_g02\shodrone.bootstrappers\src\main\java\eapli\shodrone\infrastructure\bootstrapers\ShodroneBootstrapper.java
package eapli.shodrone.infrastructure.bootstrapers;

import eapli.shodrone.infrastructure.bootstrapers.demo.ShodroneDemoBootstrapper;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import eapli.shodrone.usermanagement.domain.UserBuilderHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.application.AuthenticationService;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.framework.strings.util.Strings;
import eapli.framework.validations.Invariants;

import java.util.Set; // Import Set

/**
 * eCafeteria Bootstrapping data. This class bootstraps Master/reference data of
 * the application.
 *
 */
@SuppressWarnings("squid:S106")
public class ShodroneBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(ShodroneBootstrapper.class);

    // Use constants from TestDataConstants
    private static final String POWERUSER_PWD = TestDataConstants.POWERUSER_PWD;
    private static final String POWERUSER = TestDataConstants.POWERUSER_USERNAME;

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final AuthenticationService authenticationService = AuthzRegistry.authenticationService();
    private final UserRepository userRepository = PersistenceContext.repositories().users();

    @Override
    public boolean execute() {
        // declare bootstrap actions
        final Action[] actions = { new MasterUsersBootstrapper(), new ShodroneDemoBootstrapper()};

        registerPowerUser(userRepository); // Register poweruser first
        authenticateForBootstrapping(); // Authenticate as poweruser

        // execute all bootstrapping
        var ret = true;
        for (final Action boot : actions) {
            System.out.println("Bootstrapping " + nameOfEntity(boot) + "...");
            ret &= boot.execute();
        }
        return ret;
    }

    /**
     * Register a power user directly in the persistence layer as we need to
     * circumvent authorizations in the Application Layer.
     * Give ADMIN role for bootstrapping subsequent data.
     */
    public static boolean registerPowerUser(final UserRepository userRepository) {
        final var userBuilder = UserBuilderHelper.builder();
        userBuilder.withUsername(POWERUSER).withPassword(POWERUSER_PWD).withName("joe", "power")
                .withEmail("joe.power@shodrone.com")
                // Give both POWER_USER and ADMIN roles
                .withRoles(Set.of(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN));
        final var newUser = userBuilder.build();

        try {
            final var poweruser = userRepository.save(newUser);
            assert poweruser != null;
            LOGGER.info("Registered power user with ADMIN role for bootstrapping.");
            return true;
        } catch (ConcurrencyException | IntegrityViolationException e) {
            // ignoring exception. assuming it is just a primary key violation
            // due to the tentative of inserting a duplicated user
            LOGGER.warn("Assuming power user {} already exists (activate trace log for details)", newUser.username());
            LOGGER.trace("Assuming existing power user record", e);
            return false; // Indicate it might already exist
        }
    }

    /**
     * authenticate a super user to be able to register new users
     *
     */
    protected void authenticateForBootstrapping() {
        // Use the corrected password constant
        authenticationService.authenticate(POWERUSER, POWERUSER_PWD);
        Invariants.ensure(authz.hasSession());
        LOGGER.info("Authenticated as power user for bootstrapping.");
    }

    private String nameOfEntity(final Action boot) {
        final var name = boot.getClass().getSimpleName();
        return Strings.left(name, name.length() - "Bootstrapper".length());
    }
}