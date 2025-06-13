package eapli.shodrone.show.domain.dto;

import eapli.framework.representations.dto.DTO;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

@DTO
@AllArgsConstructor
@Getter
public class ShowDTO {
    public final Long id;
    public final String date;
    public final String time;
    public final String location;
    public final String duration;

    @Override
    public String toString() {
        return String.format("Show[id=%d, date=%s, time=%s, location=%s, duration=%s]", id, date, time, location, duration);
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
                Objects.equals(duration, showDTO.duration);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, date, time, location, duration);
    }
}
