package eapli.shodrone.customer.application.eventHandlers;

import eapli.framework.domain.events.DomainEvent;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;

import eapli.framework.infrastructure.pubsub.EventHandler;
import eapli.shodrone.customer.domain.events.CustomerRepresentativeRequiresUserAccountEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Event handler (watchdog) that reacts to CustomerRepresentativeRequiresUserAccountEvent
 * and creates the corresponding SystemUser.
 */
public class RegisterUserForCustomerRepresentativeWatchdog implements EventHandler {
    private static final Logger LOGGER = LogManager.getLogger(RegisterUserForCustomerRepresentativeWatchdog.class);

    // Get the service needed to create the user
    private final UserManagementService userSvc = AuthzRegistry.userService();

    @Override
    public void onEvent(final DomainEvent domainEvent) {
        if (domainEvent instanceof CustomerRepresentativeRequiresUserAccountEvent event) {
            LOGGER.debug("Received CustomerRepresentativeRequiresUserAccountEvent for username: {}", event.username());
            try {
                // Pass the raw password string directly from the event
                userSvc.registerNewUser(
                        event.username().toString(),
                        event.password(), // Pass the raw String
                        event.name().firstName(),
                        event.name().lastName(),
                        event.email().toString(),
                        event.roles()
                );
                LOGGER.info("Successfully created SystemUser {} triggered by event.", event.username());

            } catch (final IntegrityViolationException e) {
                LOGGER.error("Error creating user {}: Username or email might already exist.", event.username(), e);
            } catch (final ConcurrencyException e) {
                LOGGER.error("Concurrency error while creating user {}.", event.username(), e);
            } catch (final Exception e) {
                // Catch specific exceptions from registerNewUser if possible (e.g., IllegalArgumentException for invalid password)
                LOGGER.error("Failed to create SystemUser {} based on event.", event.username(), e);
            }
        } else {
            LOGGER.warn("Received event of unexpected type: {}", domainEvent.getClass().getName());
        }
    }
}