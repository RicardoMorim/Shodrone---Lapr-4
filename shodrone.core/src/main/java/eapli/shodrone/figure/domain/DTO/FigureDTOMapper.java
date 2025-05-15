package eapli.shodrone.figure.domain.DTO;

import eapli.shodrone.figure.domain.Figure;

import java.util.ArrayList;
import java.util.List;

public class FigureDTOMapper  {

    public FigureDTO toDTO(final Figure entity) {
        if (entity == null) {
            return null; // Or throw an IllegalArgumentException, depending on desired behavior
        }
        return new FigureDTO(
                entity.identity(),
                entity.getDescription(),
                entity.getType(),
                entity.isActive(),
                entity.isPublic()
        );
    }

    public List<FigureDTO> toDTOList(final Iterable<Figure> entities) {
        final List<FigureDTO> dtoList = new ArrayList<>();
        if (entities != null) {
            for (final Figure entity : entities) {
                dtoList.add(toDTO(entity));
            }
        }
        return dtoList;
    }

}