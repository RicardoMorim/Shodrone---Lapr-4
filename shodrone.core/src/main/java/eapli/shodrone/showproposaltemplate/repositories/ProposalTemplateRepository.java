package eapli.shodrone.showproposaltemplate.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.showproposaltemplate.domain.ProposalTemplate;
import eapli.shodrone.showproposaltemplate.domain.TemplateName;

import java.util.Optional;

/**
 * The interface Proposal template repository.
 */
public interface ProposalTemplateRepository extends DomainRepository<TemplateName, ProposalTemplate> {

    /**
     * Finds a proposal template by its unique name (identity).
     * This is equivalent to ofIdentity().
     *
     * @param name The TemplateName to search for.
     * @return An Optional containing the ProposalTemplate if found, otherwise empty.
     */
    default Optional<ProposalTemplate> findByName(final TemplateName name) {
        return ofIdentity(name);
    }

}