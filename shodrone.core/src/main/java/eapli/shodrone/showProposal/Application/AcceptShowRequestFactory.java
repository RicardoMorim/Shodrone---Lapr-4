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
        // decide whether to use transactional or eventful based on app settings
        if (Application.settings().useEventfulControllers()) {
            // For eventful, dependencies are typically injected or resolved internally
            // For now, direct instantiation as dependencies are simple.
            return new AcceptShowRequestControllerEventfulImpl();
        } else {
            return new AcceptShowRequestControllerImpl();
        }
    }
}