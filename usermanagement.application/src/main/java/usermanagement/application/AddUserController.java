package usermanagement.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.events.DomainEvent;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.pubsub.EventPublisher;
import eapli.framework.time.util.CurrentTimeCalendars;
import backoffice.infraestructure.authz.BackofficeRoles;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import usermanagement.domain.model.events.NewUserRegisteredEvent;


import java.util.Calendar;
import java.util.Set;

@Component
@UseCaseController
public class AddUserController {
    @Autowired
    private UserManagementService userSvc;

    @Autowired
    private EventPublisher dispatcher;

    @Autowired
    private AuthorizationService authorizationService;

    public Role[] getRoleTypes() {
        return BackofficeRoles.nonUserValues();
    }

    @Transactional
    public SystemUser addUser(final String username, final String password, final String firstName,
                              final String lastName, final String email, final Set<Role> roles, final Calendar createdOn) {
        authorizationService.ensureAuthenticatedUserHasAnyOf(BackofficeRoles.CRM_COLLABORATOR, BackofficeRoles.ADMIN);

        final var newUser = userSvc.registerNewUser(username, password, firstName, lastName, email, roles,
                createdOn);

        final DomainEvent event = new NewUserRegisteredEvent(newUser.username(), newUser.name(), newUser.email(),
                newUser.roleTypes());
        dispatcher.publish(event);

        return newUser;
    }

    @Transactional
    public SystemUser addUser(final String username, final String password, final String firstName,
                              final String lastName, final String email, final Set<Role> roles) {
        return userSvc.registerNewUser(username, password, firstName, lastName, email, roles,
                CurrentTimeCalendars.now());
    }

}
