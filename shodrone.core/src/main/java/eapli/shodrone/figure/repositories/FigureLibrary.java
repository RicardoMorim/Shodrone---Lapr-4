package eapli.shodrone.figure.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figure.domain.FigureCode;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for {@link Figure} entities.
 */
public interface FigureLibrary extends DomainRepository<FigureCode, Figure> {

    /**
     * Finds all figures that are currently active and are not exclusive to any customer (i.e., public).
     *
     * @return an iterable collection of active public figures.
     */
    Iterable<Figure> findActivePublicFigures();

    /**
     * Find active figures by customer vat iterable.
     *
     * @param customerVat the customer vat
     * @return the iterable
     */
    Iterable<Figure> findActiveFiguresByCustomerVat(VATNumber customerVat);

    /**
     * Find by criteria iterable.
     *
     * @param normalizedCategory the normalized category
     * @param normalizedKeywords the normalized keywords
     * @return the iterable
     */
    Iterable<Figure> findByCriteria(String normalizedCategory, List<String> normalizedKeywords);

    /**
     * Find all distinct normalized categories list.
     *
     * @return the list
     */
    List<String> findAllDistinctNormalizedCategories();

    /**
     * Finds a figure by its unique code.
     *
     * @param code The FigureCode to search for.
     * @return An Optional containing the Figure if found, otherwise empty.
     */
    Optional<Figure> findByCode(FigureCode code);

    /**
     * Finds all figures that are currently in an ACTIVE status.
     *
     * @return An iterable of active figures.
     */
    Iterable<Figure> findAllActive();
}