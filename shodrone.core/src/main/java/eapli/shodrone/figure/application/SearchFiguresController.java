package eapli.shodrone.figure.application;


import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;

/**
 * The interface Search figures controller.
 */
public interface SearchFiguresController {
    /**
     * Searches for figures based on the provided category and/or keywords.
     * Search is case-insensitive and accent-insensitive.
     *
     * @param categoryQuery The category to search for (can be null or empty).
     * @param keywordsQuery A comma-separated string of keywords (can be null or empty).
     * @return An iterable of FigureDTOs matching the criteria.
     * @throws IllegalArgumentException if both categoryQuery and keywordsQuery are null or empty.
     */
    Iterable<FigureDTO> searchFigures(String categoryQuery, String keywordsQuery);

    /**
     * List available figure categories iterable.
     *
     * @return the iterable
     */
    Iterable<FigureCategoryDTO> listAvailableFigureCategories();
}