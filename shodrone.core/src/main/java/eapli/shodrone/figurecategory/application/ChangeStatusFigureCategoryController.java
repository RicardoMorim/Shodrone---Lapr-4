package eapli.shodrone.figurecategory.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;

import java.util.NoSuchElementException;

@UseCaseController
public interface ChangeStatusFigureCategoryController {
    Iterable<FigureCategoryDTO> listAllFigureCategories();

    FigureCategoryDTO activateFigureCategory(String categoryCodeStr)
            throws IllegalArgumentException, NoSuchElementException, IllegalStateException, ConcurrencyException;

    FigureCategoryDTO deactivateFigureCategory(String categoryCodeStr)
            throws IllegalArgumentException, NoSuchElementException, IllegalStateException, ConcurrencyException;
}