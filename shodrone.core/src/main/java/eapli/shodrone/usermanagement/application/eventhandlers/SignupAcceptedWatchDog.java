
package eapli.shodrone.usermanagement.application.eventhandlers;

import eapli.framework.domain.events.DomainEvent;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.pubsub.EventHandler;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.shodroneusermanagement.domain.events.SignupAcceptedEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Event handler for {@link SignupAcceptedEvent}.
 * <p>
 * Every time a {@link SignupAcceptedEvent} is published, this class will be
 * listening for its occurrence.
 * <p>
 * In this case, for {@link SignupAcceptedWatchDog to be able to subscribe for
 * these events, this class must be setup beforehand. }**
 *
 * @author Paulo Gandra de Sousa
 */
public class SignupAcceptedWatchDog implements EventHandler {
	private static final Logger LOGGER = LogManager.getLogger(SignupAcceptedWatchDog.class);

	@Override
	public void onEvent(final DomainEvent domainevent) {
		Preconditions.ensure(domainevent instanceof SignupAcceptedEvent);

        assert domainevent instanceof SignupAcceptedEvent;
        final SignupAcceptedEvent event = (SignupAcceptedEvent) domainevent;

		final AddUserOnSignupAcceptedController controller = new AddUserOnSignupAcceptedController();
		try {
			controller.addUser(event);
		} catch (final IntegrityViolationException e) {
			// TODO provably should send some warning email...
			LOGGER.error("Unable to register new user on signup event", e);
		}
	}
}
