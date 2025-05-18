package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.figurecategory.domain.CategoryCode;
import eapli.shodrone.figurecategory.domain.CategoryName;
import eapli.shodrone.figurecategory.domain.FigureCategory;
import eapli.shodrone.figurecategory.repositories.FigureCategoryRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * The type Jpa figure category repository.
 */
public class JpaFigureCategoryRepository
        extends JpaAutoTxRepository<FigureCategory, CategoryCode, CategoryCode>
        implements FigureCategoryRepository {

    /**
     * Instantiates a new Jpa figure category repository.
     *
     * @param autoTx the auto tx
     */
    public JpaFigureCategoryRepository(TransactionalContext autoTx) {
        super(autoTx, "code");
    }

    /**
     * Instantiates a new Jpa figure category repository.
     *
     * @param puname the puname
     */
    public JpaFigureCategoryRepository(final String puname) {
        super(puname, Application.settings().extendedPersistenceProperties(), "code");
    }


    @Override
    public Optional<FigureCategory> findByName(CategoryName name) {
        final Map<String, Object> params = new HashMap<>();
        params.put("nameValue", name.value().toLowerCase()); // Normalize for case-insensitive query
        // Assuming Ca\tegoryName.value() returns the string name.
        // The query compares the lowercased input with the lowercased stored name.
        return matchOne("e.name.name = LOWER(:nameValue)", params);
        // Or if CategoryName stores the raw string in 'name' field and its equals is case-insensitive:
        // return matchOne("LOWER(e.name.name) = :nameValue", params);
        // Or, if CategoryName itself is 'name' in FigureCategory:
        // return matchOne("LOWER(e.name.name) = LOWER(:nameParam)", "nameParam", name.value());
    }

    @Override
    public Optional<FigureCategory> findByCode(CategoryCode code) {
        return findById(code);
    }

    @Override
    public Iterable<FigureCategory> findAllActive() {
        return match("e.status = eapli.shodrone.figurecategory.domain.CategoryStatus.ACTIVE");
    }
}