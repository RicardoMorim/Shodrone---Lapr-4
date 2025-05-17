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
    /**
     * Activates an existing figure category.
     * The category must currently be INACTIVE.
     *
     * @param categoryCodeStr The unique code of the figure category to activate (as a String).
     * @return The FigureCategoryDTO of the updated category.
     * @throws eapli.framework.infrastructure.authz.application.exceptions.UnauthorizedException if the user is not authorized.
     * @throws IllegalArgumentException if the categoryCodeStr is null, empty, or malformed for CategoryCode VO.
     * @throws NoSuchElementException if no figure category with the given code exists.
     * @throws IllegalStateException if the figure category is already ACTIVE.
     * @throws ConcurrencyException if there's a data concurrency issue during the update.
     */
    FigureCategoryDTO activateFigureCategory(String categoryCodeStr)
            throws IllegalArgumentException, NoSuchElementException, IllegalStateException, ConcurrencyException;

    /**
     * Deactivates an existing figure category.
     * The category must currently be ACTIVE.
     * Inactivated categories cannot be used when creating new figures.
     *
     * @param categoryCodeStr The unique code of the figure category to deactivate (as a String).
     * @return The FigureCategoryDTO of the updated category.
     * @throws eapli.framework.infrastructure.authz.application.exceptions.UnauthorizedException if the user is not authorized.
     * @throws IllegalArgumentException if the categoryCodeStr is null, empty, or malformed for CategoryCode VO.
     * @throws NoSuchElementException if no figure category with the given code exists.
     * @throws IllegalStateException if the figure category is already INACTIVE.
     * @throws ConcurrencyException if there's a data concurrency issue during the update.
     */
    FigureCategoryDTO deactivateFigureCategory(String categoryCodeStr)
            throws IllegalArgumentException, NoSuchElementException, IllegalStateException, ConcurrencyException;

}