package eapli.shodrone.figurecategory.application;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.application.exceptions.UnauthorizedException;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;

import java.util.NoSuchElementException;

/**
 * The interface Figure category controller.
 */
public interface AddFigureCategoryController {
    /**
     * Add figure category figure category dto.
     *
     * @param categoryCodeStr        the category code str
     * @param categoryNameStr        the category name str
     * @param categoryDescriptionStr the category description str
     * @return the figure category dto
     * @throws IntegrityViolationException the integrity violation exception
     * @throws IllegalArgumentException    the illegal argument exception
     * @throws ConcurrencyException        the concurrency exception
     */
    FigureCategoryDTO addFigureCategory(String categoryCodeStr, String categoryNameStr, String categoryDescriptionStr)
            throws IntegrityViolationException, IllegalArgumentException, ConcurrencyException;


}