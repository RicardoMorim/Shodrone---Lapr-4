
package eapli.shodrone.shodroneusermanagement.application;


import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.pubsub.impl.inprocess.service.InProcessPubSub;
import eapli.framework.util.Utility;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;

import eapli.shodrone.Application;

/**
 * A simple factory to obtain the desired implementation of the
 * {@link AcceptRefuseSignupRequestController}.
 *
 * @author Paulo Gandra de Sousa 16/05/2019
 */
@Utility
public final class AcceptRefuseSignupFactory {
    private AcceptRefuseSignupFactory() {
        // ensure utility
    }

    public static AcceptRefuseSignupRequestController build() {
        if (Application.settings().useEventfulControllers()) {
            return new AcceptRefuseSignupRequestControllerEventfulImpl(
                    PersistenceContext.repositories().signupRequests(), AuthzRegistry.authorizationService(),
                    InProcessPubSub.publisher());
        } else {
            return new AcceptRefuseSignupRequestControllerTxImpl();
        }
    }
}
