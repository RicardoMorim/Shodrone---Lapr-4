package eapli.shodrone.figurecategory.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;

/**
 * Use‐case controller for editing an existing FigureCategory aggregate.
 */
@UseCaseController
public interface EditFigureCategoryController {

    /**
     * List all existing categories (to populate selection UI).
     *
     * @return iterable of current FigureCategoryDTOs
     */
    Iterable<FigureCategoryDTO> listAllFigureCategories();

    /**
     * Edit an existing FigureCategory.
     *
     * @param categoryCodeStr   the unique code of the category to edit
     * @param newNameStr        the new name (non‐empty, must be unique)
     * @param newDescriptionStr the new figureDescription (may be empty)
     * @return the updated FigureCategoryDTO
     * @throws IllegalArgumentException    if inputs are invalid or category not found
     * @throws IntegrityViolationException if newName duplicates another category
     * @throws ConcurrencyException        if a concurrent update conflict occurs
     */
    FigureCategoryDTO editFigureCategory(String categoryCodeStr,
                                         String newNameStr,
                                         String newDescriptionStr)
            throws IllegalArgumentException,
            IntegrityViolationException,
            ConcurrencyException;
}