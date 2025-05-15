package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.figure.repositories.FigureRepository;
import jakarta.persistence.TypedQuery;

/**
 * JPA implementation of the FigureRepository.
 */
class JpaFigureRepository
        extends JpaAutoTxRepository<Figure, FigureCode, FigureCode>
        implements FigureRepository {

    public JpaFigureRepository(final TransactionalContext autoTx) {
        super(autoTx, "code"); // "code" is the field name in FigureCode used for matching
    }

    public JpaFigureRepository(final String persistenceUnitName) {
        super(persistenceUnitName, Application.settings().extendedPersistenceProperties(), "code");
    }

    /**
     * Finds all figures that are currently active and are not exclusive to any customer (i.e., public).
     *
     * @return an iterable collection of active public figures.
     */
    @Override
    public Iterable<Figure> findActivePublicFigures() {
        // JPQL query:
        // "SELECT f FROM Figure f WHERE f.isActive = true AND f.exclusiveForCustomer IS NULL"
        // Ensure 'isActive' and 'exclusiveForCustomer' match the field names in your Figure entity.
        final TypedQuery<Figure> query = entityManager().createQuery(
                "SELECT f FROM Figure f WHERE f.isActive = :activeStatus AND f.exclusiveForCustomer IS NULL",
                Figure.class);
        query.setParameter("activeStatus", true);
        return query.getResultList();
    }

    @Override
    public Iterable<Figure> findActiveFiguresByCustomerVat(VATNumber customerVat) {
        // Assumes Customer entity has a 'vatNumber' field that is of type VATNumber or can be compared.
        // If Customer's ID is VATNumber and the field is named 'vatNumber':
        final TypedQuery<Figure> query = entityManager().createQuery(
                "SELECT f FROM Figure f WHERE f.isActive = :activeStatus AND f.exclusiveForCustomer.vatNumber = :customerVat",
                Figure.class);
        query.setParameter("activeStatus", true);
        query.setParameter("customerVat", customerVat);
        return query.getResultList();
    }
}