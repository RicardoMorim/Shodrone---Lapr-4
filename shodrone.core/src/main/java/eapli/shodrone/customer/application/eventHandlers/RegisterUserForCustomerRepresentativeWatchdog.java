package eapli.shodrone.customer.application.eventHandlers;

import eapli.framework.domain.events.DomainEvent;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;

import eapli.framework.infrastructure.pubsub.EventHandler;
import eapli.shodrone.customer.domain.events.CustomerRepresentativeRequiresUserAccountEvent;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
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
            final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
            LOGGER.debug("Received CustomerRepresentativeRequiresUserAccountEvent for username: {}", event.username());
            try {
                txCtx.beginTransaction();
                userSvc.registerNewUser(
                        event.username().toString(),
                        event.password(),
                        event.name().firstName(),
                        event.name().lastName(),
                        event.email().toString(),
                        event.roles()
                );
                LOGGER.info("Successfully created SystemUser {} triggered by event.", event.username());
                txCtx.commit();
            } catch (final IntegrityViolationException e) {
                if (txCtx.isActive()) txCtx.rollback();
                LOGGER.error("Error creating user {}: Username or email might already exist.", event.username(), e);
            } catch (final ConcurrencyException e) {
                if (txCtx.isActive()) txCtx.rollback();
                LOGGER.error("Concurrency error while creating user {}.", event.username(), e);
            } catch (final Exception e) {
                if (txCtx.isActive()) txCtx.rollback();
                // Catch specific exceptions from registerNewUser if possible (e.g., IllegalArgumentException for invalid password)
                LOGGER.error("Failed to create SystemUser {} based on event.", event.username(), e);
            }
        } else {
            LOGGER.warn("Received event of unexpected type: {}", domainEvent.getClass().getName());
        }
    }
}