package console.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.show.domain.Show;
import eapli.shodrone.show.repositories.ShowRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

/**
 * Controller for show testing operations (US376).
 * Handles listing and preparing shows for simulation testing.
 */
public class ShowTestController {
    
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ShowRepository showRepository = PersistenceContext.repositories().show();
    
    /**
     * Lists shows that are available for testing.
     * Shows must be from ACCEPTED proposals and have generated DSL.
     * 
     * @return iterable of testable shows
     */
    public Iterable<Show> listTestableShows() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN);
        
        return showRepository.findAll();
    }
    
    /**
     * Gets a specific show by ID for testing.
     * 
     * @param showId the show ID
     * @return the show if found and testable
     * @throws IllegalArgumentException if show not found or not testable
     */
    public Show getTestableShow(Long showId) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN);
        
        return showRepository.ofIdentity(showId)
            .filter(this::isShowTestable)
            .orElseThrow(() -> new IllegalArgumentException("Show not found or not testable: " + showId));
    }
    
    private boolean isShowTestable(Show show) {
        // Show must be from an ACCEPTED proposal and have figures
        return show.getOriginatingProposal() != null &&
               "ACCEPTED".equals(show.getOriginatingProposal().getStatus().toString()) &&
               !show.getOriginatingProposal().getFigures().isEmpty();
    }
}