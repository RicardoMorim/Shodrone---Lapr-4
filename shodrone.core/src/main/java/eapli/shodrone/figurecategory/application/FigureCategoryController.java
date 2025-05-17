package eapli.shodrone.figurecategory.application;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.application.exceptions.UnauthorizedException;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;

import java.util.NoSuchElementException;

public interface FigureCategoryController {
    FigureCategoryDTO addFigureCategory(String categoryCodeStr, String categoryNameStr, String categoryDescriptionStr)
            throws IntegrityViolationException, IllegalArgumentException, ConcurrencyException;

    /**
     * Lists all active figure categories.
     *
     * @return An iterable of FigureCategoryDTOs.
     */
    Iterable<FigureCategoryDTO> listAvailableFigureCategories();

    /**
     * Lists all figure categories in the system, regardless of their status.
     * The DTOs will include the status information.
     *
     * @return An iterable of FigureCategoryDTOs for all categories.
     * @throws eapli.framework.infrastructure.authz.application.exceptions.UnauthorizedException if the user is not authorized.
     * @throws // Other potential runtime exceptions related to persistence or mapping
     */
    Iterable<FigureCategoryDTO> listAllFigureCategories() throws UnauthorizedException;

}