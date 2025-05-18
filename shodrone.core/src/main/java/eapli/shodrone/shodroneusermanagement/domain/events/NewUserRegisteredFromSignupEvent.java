package eapli.shodrone.shodroneusermanagement.domain.events;

import eapli.framework.domain.events.DomainEvent;
import eapli.framework.domain.events.DomainEventBase;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.shodrone.usermanagement.domain.PhoneNumber;

/**
 * The type New user registered from signup event.
 *
 * @author Paulo Gandra de Sousa
 */
public class NewUserRegisteredFromSignupEvent extends DomainEventBase implements DomainEvent {

    private static final long serialVersionUID = 1L;

    private final PhoneNumber phoneNumber;
    private final Username newUser;

    /**
     * Instantiates a new New user registered from signup event.
     *
     * @param phoneNumber the phone number
     * @param newUser     the new user
     */
    public NewUserRegisteredFromSignupEvent(final PhoneNumber phoneNumber,
            final Username newUser) {
        this.phoneNumber = phoneNumber;
        this.newUser = newUser;
    }

    /**
     * Phone number phone number.
     *
     * @return the phone number
     */
    public PhoneNumber phoneNumber() {
        return phoneNumber;
    }

    /**
     * Username username.
     *
     * @return the username
     */
    public Username username() {
        return newUser;
    }

    @Override
    public String toString() {
        return "NewUserFromsignup(" + username() + ")";
    }
}
