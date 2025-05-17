package eapli.shodrone.shodroneusermanagement.domain.events;

import eapli.framework.domain.events.DomainEvent;
import eapli.framework.domain.events.DomainEventBase;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.shodrone.shodroneusermanagement.domain.MecanographicNumber;
import eapli.shodrone.usermanagement.domain.PhoneNumber;

/**
 * @author Paulo Gandra de Sousa
 *
 */
public class NewUserRegisteredFromSignupEvent extends DomainEventBase implements DomainEvent {

    private static final long serialVersionUID = 1L;

    private final PhoneNumber phoneNumber;
    private final Username newUser;

    public NewUserRegisteredFromSignupEvent(final PhoneNumber phoneNumber,
            final Username newUser) {
        this.phoneNumber = phoneNumber;
        this.newUser = newUser;
    }

    public PhoneNumber phoneNumber() {
        return phoneNumber;
    }

    public Username username() {
        return newUser;
    }

    @Override
    public String toString() {
        return "NewUserFromsignup(" + username() + ")";
    }
}
