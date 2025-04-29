package eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.application.eventhandlers;

import java.util.Optional;


import eapli.framework.functional.Functions;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.domain.ShodroneUser;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.domain.ShodroneUserBuilder;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.domain.events.NewUserRegisteredFromSignupEvent;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;

/**
 * @author Paulo Gandra de Sousa
 */
/* package */ class AddShodroneUserOnSignupAcceptedController {

	private final UserRepository repo = PersistenceContext.repositories().users();
	private final ShodroneUserRepository cafeteriaUserRepository = PersistenceContext.repositories().shodroneUsers();

	public ShodroneUser addCafeteriaUser(final NewUserRegisteredFromSignupEvent event) {
		final Optional<SystemUser> newUser = findUser(event);
		return newUser.map(u -> createCafeteriaUser(event, u)).orElseThrow(IllegalStateException::new);
	}

	private ShodroneUser createCafeteriaUser(final NewUserRegisteredFromSignupEvent event, SystemUser u) {
		final var cafeteriaUser = new ShodroneUserBuilder().withMecanographicNumber(event.mecanographicNumber())
				.withSystemUser(u).build();
		return cafeteriaUserRepository.save(cafeteriaUser);
	}

	@SuppressWarnings("squid:S1488")
	private Optional<SystemUser> findUser(final NewUserRegisteredFromSignupEvent event) {
		// since we are using events, the actual user may not yet be
		// created, so lets give it a time and wait
		final Optional<SystemUser> newUser = Functions.retry(() -> repo.ofIdentity(event.username()), 500, 30);
		return newUser;
	}
}
