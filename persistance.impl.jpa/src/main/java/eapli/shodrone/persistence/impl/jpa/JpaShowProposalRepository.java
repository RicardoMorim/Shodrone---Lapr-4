package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import jakarta.persistence.TypedQuery;

/**
 * The type Jpa show proposal repository.
 */
public class JpaShowProposalRepository
        extends JpaAutoTxRepository<ShowProposal, Long, Long> // Assuming ShowProposal ID is Long
        implements ShowProposalRepository {

    /**
     * Instantiates a new Jpa show proposal repository.
     *
     * @param autoTx the auto tx
     */
    public JpaShowProposalRepository(final TransactionalContext autoTx) {
        super(autoTx, "id"); // Assuming "id" is the primary key attribute name for ShowProposal
    }

    /**
     * Instantiates a new Jpa show proposal repository.
     *
     * @param puname the puname
     */
    public JpaShowProposalRepository(final String puname) {
        super(puname, "id"); // Assuming "id" is the primary key attribute name for ShowProposal
    }

    @Override
    public boolean existsByShowRequestIdentity(Long showRequestId) {
        // This query assumes ShowProposal has a field 'showRequest' which is the ShowRequest entity,
        // and ShowRequest entity has an 'id' field as its identity.
        final TypedQuery<Long> query = entityManager().createQuery(
                "SELECT COUNT(sp) FROM ShowProposal sp WHERE sp.originatingRequest.id = :showRequestId", Long.class);
        query.setParameter("showRequestId", showRequestId);
        return query.getSingleResult() > 0;
    }


}