package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.figure.domain.FigureStatus;
import eapli.shodrone.figure.repositories.FigureLibrary;
import jakarta.persistence.TypedQuery;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * JPA implementation of the FigureLibrary.
 */
class JpaFigureLibrary
        extends JpaAutoTxRepository<Figure, FigureCode, FigureCode>
        implements FigureLibrary {

    /**
     * Instantiates a new Jpa figure library.
     *
     * @param autoTx the auto tx
     */
    public JpaFigureLibrary(final TransactionalContext autoTx) {
        super(autoTx, "code"); // "code" is the field name in FigureCode used for matching
    }

    /**
     * Instantiates a new Jpa figure library.
     *
     * @param persistenceUnitName the persistence unit name
     */
    public JpaFigureLibrary(final String persistenceUnitName) {
        super(persistenceUnitName, Application.settings().extendedPersistenceProperties(), "code");
    }

    /**
     * Finds all figures that are currently active and are not exclusive to any customer (i.e., public).
     *
     * @return an iterable collection of active public figures.
     */
    @Override
    public Iterable<Figure> findActivePublicFigures() {
        final TypedQuery<Figure> query = entityManager().createQuery(
                "SELECT f FROM Figure f WHERE f.status = :statusValue AND f.exclusiveCustomer IS NULL",
                Figure.class);
        query.setParameter("statusValue", FigureStatus.ACTIVE); // Compare with the ENUM value
        return query.getResultList();
    }

    @Override
    public Iterable<Figure> findActiveFiguresByCustomerVat(VATNumber customerVat) {
        final TypedQuery<Figure> query = entityManager().createQuery(
                "SELECT f FROM Figure f WHERE f.status = :statusValue AND f.exclusiveCustomer.id = :customerVatParam",
                Figure.class);
        query.setParameter("statusValue", FigureStatus.ACTIVE);
        query.setParameter("customerVatParam", customerVat);
        return query.getResultList();
    }



    @Override
    public Iterable<Figure> findByCriteria(String normalizedCategory, List<String> normalizedKeywords) {
        final StringBuilder jpql = new StringBuilder("SELECT f FROM Figure f WHERE 1=1");
        final Map<String, Object> params = new HashMap<>();

        boolean hasCategory = normalizedCategory != null && !normalizedCategory.trim().isEmpty();
        boolean hasKeywords = normalizedKeywords != null && !normalizedKeywords.isEmpty();

        if (hasCategory) {
            jpql.append(" AND f.searchableCategory = :category");
            params.put("category", normalizedCategory);
        }

        if (hasKeywords) {
            for (int i = 0; i < normalizedKeywords.size(); i++) {
                String keywordParamName = "keyword" + i;
                jpql.append(" AND f.searchableKeywordsAsText LIKE :").append(keywordParamName);
                params.put(keywordParamName, "%" + normalizedKeywords.get(i) + "%");
            }
        }

        jpql.append(" AND f.status = :statusActive");
        params.put("statusActive", FigureStatus.ACTIVE);

        final TypedQuery<Figure> query = entityManager().createQuery(jpql.toString(), Figure.class);
        params.forEach(query::setParameter);

        return query.getResultList();
    }

    @Override
    public List<String> findAllDistinctNormalizedCategories() {
        final TypedQuery<String> query = entityManager().createQuery(
                "SELECT DISTINCT f.searchableCategory FROM Figure f WHERE f.searchableCategory IS NOT NULL AND f.searchableCategory <> '' ORDER BY f.searchableCategory ASC",
                String.class);
        return query.getResultList();
    }

    @Override
    public Optional<Figure> findByCode(FigureCode code) {
        return this.findById(code);
    }

    @Override
    public Iterable<Figure> findAllActive() {
        final TypedQuery<Figure> query = entityManager().createQuery(
                "SELECT f FROM Figure f WHERE f.status = :status ORDER BY f.code.code ASC", Figure.class); // Added ORDER BY for consistent listing
        query.setParameter("status", FigureStatus.ACTIVE);
        return query.getResultList();
    }
}