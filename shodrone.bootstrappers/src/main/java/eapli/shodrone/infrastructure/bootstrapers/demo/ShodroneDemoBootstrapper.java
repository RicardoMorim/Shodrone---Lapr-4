package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.infrastructure.authz.application.AuthenticationService;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.strings.util.Strings;
import eapli.framework.validations.Invariants;
import eapli.shodrone.infrastructure.bootstrapers.TestDataConstants;

/**
 * Shodrone Bootstrapping Demo data. This class bootstraps data for demo
 * purposes. It's main purpose is to avoid entering data in the UI while testing
 * and speedup the process.
 */
@SuppressWarnings("squid:S106")
public class ShodroneDemoBootstrapper implements Action {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final AuthenticationService authenticationService = AuthzRegistry.authenticationService();

    @Override
    public boolean execute() {
        authenticateForBootstrapping();
        final Action[] actions = {
                new BackofficeUsersBootstrapper(),
                new ShodroneUserBootstrapper(),
                new CustomerBootstrapper(),
                new FigureCategoryBootstrapper(),
                new FigureBootstrapper(),
                new ShowRequestBootstrapper(),
                new ShowProposalBootstrapper(),
                new DSLPluginBootstrapper()
        };
        boolean ret = true;
        for (final Action boot : actions) {
            System.out.println("Bootstrapping " + nameOfEntity(boot) + "...");
            ret &= boot.execute();
        }
        return ret;
    }


    /**
     * authenticate a super user to be able to register new users
     */
    protected void authenticateForBootstrapping() {
        authenticationService.authenticate(TestDataConstants.POWERUSER_USERNAME, TestDataConstants.POWERUSER_PWD);
        Invariants.ensure(authz.hasSession());
    }

    private String nameOfEntity(final Action boot) {
        final String name = boot.getClass().getSimpleName();
        return Strings.left(name, name.length() - "Bootstrapper".length());
    }
}
