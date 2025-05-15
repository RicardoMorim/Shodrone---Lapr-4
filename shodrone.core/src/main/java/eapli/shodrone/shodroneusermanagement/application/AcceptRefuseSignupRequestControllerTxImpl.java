package eapli.shodrone.shodroneusermanagement.application;

import java.util.HashSet;
import java.util.Set;


import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUserBuilder;
import eapli.shodrone.shodroneusermanagement.domain.SignupRequest;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.shodroneusermanagement.repositories.SignupRequestRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.PhoneNumber;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

/**
 * The transactional controller for the use case "accept/refuse a signup
 * request".
 * <p>
 * Following the guideline that a controller should only change one Aggregate,
 * we shouldn't be changing all these entities here, but should instead use
 * asynchronous events. However, in this case we will take advantage of
 * TransactionalContext
 *
 */
@UseCaseController
public class AcceptRefuseSignupRequestControllerTxImpl implements AcceptRefuseSignupRequestController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userService = AuthzRegistry.userService();

    private final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
    private final ShodroneUserRepository shodroneUserRepository = PersistenceContext.repositories()
            .shodroneUsers(txCtx);
    private final SignupRequestRepository signupRequestsRepository = PersistenceContext.repositories()
            .signupRequests(txCtx);

    @Override
    public SignupRequest acceptSignupRequest(SignupRequest theSignupRequest) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        if (theSignupRequest == null) {
            throw new IllegalArgumentException("Signup request cannot be null.");
        }
        if (theSignupRequest.isAccepted() || theSignupRequest.isRefused()) {
            throw new IllegalStateException("Signup request has already been processed.");
        }

        txCtx.beginTransaction();

        final SystemUser newUser = createSystemUserForShodroneUser(theSignupRequest);
        final PhoneNumber phoneNumber = theSignupRequest.phoneNumber();

        createShodroneUser(newUser, phoneNumber);
        theSignupRequest = acceptTheSignupRequest(theSignupRequest);

        txCtx.commit();

        return theSignupRequest;
    }

    private SignupRequest acceptTheSignupRequest(final SignupRequest theSignupRequest) {
        theSignupRequest.accept();
        return signupRequestsRepository.save(theSignupRequest);
    }

    private void createShodroneUser(final SystemUser newUser, final PhoneNumber phoneNumber) {
        final ShodroneUserBuilder shodroneUserBuilder = new ShodroneUserBuilder();
        shodroneUserBuilder.withSystemUser(newUser)
                .withPhoneNumber(phoneNumber);
        shodroneUserRepository.save(shodroneUserBuilder.build());
    }

    private SystemUser createSystemUserForShodroneUser(final SignupRequest theSignupRequest) {
        final Set<Role> roles = new HashSet<>();
        roles.add(ShodroneRoles.Customer);

        Username systemUserUsername = Username.valueOf(theSignupRequest.username().toString());

        return userService.registerUser(systemUserUsername, theSignupRequest.password(),
                theSignupRequest.name(), theSignupRequest.email(), roles);
    }

    @Override
    public SignupRequest refuseSignupRequest(SignupRequest theSignupRequest) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        if (theSignupRequest == null) {
            throw new IllegalArgumentException();
        }

        // explicitly begin a transaction
        txCtx.beginTransaction();

        theSignupRequest.refuse();
        theSignupRequest = signupRequestsRepository.save(theSignupRequest);

        // explicitly commit the transaction
        txCtx.commit();

        return theSignupRequest;
    }


    @Override
    public Iterable<SignupRequest> listPendingSignupRequests() {
        return signupRequestsRepository.pendingSignupRequests();
    }
}
