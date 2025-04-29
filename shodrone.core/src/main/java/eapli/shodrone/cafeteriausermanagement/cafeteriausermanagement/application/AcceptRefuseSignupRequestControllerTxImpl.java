package eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.application;

import java.util.HashSet;
import java.util.Set;


import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.domain.ShodroneUserBuilder;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.domain.SignupRequest;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.cafeteriausermanagement.cafeteriausermanagement.repositories.SignupRequestRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

/**
 * The transactional controller for the use case "accept/refuse a signup
 * request".
 * <p>
 * Following the guideline that a controller should only change one Aggregate,
 * we shouldn't be changing all these entities here, but should instead use
 * asynchronous events. However in this case we will take advantage of
 * TransactionalContext
 *
 * @author AJS on 08/04/2016.
 */
@UseCaseController
public class AcceptRefuseSignupRequestControllerTxImpl implements AcceptRefuseSignupRequestController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userService = AuthzRegistry.userService();

    private final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
    private final ShodroneUserRepository cafeteriaUserRepository = PersistenceContext.repositories()
            .shodroneUsers(txCtx);
    private final SignupRequestRepository signupRequestsRepository = PersistenceContext.repositories()
            .signupRequests(txCtx);

    /*
     * (non-Javadoc)
     *
     * @see eapli.ecafeteria.cafeteriausermanagement.application.
     * AcceptRefuseSignupRequestController#acceptSignupRequest(eapli.ecafeteria.
     * cafeteriausermanagement.domain.SignupRequest)
     */
    @Override
    public SignupRequest acceptSignupRequest(SignupRequest theSignupRequest) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        if (theSignupRequest == null) {
            throw new IllegalArgumentException();
        }

        // explicitly begin a transaction
        txCtx.beginTransaction();

        final SystemUser newUser = createSystemUserForCafeteriaUser(theSignupRequest);
        createCafeteriaUser(theSignupRequest, newUser);
        theSignupRequest = acceptTheSignupRequest(theSignupRequest);

        // explicitly commit the transaction
        txCtx.commit();

        return theSignupRequest;
    }

    private SignupRequest acceptTheSignupRequest(final SignupRequest theSignupRequest) {
        theSignupRequest.accept();
        return signupRequestsRepository.save(theSignupRequest);
    }

    private void createCafeteriaUser(final SignupRequest theSignupRequest, final SystemUser newUser) {
        final var shodroneUserBuilder = new ShodroneUserBuilder();
        shodroneUserBuilder.withMecanographicNumber(theSignupRequest.mecanographicNumber()).withSystemUser(newUser);
        cafeteriaUserRepository.save(shodroneUserBuilder.build());
    }

    //
    // add system user
    //
    private SystemUser createSystemUserForCafeteriaUser(final SignupRequest theSignupRequest) {
        final Set<Role> roles = new HashSet<>();
        roles.add(ShodroneRoles.Customer);
        return userService.registerUser(theSignupRequest.username(), theSignupRequest.password(),
                theSignupRequest.name(), theSignupRequest.email(), roles);
    }

    /*
     * (non-Javadoc)
     *
     * @see eapli.ecafeteria.cafeteriausermanagement.application.
     * AcceptRefuseSignupRequestController#refuseSignupRequest(eapli.ecafeteria.
     * cafeteriausermanagement.domain.SignupRequest)
     */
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

    /*
     * (non-Javadoc)
     *
     * @see eapli.ecafeteria.cafeteriausermanagement.application.
     * AcceptRefuseSignupRequestController#listPendingSignupRequests()
     */
    @Override
    public Iterable<SignupRequest> listPendingSignupRequests() {
        return signupRequestsRepository.pendingSignupRequests();
    }
}
