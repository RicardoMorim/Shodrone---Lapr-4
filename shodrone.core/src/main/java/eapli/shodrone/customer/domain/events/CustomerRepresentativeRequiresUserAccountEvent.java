package eapli.shodrone.customer.domain.events;

import eapli.framework.domain.events.DomainEvent;
import eapli.framework.domain.events.DomainEventBase;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.shodrone.customer.domain.RepresentativeEmail;
import eapli.shodrone.customer.domain.RepresentativeName;
import lombok.Getter;

import java.util.Set;

/**
 * Domain Event published when a new Customer Representative is added
 * via the Customer aggregate, indicating a SystemUser account needs to be created.
 */
@Getter
public class CustomerRepresentativeRequiresUserAccountEvent extends DomainEventBase implements DomainEvent {

    private final Username username;
    private final String password;
    private final RepresentativeName name;
    private final RepresentativeEmail email;
    private final Set<Role> roles;

    /**
     * Constructor for the event.
     *
     * @param username Desired username for the system account.
     * @param password Password for the system account (consider security implications).
     * @param name     Name of the representative.
     * @param email    Email of the representative.
     * @param roles    Roles to assign to the new user.
     */
    public CustomerRepresentativeRequiresUserAccountEvent(
            final Username username, final String password, final RepresentativeName name,
            final RepresentativeEmail email, final Set<Role> roles) {
        super(); // Or pass relevant aggregate ID if needed
        this.username = username;
        this.password = password;
        this.name = name;
        this.email = email;
        this.roles = roles;
    }

    /**
     * Username username.
     *
     * @return the username
     */
    public Username username() {
        return username;
    }

    /**
     * Password string.
     *
     * @return the string
     */
    public String password() {
        return password;
    }

    /**
     * Name representative name.
     *
     * @return the representative name
     */
    public RepresentativeName name() {
        return name;
    }

    /**
     * Email representative email.
     *
     * @return the representative email
     */
    public RepresentativeEmail email() {
        return email;
    }

    /**
     * Roles set.
     *
     * @return the set
     */
    public Set<Role> roles() {
        return roles;
    }
}