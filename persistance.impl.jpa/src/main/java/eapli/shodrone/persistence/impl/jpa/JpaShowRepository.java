package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.show.domain.Show;
import eapli.shodrone.show.repositories.ShowRepository;
import jakarta.persistence.TypedQuery;

/**
 * The type Jpa show repository.
 */
public class JpaShowRepository extends JpaAutoTxRepository<Show, Long, Long> implements ShowRepository {

    /**
     * Creates a new JpaShowProposalRepository using the provided transactional context.
     *
     * @param autoTx The transactional context.
     */
    public JpaShowRepository(final TransactionalContext autoTx) {
        super(autoTx, "id");
    }

    /**
     * Creates a new JpaShowProposalRepository using the persistence unit defined in settings.
     *
     * @param puname The name of the persistence unit.
     */
    public JpaShowRepository(final String puname) {
        super(puname, Application.settings().extendedPersistenceProperties(), "id");
    }

    @Override
    public Show save(Show entity) {
        return super.save(entity);
    }

    @Override
    public Iterable<Show> findByCustomerVat(VATNumber customerVat) {
        final TypedQuery<Show> query = entityManager().createQuery(
                "SELECT sp FROM Show sp WHERE sp.originatingProposal.customerVat = :customerVat ORDER BY sp.originatingProposal.creationDate.creationDateTime DESC",
                Show.class);
        query.setParameter("customerVat", customerVat);
        return query.getResultList();
    }
}
