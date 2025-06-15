package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.showproposal.domain.GeneratedProposalDocument;
import eapli.shodrone.showproposal.repositories.GeneratedProposalDocumentRepository;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

/**
 * JPA implementation of the GeneratedProposalDocumentRepository.
 */
class JpaGeneratedProposalDocumentRepository
        extends JpaAutoTxRepository<GeneratedProposalDocument, Long, Long>
        implements GeneratedProposalDocumentRepository {

    /**
     * Instantiates a new Jpa generated proposal document repository.
     *
     * @param autoTx the auto tx
     */
    public JpaGeneratedProposalDocumentRepository(final TransactionalContext autoTx) {
        super(autoTx, "id"); // "id" is the primary key field name in GeneratedProposalDocument
    }

    /**
     * Instantiates a new Jpa generated proposal document repository.
     *
     * @param puname the puname
     */
    public JpaGeneratedProposalDocumentRepository(final String puname) {
        super(puname, Application.settings().extendedPersistenceProperties(), "id");
    }

    @Override
    public Iterable<GeneratedProposalDocument> findByShowProposalId(Long showProposalId) {
        final TypedQuery<GeneratedProposalDocument> query = entityManager().createQuery(
                "SELECT gpd FROM GeneratedProposalDocument gpd WHERE gpd.showProposal.id = :showProposalId " +
                        "ORDER BY gpd.generatedAt DESC", GeneratedProposalDocument.class);
        query.setParameter("showProposalId", showProposalId);
        return query.getResultList();
    }

    @Override
    public boolean existsByShowProposalId(Long showProposalId) {
        final TypedQuery<Long> query = entityManager().createQuery(
                "SELECT COUNT(gpd) FROM GeneratedProposalDocument gpd WHERE gpd.showProposal.id = :showProposalId", Long.class);
        query.setParameter("showProposalId", showProposalId);
        return query.getSingleResult() > 0;
    }


    @Override
    public Optional<GeneratedProposalDocument> findLatestByProposalId(Long proposalId) {
        final TypedQuery<GeneratedProposalDocument> query = entityManager().createQuery(
                "SELECT doc FROM GeneratedProposalDocument doc " +
                        "WHERE doc.showProposal.id = :proposalId " +
                        "ORDER BY doc.generatedAt DESC",
                GeneratedProposalDocument.class);
        query.setParameter("proposalId", proposalId);
        query.setMaxResults(1);

        List<GeneratedProposalDocument> results = query.getResultList();
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }
}