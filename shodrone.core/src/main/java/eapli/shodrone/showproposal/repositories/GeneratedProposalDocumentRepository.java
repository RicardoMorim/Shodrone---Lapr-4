package eapli.shodrone.showproposal.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.showproposal.domain.GeneratedProposalDocument;

import java.util.Optional;

/**
 * The interface Generated proposal document repository.
 */
public interface GeneratedProposalDocumentRepository extends DomainRepository<Long, GeneratedProposalDocument> {

    /**
     * Find by show proposal id iterable.
     *
     * @param showProposalId the show proposal id
     * @return the iterable
     */
    Iterable<GeneratedProposalDocument> findByShowProposalId(Long showProposalId);

    /**
     * Exists by show proposal id boolean.
     *
     * @param showProposalId the show proposal id
     * @return the boolean
     */
    boolean existsByShowProposalId(Long showProposalId);

    /**
     * Finds the latest generated document for a proposal.
     *
     * @param proposalId the proposal id
     * @return the optional
     */
    Optional<GeneratedProposalDocument> findLatestByProposalId(Long proposalId);
}