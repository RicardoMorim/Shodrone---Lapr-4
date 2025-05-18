package eapli.backoffice.shodrone.app.backoffice.console;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.MainMenu;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.pubsub.EventDispatcher;
import eapli.shodrone.app.common.console.ShodroneBaseApplication;
import eapli.shodrone.app.common.console.presentation.authz.LoginUI;
import eapli.shodrone.customer.application.eventHandlers.RegisterUserForCustomerRepresentativeWatchdog;
import eapli.shodrone.customer.domain.events.CustomerRepresentativeRequiresUserAccountEvent;
import eapli.shodrone.infraestructure.authz.AuthenticationCredentialHandler;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shodroneusermanagement.application.eventhandlers.NewUserRegisteredFromSignupWatchDog;
import eapli.shodrone.shodroneusermanagement.domain.events.NewUserRegisteredFromSignupEvent;
import eapli.shodrone.shodroneusermanagement.domain.events.SignupAcceptedEvent;
import eapli.shodrone.showProposal.Application.EventHandlers.CreateProposalOnRequestAcceptedWatchDog;
import eapli.shodrone.showProposal.Application.EventHandlers.ShowRequestAcceptedForProposalEvent;
import eapli.shodrone.usermanagement.application.eventhandlers.SignupAcceptedWatchDog;
import eapli.shodrone.usermanagement.domain.ShodronePasswordPolicy;


/**
 * The type Shodrone backoffice.
 */
@SuppressWarnings("squid:S106")
public final class ShodroneBackoffice extends ShodroneBaseApplication {

    /**
     * avoid instantiation of this class.
     */
    private ShodroneBackoffice() {
    }

    /**
     * Main.
     *
     * @param args the command line arguments
     */
    public static void main(final String[] args) {

        new ShodroneBackoffice().run(args);
    }

    @Override
    protected void doMain(final String[] args) {
        // login and go to main menu
        final boolean authenticated = new LoginUI(new AuthenticationCredentialHandler()).show();
        if (authenticated) {
            // go to main menu
            final var menu = new MainMenu();
            menu.mainLoop();
        }
    }

    @Override
    protected String appTitle() {
        return "Shodrone Back Office";
    }

    @Override
    protected String appGoodbye() {
        return "Shodrone Back Office";
    }

    @Override
    protected void configureAuthz() {
        AuthzRegistry.configure(PersistenceContext.repositories().users(), new ShodronePasswordPolicy(),
                new PlainTextEncoder());
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void doSetupEventHandlers(final EventDispatcher dispatcher) {
        dispatcher.subscribe(new NewUserRegisteredFromSignupWatchDog(), NewUserRegisteredFromSignupEvent.class);
        dispatcher.subscribe(new SignupAcceptedWatchDog(), SignupAcceptedEvent.class);
        dispatcher.subscribe(new RegisterUserForCustomerRepresentativeWatchdog(), CustomerRepresentativeRequiresUserAccountEvent.class);
        dispatcher.subscribe(new CreateProposalOnRequestAcceptedWatchDog(), ShowRequestAcceptedForProposalEvent.class);
    }
}
