package eapli.shodrone.figurecategory.application;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;

public interface FigureCategoryController {
    FigureCategoryDTO addFigureCategory(String categoryCodeStr, String categoryNameStr, String categoryDescriptionStr)
            throws IntegrityViolationException, IllegalArgumentException, ConcurrencyException;

    /**
     * Lists all active figure categories.
     *
     * @return An iterable of FigureCategoryDTOs.
     */
    Iterable<FigureCategoryDTO> listAvailableFigureCategories();
}