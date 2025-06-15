package eapli.shodrone.show.application;

import eapli.shodrone.show.domain.Show;
import eapli.shodrone.show.domain.dto.ShowDTO;
import eapli.shodrone.show.domain.dto.ShowDTOMapper;
import eapli.shodrone.show.repositories.ShowRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;

import java.util.Optional;

public class GetShowInformationController {

    private final ShowRepository showRepository;
    private final ShowDTOMapper mapper = new ShowDTOMapper();

    public GetShowInformationController() {
        this.showRepository = PersistenceContext.repositories().show();
    }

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