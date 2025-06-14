package eapli.shodrone.showproposal.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.showproposal.domain.GeneratedProposalDocument;

public interface GeneratedProposalDocumentRepository extends DomainRepository<Long, GeneratedProposalDocument> {

    Iterable<GeneratedProposalDocument> findByShowProposalId(Long showProposalId);

    boolean existsByShowProposalId(Long showProposalId);
}