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
                entity.description(),
                entity.type(),
                entity.isActive(),
                entity.isPublic(),
                entity.keywords(),
                entity.category(),
                entity.dslCode(),
                entity.dslVersion(),
                entity.designer(),
                entity.exclusiveCustomer(),
                entity.status()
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