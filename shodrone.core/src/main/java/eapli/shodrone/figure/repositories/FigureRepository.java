package eapli.shodrone.figure.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figure.domain.FigureCode;

import java.util.List;

/**
 * Repository interface for {@link Figure} entities.
 */
public interface FigureRepository extends DomainRepository<FigureCode, Figure> {

    /**
     * Finds all figures that are currently active and are not exclusive to any customer (i.e., public).
     *
     * @return an iterable collection of active public figures.
     */
    Iterable<Figure> findActivePublicFigures();

    Iterable<Figure> findActiveFiguresByCustomerVat(VATNumber customerVat);

    Iterable<Figure> findByCriteria(String normalizedCategory, List<String> normalizedKeywords);

    List<String> findAllDistinctNormalizedCategories();
}