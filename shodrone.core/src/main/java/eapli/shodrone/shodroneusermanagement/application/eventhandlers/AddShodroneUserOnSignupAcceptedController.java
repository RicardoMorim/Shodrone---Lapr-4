package eapli.shodrone.shodroneusermanagement.application.eventhandlers;

import eapli.framework.functional.Functions;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUserBuilder;
import eapli.shodrone.shodroneusermanagement.domain.events.NewUserRegisteredFromSignupEvent;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.usermanagement.domain.PhoneNumber;

import java.util.Optional;

/**
 * The type Add shodrone user on signup accepted controller.
 *
 * @author Paulo Gandra de Sousa
 */
/* package */ class AddShodroneUserOnSignupAcceptedController {

	private final UserRepository repo = PersistenceContext.repositories().users();
	private final ShodroneUserRepository shodroneUserRepository = PersistenceContext.repositories().shodroneUsers();

    /**
     * Add shodrone user shodrone user.
     *
     * @param event the event
     * @return the shodrone user
     */
    public ShodroneUser addShodroneUser(final NewUserRegisteredFromSignupEvent event) {
		final Optional<SystemUser> newUser = findUser(event);
		final PhoneNumber phoneNumber = event.phoneNumber();

		return newUser.map(u -> createShodroneUser(u, phoneNumber))
				.orElseThrow(() -> new IllegalStateException("SystemUser not found for event: " + event.username()));
	}

	private ShodroneUser createShodroneUser(SystemUser u, PhoneNumber phoneNumber) {
		final ShodroneUserBuilder shodroneUserBuilder = new ShodroneUserBuilder();
		shodroneUserBuilder.withSystemUser(u)
				.withPhoneNumber(phoneNumber); // Set the phone number
		// MecanographicNumber is no longer used here
		return shodroneUserRepository.save(shodroneUserBuilder.build());
	}

	@SuppressWarnings("squid:S1488")
	private Optional<SystemUser> findUser(final NewUserRegisteredFromSignupEvent event) {
		// since we are using events, the actual user may not yet be
		// created, so lets give it a time and wait
		final Optional<SystemUser> newUser = Functions.retry(() -> repo.ofIdentity(event.username()), 500, 30);
		return newUser;
	}
}
