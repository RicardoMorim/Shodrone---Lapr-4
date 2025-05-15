package eapli.shodrone.showProposal.Application;

import eapli.shodrone.Application; // Assuming Application.settings() exists
import eapli.framework.util.Utility;
import eapli.shodrone.showProposal.Application.AcceptShowRequestController;
import eapli.shodrone.showProposal.Application.AcceptShowRequestControllerEventfulImpl;
import eapli.shodrone.showProposal.Application.AcceptShowRequestControllerImpl;

@Utility
public final class AcceptShowRequestFactory {
    private AcceptShowRequestFactory() {
        // ensure utility
    }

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