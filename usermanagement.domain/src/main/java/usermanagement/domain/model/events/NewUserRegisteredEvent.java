package usermanagement.domain.model.events;

import eapli.framework.domain.events.DomainEventBase;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.authz.domain.model.Name;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.Username;

import java.util.Collection;

public class NewUserRegisteredEvent extends DomainEventBase {
    private static final long serialVersionUID = 1L;

    private final Username username;
    private final Name name;
    private final EmailAddress email;
    private final Collection<Role> roleTypes;

    public NewUserRegisteredEvent(final Username username, final Name name,
                                  final EmailAddress email,
                                  final Collection<Role> roleTypes) {
        this.username = username;
        this.name = name;
        this.email = email;
        this.roleTypes = roleTypes;
    }

    @Override
    public String toString() {
        return "NewUser(" + username + ")";
    }
}
