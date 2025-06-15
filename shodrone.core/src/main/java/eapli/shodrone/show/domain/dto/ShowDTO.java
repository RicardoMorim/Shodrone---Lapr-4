package eapli.shodrone.show.domain.dto;

import eapli.framework.representations.dto.DTO;
import lombok.Getter;

import java.util.List;
import java.util.Objects;

/**
 * The type Show dto.
 */
@DTO
@Getter
public class ShowDTO {
    /**
     * The Id.
     */
    public final Long id;
    /**
     * The Date.
     */
    public final String date;
    /**
     * The Time.
     */
    public final String time;
    /**
     * The Location.
     */
    public final String location;
    /**
     * The Duration.
     */
    public final String duration;
    /**
     * The Drone models.
     */
    public final List<String> droneModels;
    /**
     * The Figures.
     */
    public final List<String> figures;

    /**
     * Instantiates a new Show dto.
     *
     * @param id       the id
     * @param date     the date
     * @param time     the time
     * @param location the location
     * @param duration the duration
     */
// Constructor for US372 (simple info)
    public ShowDTO(Long id, String date, String time, String location, String duration) {
        this(id, date, time, location, duration, null, null);
    }

    /**
     * Instantiates a new Show dto.
     *
     * @param id          the id
     * @param date        the date
     * @param time        the time
     * @param location    the location
     * @param duration    the duration
     * @param droneModels the drone models
     * @param figures     the figures
     */
// Constructor for US373 (detailed info)
    public ShowDTO(Long id, String date, String time, String location, String duration,
                   List<String> droneModels, List<String> figures) {
        this.id = id;
        this.date = date;
        this.time = time;
        this.location = location;
        this.duration = duration;
        this.droneModels = droneModels;
        this.figures = figures;
    }

    @Override
    public String toString() {
        return String.format("Show[id=%d, date=%s, time=%s, location=%s, duration=%s, droneModels=%s, figures=%s]",
                id, date, time, location, duration, droneModels, figures);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ShowDTO showDTO = (ShowDTO) o;
        return Objects.equals(id, showDTO.id) &&
                Objects.equals(date, showDTO.date) &&
                Objects.equals(time, showDTO.time) &&
                Objects.equals(location, showDTO.location) &&
                Objects.equals(duration, showDTO.duration) &&
                Objects.equals(droneModels, showDTO.droneModels) &&
                Objects.equals(figures, showDTO.figures);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, date, time, location, duration, droneModels, figures);
    }
}