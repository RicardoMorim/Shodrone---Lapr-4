package eapli.shodrone.shodroneusermanagement.domain.events;


import eapli.framework.domain.events.DomainEventBase;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.authz.domain.model.Name;
import eapli.framework.infrastructure.authz.domain.model.Password;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.shodrone.shodroneusermanagement.domain.SignupRequest;
import eapli.shodrone.usermanagement.domain.PhoneNumber;

/**
 * This is the event that is published when a {@link SignupRequest} is
 * accepted.
 * <p>
 * It is published by an
 * {@link eapli.framework.infrastructure.eventpubsub.EventPublisher}, in this
 * case inside
 * {@link eapli.ecafeteria.cafeteriausermanagement.application.AcceptRefuseSignupRequestControllerEventfulImpl}.
 * <p>
 * Afterwards it is processed by any
 * {@link eapli.framework.infrastructure.eventpubsub.EventHandler} that may
 * consume these types of events (e.g.
 * {@link eapli.ecafeteria.usermanagement.application.eventhandlers.SignupAcceptedWatchDog}.
 *
 * @author Paulo Gandra de Sousa
 */
public class SignupAcceptedEvent extends DomainEventBase {

    private static final long serialVersionUID = 1L;

    private final SignupRequest theSignupRequest;

    /**
     * Instantiates a new Signup accepted event.
     *
     * @param theSignupRequest the the signup request
     */
    public SignupAcceptedEvent(final SignupRequest theSignupRequest) {
        this.theSignupRequest = theSignupRequest;
    }

    /**
     * Username username.
     *
     * @return the username
     */
    public Username username() {
        return theSignupRequest.username();
    }

    /**
     * Password password.
     *
     * @return the password
     */
    public Password password() {
        return theSignupRequest.password();
    }

    /**
     * Name name.
     *
     * @return the name
     */
    public Name name() {
        return theSignupRequest.name();
    }

    /**
     * Email email address.
     *
     * @return the email address
     */
    public EmailAddress email() {
        return theSignupRequest.email();
    }

    /**
     * Phone number phone number.
     *
     * @return the phone number
     */
    public PhoneNumber phoneNumber() {
        return theSignupRequest.phoneNumber();
    }

    @Override
    public String toString() {
        return "SignupAccepted(" + username() + ")";
    }
}
