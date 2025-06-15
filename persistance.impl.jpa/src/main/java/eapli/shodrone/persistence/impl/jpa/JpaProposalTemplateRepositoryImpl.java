package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.showproposaltemplate.domain.ProposalTemplate;
import eapli.shodrone.showproposaltemplate.domain.TemplateName;
import eapli.shodrone.showproposaltemplate.repositories.ProposalTemplateRepository;

import java.util.Optional;

/**
 * The type Jpa proposal template repository.
 */
class JpaProposalTemplateRepositoryImpl
        extends JpaAutoTxRepository<ProposalTemplate, TemplateName, TemplateName>
        implements ProposalTemplateRepository {

    /**
     * Instantiates a new Jpa proposal template repository with a transactional context.
     *
     * @param autoTx the transactional context
     */
    public JpaProposalTemplateRepositoryImpl(final TransactionalContext autoTx) {
        super(autoTx, "id"); // "id" is the field name of TemplateName in ProposalTemplate
    }

    /**
     * Instantiates a new Jpa proposal template repository with the persistence unit name.
     *
     * @param puname the persistence unit name
     */
    public JpaProposalTemplateRepositoryImpl(final String puname) {
        super(puname, Application.settings().extendedPersistenceProperties(), "id");
    }

    @Override
    public Optional<ProposalTemplate> findByName(TemplateName name) {
        // The default implementation in the interface (ofIdentity) is sufficient
        // as JpaAutoTxRepository handles findById which maps to ofIdentity.
        return ProposalTemplateRepository.super.findByName(name);
    }
}