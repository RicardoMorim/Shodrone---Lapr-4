package eapli.shodrone.figurecategory.domain.dto;

import eapli.shodrone.figurecategory.domain.FigureCategory;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class FigureCategoryDTOMapper {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public FigureCategoryDTO toDTO(FigureCategory domainObject) {
        if (domainObject == null) {
            return null;
        }
        return new FigureCategoryDTO(
                domainObject.identity().toString(),
                domainObject.name().toString(),
                domainObject.description() != null ? domainObject.description().toString() : "",
                domainObject.status().toString(),
                DATE_FORMAT.format(domainObject.creationDate().asCalendar().getTime()),
                DATE_FORMAT.format(domainObject.statusAlterationDate().asCalendar().getTime())
        );
    }



    /**
     * Converts an iterable of FigureCategory domain objects to a list of FigureCategoryDTOs.
     *
     * @param entities The iterable of FigureCategory domain objects.
     * @return A list of FigureCategoryDTOs.
     */
    public List<FigureCategoryDTO> toDTOList(final Iterable<FigureCategory> entities) {
        final List<FigureCategoryDTO> dtoList = new ArrayList<>();
        if (entities != null) {
            for (final FigureCategory entity : entities) {
                dtoList.add(toDTO(entity));
            }
        }
        return dtoList;
    }
}