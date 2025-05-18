package eapli.shodrone.figure.domain.DTO;

import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figurecategory.domain.FigureCategory;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTOMapper;

import java.util.ArrayList;
import java.util.List;

/**
 * The type Figure dto mapper.
 */
public class FigureDTOMapper  {

    private final FigureCategoryDTOMapper categoryMapper = new FigureCategoryDTOMapper();

    /**
     * To dto figure dto.
     *
     * @param entity the entity
     * @return the figure dto
     */
    public FigureDTO toDTO(final Figure entity) {
        if (entity == null) {
            return null; // Or throw an IllegalArgumentException, depending on desired behavior
        }

        FigureCategory figureCategoryEntity = entity.figureCategory();
        FigureCategoryDTO categoryDetailsDTO = null;
        if (figureCategoryEntity != null) {
            categoryDetailsDTO = categoryMapper.toDTO(figureCategoryEntity);
        }

        return new FigureDTO(
                entity.identity(),
                entity.description(),
                entity.type(),
                entity.isActive(),
                entity.isPublic(),
                entity.keywords(),
                categoryDetailsDTO,
                entity.dslCode(),
                entity.dslVersion(),
                entity.designer(),
                entity.exclusiveCustomer(),
                entity.status()
        );
    }

    /**
     * To dto list list.
     *
     * @param entities the entities
     * @return the list
     */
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