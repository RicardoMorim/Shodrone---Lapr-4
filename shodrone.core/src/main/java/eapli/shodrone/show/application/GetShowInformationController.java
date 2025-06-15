package eapli.shodrone.show.application;

import eapli.shodrone.show.domain.Show;
import eapli.shodrone.show.domain.dto.ShowDTO;
import eapli.shodrone.show.domain.dto.ShowDTOMapper;
import eapli.shodrone.show.repositories.ShowRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;

import java.util.Optional;

/**
 * The type Get show information controller.
 */
public class GetShowInformationController {

    private final ShowRepository showRepository;
    private final ShowDTOMapper mapper = new ShowDTOMapper();

    /**
     * Instantiates a new Get show information controller.
     */
    public GetShowInformationController() {
        this.showRepository = PersistenceContext.repositories().show();
    }

    /**
     * Gets show information.
     *
     * @param showIdOrName the show id or name
     * @return the show information
     */
    public ShowDTO getShowInformation(String showIdOrName) {
        if (showIdOrName == null || showIdOrName.isBlank()) return null;

        Optional<Show> showOpt = Optional.empty();

        // Try to parse as ID
        try {
            Long id = Long.parseLong(showIdOrName);
            showOpt = showRepository.ofIdentity(id);
        } catch (NumberFormatException ignored) {
            // Only ID lookup supported; return empty if not a valid number
            showOpt = Optional.empty();
        }

        return showOpt.map(mapper::toDetailedDTO).orElse(null);
    }
}