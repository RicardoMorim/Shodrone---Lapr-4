package eapli.shodrone.show.domain.dto;

import eapli.shodrone.show.domain.Show;
import eapli.shodrone.showproposal.domain.ShowProposal;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


/**
 * The type Show dto mapper.
 */
public class ShowDTOMapper {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

    /**
     * To dto show dto.
     *
     * @param show the show
     * @return the show dto
     */
// For US372 (simple info)
    public ShowDTO toDTO(Show show) {
        if (show == null) return null;
        return new ShowDTO(
                show.identity(),
                show.showDate() != null ? show.showDate().format(DATE_FORMAT) : "",
                show.showTime() != null ? show.showTime().format(TIME_FORMAT) : "",
                show.location(),
                show.duration()
        );
    }

    /**
     * To detailed dto show dto.
     *
     * @param show the show
     * @return the show dto
     */
// For US373 (detailed info)
    public ShowDTO toDetailedDTO(Show show) {
        if (show == null) return null;
        ShowProposal proposal = show.getOriginatingProposal();

        // Get all unique drone model names
        List<String> droneModels = proposal.getProposalDrones().stream()
                .map(d -> d.getDroneModel().identity())
                .distinct()
                .collect(Collectors.toList());

        // Get all figure codes (or descriptions)
        List<String> figures = proposal.getFigures().stream()
                .map(f -> f.getFigure().identity().toString())
                .collect(Collectors.toList());

        return new ShowDTO(
                show.identity(),
                show.showDate() != null ? show.showDate().format(DATE_FORMAT) : "",
                show.showTime() != null ? show.showTime().format(TIME_FORMAT) : "",
                show.location(),
                show.duration(),
                droneModels,
                figures
        );
    }

    /**
     * To dto list list.
     *
     * @param shows the shows
     * @return the list
     */
    public List<ShowDTO> toDTOList(Iterable<Show> shows) {
        List<ShowDTO> dtoList = new ArrayList<>();
        if (shows != null) {
            for (Show show : shows) {
                dtoList.add(toDTO(show));
            }
        }
        return dtoList;
    }
}