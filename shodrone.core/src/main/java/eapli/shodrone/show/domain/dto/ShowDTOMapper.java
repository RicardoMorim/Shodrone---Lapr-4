package eapli.shodrone.show.domain.dto;

import eapli.shodrone.show.domain.Show;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ShowDTOMapper {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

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
