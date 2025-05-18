package eapli.shodrone.customer.application;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.pubsub.impl.inprocess.service.InProcessPubSub;
import eapli.framework.util.Utility;
import eapli.shodrone.Application;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;

/**
 * Factory for creating the appropriate RegisterCustomerController implementation
 * based on application settings.
 */
@Utility
public final class RegisterCustomerControllerFactory {

    private RegisterCustomerControllerFactory() {
        // Ensure utility class
    }

    /**
     * Build register customer controller.
     *
     * @return the register customer controller
     */
    public static RegisterCustomerController build() {
        if (Application.settings().useEventfulControllers()) {
            // Eventful implementation
            return new RegisterCustomerControllerEventfulImpl(
                    PersistenceContext.repositories().customers(), // Get CustomerRepositoryInterface
                    AuthzRegistry.authorizationService(),
                    InProcessPubSub.publisher() // Use the configured publisher
            );
        } else {
            // Transactional implementation
            return new RegisterCustomerControllerTxImpl();
        }
    }
}