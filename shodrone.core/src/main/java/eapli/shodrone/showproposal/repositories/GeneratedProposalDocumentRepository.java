package eapli.shodrone.showproposal.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.showproposal.domain.GeneratedProposalDocument;

import java.util.Optional;

public interface GeneratedProposalDocumentRepository extends DomainRepository<Long, GeneratedProposalDocument> {

    Iterable<GeneratedProposalDocument> findByShowProposalId(Long showProposalId);

    boolean existsByShowProposalId(Long showProposalId);

    /**
     * Finds the latest generated document for a proposal.
     */
    Optional<GeneratedProposalDocument> findLatestByProposalId(Long proposalId);
}