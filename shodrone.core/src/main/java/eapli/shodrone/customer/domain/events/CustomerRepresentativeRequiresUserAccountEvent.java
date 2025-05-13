package eapli.shodrone.customer.domain.events;

import eapli.framework.domain.events.DomainEvent;
import eapli.framework.domain.events.DomainEventBase;
import eapli.framework.infrastructure.authz.domain.model.Password;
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
    private final String password; // Store hashed or raw depending on UserManagementService needs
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
        this.password = password; // Be careful with storing raw passwords, even temporarily
        this.name = name;
        this.email = email;
        this.roles = roles;
    }

    public Username username() {
        return username;
    }

    public String password() {
        return password;
    }

    public RepresentativeName name() {
        return name;
    }

    public RepresentativeEmail email() {
        return email;
    }

    public Set<Role> roles() {
        return roles;
    }
}