package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.shodroneusermanagement.domain.SignupRequest;
import eapli.shodrone.shodroneusermanagement.repositories.SignupRequestRepository;


/**
 * The type Jpa signup request repository.
 */
class JpaSignupRequestRepository extends JpaAutoTxRepository<SignupRequest, Username, Username>
        implements SignupRequestRepository {

    /**
     * Instantiates a new Jpa signup request repository.
     *
     * @param autoTx the auto tx
     */
    public JpaSignupRequestRepository(final TransactionalContext autoTx) {
        super(autoTx, "username");
    }

    /**
     * Instantiates a new Jpa signup request repository.
     *
     * @param puname the puname
     */
    public JpaSignupRequestRepository(final String puname) {
        super(puname, Application.settings().extendedPersistenceProperties(), "username");
    }

    @Override
    public Iterable<SignupRequest> pendingSignupRequests() {
        return match(
                "e.approvalStatus=eapli.shodrone.showProposal.domain;ApprovalStatus.PENDING");
    }
}
