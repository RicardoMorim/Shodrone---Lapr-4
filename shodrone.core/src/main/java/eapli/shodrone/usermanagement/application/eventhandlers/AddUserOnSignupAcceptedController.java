
package eapli.shodrone.usermanagement.application.eventhandlers;


import eapli.framework.application.UseCaseController;
import eapli.framework.domain.events.DomainEvent;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.framework.infrastructure.pubsub.EventPublisher;
import eapli.framework.infrastructure.pubsub.PubSubRegistry;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shodroneusermanagement.domain.events.NewUserRegisteredFromSignupEvent;
import eapli.shodrone.shodroneusermanagement.domain.events.SignupAcceptedEvent;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import eapli.shodrone.usermanagement.domain.UserBuilderHelper;

/**
 * The type Add user on signup accepted controller.
 *
 * @author Paulo Gandra de Sousa
 */
@UseCaseController
/* package */ class AddUserOnSignupAcceptedController {

	private final UserRepository userRepository = PersistenceContext.repositories().users();

	private final EventPublisher dispatcher = PubSubRegistry.publisher();

    /**
     * Add user system user.
     *
     * @param theSignupRequest the the signup request
     * @return system user
     * @throws ConcurrencyException
     * @throws IntegrityViolationException
     */
    public SystemUser addUser(final SignupAcceptedEvent theSignupRequest) {

		final SystemUserBuilder userBuilder = UserBuilderHelper.builder();
		userBuilder.withUsername(theSignupRequest.username()).withPassword(theSignupRequest.password())
				.withName(theSignupRequest.name()).withEmail(theSignupRequest.email())
				.withRoles(ShodroneRoles.Customer);
		final SystemUser newUser = userRepository.save(userBuilder.build());

		// notify interested parties
		final DomainEvent event = new NewUserRegisteredFromSignupEvent(theSignupRequest.phoneNumber(),
				newUser.username());
		dispatcher.publish(event);

		return newUser;
	}
}
