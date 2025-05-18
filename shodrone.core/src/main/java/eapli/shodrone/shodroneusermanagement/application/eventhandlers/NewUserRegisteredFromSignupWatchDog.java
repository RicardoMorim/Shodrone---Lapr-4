package eapli.shodrone.shodroneusermanagement.application.eventhandlers;

import eapli.framework.domain.events.DomainEvent;
import eapli.framework.infrastructure.pubsub.EventHandler;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.shodroneusermanagement.domain.events.NewUserRegisteredFromSignupEvent;

/**
 * The type New user registered from signup watch dog.
 *
 * @author Paulo Gandra de Sousa
 */
public class NewUserRegisteredFromSignupWatchDog implements EventHandler {

	/*
	 * (non-Javadoc)
	 *
	 * @see eapli.framework.domain.events.EventHandler#onEvent(eapli.framework.
	 * domain. events.DomainEvent)
	 */
	@Override
	public void onEvent(final DomainEvent domainevent) {
		Preconditions.ensure(domainevent instanceof NewUserRegisteredFromSignupEvent);

        assert domainevent instanceof NewUserRegisteredFromSignupEvent;
        final NewUserRegisteredFromSignupEvent event = (NewUserRegisteredFromSignupEvent) domainevent;

		final var controller = new AddShodroneUserOnSignupAcceptedController();
		controller.addShodroneUser(event);
	}
}
