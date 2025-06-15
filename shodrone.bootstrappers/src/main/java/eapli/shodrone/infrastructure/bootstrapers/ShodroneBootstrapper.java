package eapli.shodrone.infrastructure.bootstrapers;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.application.AuthenticationService;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.framework.strings.util.Strings;
import eapli.framework.validations.Invariants;
import eapli.shodrone.infrastructure.bootstrapers.demo.ShodroneDemoBootstrapper;
import eapli.shodrone.infrastructure.bootstrapers.demo.ShowBootstrapper;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUserBuilder;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.usermanagement.domain.PhoneNumber;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import eapli.shodrone.usermanagement.domain.UserBuilderHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Set;

import static eapli.shodrone.infrastructure.bootstrapers.TestDataConstants.POWERUSER_PHONE;

/**
 * Shodrone Bootstrapping data. This class bootstraps Master/reference data of
 * the application.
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
        final Action[] actions = {
                new MasterUsersBootstrapper(),
                new ShodroneDemoBootstrapper(),
                new ShowBootstrapper() // Add ShowBootstrapper here
        };

        registerPowerUser(userRepository, PersistenceContext.repositories().shodroneUsers());
        authenticateForBootstrapping();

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
     *
     * @param userRepository         the user repository
     * @param shodroneUserRepository the shodrone user repository
     * @return the boolean
     */
    public static boolean registerPowerUser(final UserRepository userRepository, final ShodroneUserRepository shodroneUserRepository) { // Added shodroneUserRepository
        final var userBuilder = UserBuilderHelper.builder();
        userBuilder.withUsername(POWERUSER).withPassword(POWERUSER_PWD).withName("joe", "power")
                .withEmail(TestDataConstants.POWERUSER_EMAIL)
                .withRoles(Set.of(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN));
        final var newSystemUser = userBuilder.build();

        try {
            final var powerSystemUser = userRepository.save(newSystemUser);
            assert powerSystemUser != null;
            LOGGER.info("Registered power user (SystemUser) with ADMIN role for bootstrapping.");

            final ShodroneUserBuilder shodroneUserBuilder = new ShodroneUserBuilder();
            shodroneUserBuilder.withSystemUser(powerSystemUser)
                    .withPhoneNumber(PhoneNumber.valueOf(POWERUSER_PHONE));
            shodroneUserRepository.save(shodroneUserBuilder.build());
            LOGGER.info("Registered ShodroneUser for power user.");

            return true;
        } catch (ConcurrencyException | IntegrityViolationException e) {
            LOGGER.warn("Assuming power user {} already exists (activate trace log for details)", newSystemUser.username());
            LOGGER.trace("Assuming existing power user record", e);
            return false;
        } catch (final Exception e) {
            LOGGER.error("Failed to create ShodroneUser for power user {}: {}", newSystemUser.username(), e.getMessage());
            return false;
        }
    }


    /**
     * authenticate a super user to be able to register new users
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