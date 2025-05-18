package eapli.shodrone.showProposal.Application;

import eapli.framework.util.Utility;
import eapli.shodrone.Application;

/**
 * The type Accept show request factory.
 */
@Utility
public final class AcceptShowRequestFactory {
    private AcceptShowRequestFactory() {
        // ensure utility
    }

    /**
     * Build accept show request controller.
     *
     * @return the accept show request controller
     */
    public static AcceptShowRequestController build() {

        if (Application.settings().useEventfulControllers()) {

            return new AcceptShowRequestControllerEventfulImpl();
        } else {
            return new AcceptShowRequestControllerImpl();
        }
    }
}