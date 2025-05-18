package eapli.shodrone.figurecategory.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.figurecategory.domain.CategoryCode;
import eapli.shodrone.figurecategory.domain.CategoryName;
import eapli.shodrone.figurecategory.domain.FigureCategory;

import java.util.Optional;

/**
 * The interface Figure category repository.
 */
public interface FigureCategoryRepository extends DomainRepository<CategoryCode, FigureCategory> {
    /**
     * Finds a figure category by its unique name (case-insensitive).
     *
     * @param name The name of the category.
     * @return An Optional containing the FigureCategory if found, otherwise empty.
     */
    Optional<FigureCategory> findByName(CategoryName name);

    /**
     * Finds a figure category by its code.
     *
     * @param code the category code
     * @return an Optional containing the FigureCategory if found, otherwise empty
     */
    Optional<FigureCategory> findByCode(CategoryCode code);

    /**
     * Find all active iterable.
     *
     * @return the iterable
     */
    Iterable<FigureCategory> findAllActive();



}