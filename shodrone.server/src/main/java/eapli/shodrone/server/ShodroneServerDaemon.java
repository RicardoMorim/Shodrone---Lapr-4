package eapli.shodrone.server;

import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.server.presentation.ShodroneServer;
import eapli.shodrone.usermanagement.domain.ShodronePasswordPolicy;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;

/**
 * The type Shodrone server daemon.
 */
public final class ShodroneServerDaemon {

    private static final int TCP_SERVER_PORT = 12345;
    private static final int HTTP_PORT = 8080;

    private ShodroneServerDaemon() {
        // Prevent instantiation
    }

    /**
     * Main.
     *
     * @param args the args
     */
    public static void main(final String[] args) {
        System.out.println("Configuring Shodrone Server Daemon...");

        // Configure authentication and persistence
        AuthzRegistry.configure(
                PersistenceContext.repositories().users(),
                new ShodronePasswordPolicy(),
                new PlainTextEncoder()
        );

        System.out.println("Starting TCP Server on port " + TCP_SERVER_PORT);
        System.out.println("Serving HTTP on port " + HTTP_PORT);
        final ShodroneServer server = new ShodroneServer(TCP_SERVER_PORT, HTTP_PORT);
        server.start();

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            server.stop();
            System.out.println("Exiting Shodrone Server Daemon.");
        }));

    }
}