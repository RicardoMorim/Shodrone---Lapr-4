package eapli.shodrone.figurecategory.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;

import java.util.NoSuchElementException;

/**
 * The interface Change status figure category controller.
 */
@UseCaseController
public interface ChangeStatusFigureCategoryController {
    /**
     * List all figure categories iterable.
     *
     * @return the iterable
     */
    Iterable<FigureCategoryDTO> listAllFigureCategories();

    /**
     * Activate figure category figure category dto.
     *
     * @param categoryCodeStr the category code str
     * @return the figure category dto
     * @throws IllegalArgumentException the illegal argument exception
     * @throws NoSuchElementException   the no such element exception
     * @throws IllegalStateException    the illegal state exception
     * @throws ConcurrencyException     the concurrency exception
     */
    FigureCategoryDTO activateFigureCategory(String categoryCodeStr)
            throws IllegalArgumentException, NoSuchElementException, IllegalStateException, ConcurrencyException;

    /**
     * Deactivate figure category figure category dto.
     *
     * @param categoryCodeStr the category code str
     * @return the figure category dto
     * @throws IllegalArgumentException the illegal argument exception
     * @throws NoSuchElementException   the no such element exception
     * @throws IllegalStateException    the illegal state exception
     * @throws ConcurrencyException     the concurrency exception
     */
    FigureCategoryDTO deactivateFigureCategory(String categoryCodeStr)
            throws IllegalArgumentException, NoSuchElementException, IllegalStateException, ConcurrencyException;
}