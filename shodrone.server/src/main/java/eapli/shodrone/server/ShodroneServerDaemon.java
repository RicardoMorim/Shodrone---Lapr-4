package eapli.shodrone.server;

import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.server.presentation.ShodroneServer;
import eapli.shodrone.usermanagement.domain.ShodronePasswordPolicy;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;

public final class ShodroneServerDaemon {

    private static final int SERVER_PORT = 12345; // Change as needed

    private ShodroneServerDaemon() {
        // Prevent instantiation
    }

    public static void main(final String[] args) {
        System.out.println("Configuring Shodrone Server Daemon...");

        // Configure authentication and persistence
        AuthzRegistry.configure(
                PersistenceContext.repositories().users(),
                new ShodronePasswordPolicy(),
                new PlainTextEncoder()
        );

        System.out.println("Starting Shodrone Server on port " + SERVER_PORT);
        final ShodroneServer server = new ShodroneServer(SERVER_PORT);
        server.start();

        System.out.println("Exiting Shodrone Server Daemon.");
        System.exit(0);
    }
}