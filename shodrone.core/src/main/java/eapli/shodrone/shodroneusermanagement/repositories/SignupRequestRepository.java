package eapli.shodrone.shodroneusermanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.shodrone.shodroneusermanagement.domain.SignupRequest;

/**
 * The interface Signup request repository.
 *
 * @author Jorge Santos ajs@isep.ipp.pt 02/04/2016
 */
public interface SignupRequestRepository
        extends DomainRepository<Username, SignupRequest> {

    /**
     * Pending signup requests iterable.
     *
     * @return the iterable
     */
    Iterable<SignupRequest> pendingSignupRequests();
}
