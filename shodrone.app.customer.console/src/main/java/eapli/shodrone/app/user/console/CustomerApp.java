package eapli.shodrone.app.user.console;


import eapli.shodrone.app.common.console.presentation.authz.LoginAction;
import eapli.shodrone.app.user.console.presentation.MainMenu;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodronePasswordPolicy;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;

/**
 * The type Customer app.
 *
 * @author Paulo Gandra Sousa
 */
@SuppressWarnings("squid:S106")
public final class CustomerApp {

    /**
     * Empty constructor is private to avoid instantiation of this class.
     */
    private CustomerApp() {
    }

    /**
     * Main.
     *
     * @param args the args
     */
    public static void main(final String[] args) {
        System.out.println("=====================================");
        System.out.println("Shodrone Customer Console Application");
        System.out.println("(C) 2025 Group 2 LAPR4 ISEP");
        System.out.println("=====================================");

        AuthzRegistry.configure(PersistenceContext.repositories().users(),
                new ShodronePasswordPolicy(), new PlainTextEncoder());

        // login and go to main menu
        if (new LoginAction(ShodroneRoles.Customer).execute()) {
            final MainMenu menu = new MainMenu();
            menu.mainLoop();
        }

        // exiting the application, closing all threads
        System.exit(0);
    }
}
