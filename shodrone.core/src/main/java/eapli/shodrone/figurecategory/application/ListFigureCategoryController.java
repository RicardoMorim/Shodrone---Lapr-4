package eapli.shodrone.figurecategory.application;

import eapli.framework.application.UseCaseController;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;

/**
 * Use‐case controller for listing FigureCategory aggregate.
 */
@UseCaseController
public interface ListFigureCategoryController {

    /**
     * Lists all figure categories in the system, regardless of their status.
     * The DTOs will include the status information.
     *
     * @return An iterable of FigureCategoryDTOs for all categories.
     * @throws UnauthorizedException the unauthorized exception
     */
    Iterable<FigureCategoryDTO> listAllFigureCategories();

    /**
     * Lists all active figure categories.
     *
     * @return An iterable of FigureCategoryDTOs.
     */
    Iterable<FigureCategoryDTO> listAvailableFigureCategories();

}