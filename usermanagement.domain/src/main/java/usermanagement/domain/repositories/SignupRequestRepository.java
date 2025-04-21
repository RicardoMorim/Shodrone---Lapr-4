package usermanagement.domain.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.framework.infrastructure.authz.domain.model.Username;
import usermanagement.domain.model.SignupRequest;


public interface SignupRequestRepository extends DomainRepository<Username, SignupRequest> {

    /**
     * returns the pending signup requests
     *
     * @return the pending signup requests
     */
    Iterable<SignupRequest> pendingSignupRequests();
}
