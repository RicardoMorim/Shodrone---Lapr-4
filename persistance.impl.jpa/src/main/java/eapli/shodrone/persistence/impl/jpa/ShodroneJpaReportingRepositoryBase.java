
package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.infrastructure.repositories.impl.jpa.JpaTransactionalContext;
import eapli.shodrone.Application;

/**
 * A base class for all reporting repositories to use the same persistence unit.
 *
 * @param <T>
 * @param <K>
 *
 * @author Paulo Gandra de Sousa
 */
/* package */ class ShodroneJpaReportingRepositoryBase extends JpaTransactionalContext {

    ShodroneJpaReportingRepositoryBase() {
        super(Application.settings().persistenceUnitName(),
                Application.settings().extendedPersistenceProperties());
    }

    ShodroneJpaReportingRepositoryBase(final String persistenceUnitName) {
        super(persistenceUnitName, Application.settings().extendedPersistenceProperties());
    }
}
