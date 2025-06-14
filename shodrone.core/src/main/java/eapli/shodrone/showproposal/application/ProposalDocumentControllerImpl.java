package eapli.shodrone.showproposal.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.GeneratedProposalDocument;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.dto.GeneratedDocumentDTO;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.showproposal.services.PlaceholderResolver;
import eapli.shodrone.showproposal.services.PlaceholderResolverImpl;
import eapli.shodrone.showproposal.services.ProposalDocumentGenerator;
import eapli.shodrone.showproposal.services.ProposalDocumentGeneratorImpl;
import eapli.shodrone.showproposaltemplate.domain.ProposalTemplate;
import eapli.shodrone.showproposaltemplate.domain.TemplateName;
import eapli.shodrone.showproposaltemplate.domain.dto.ProposalTemplateDTO;
import eapli.shodrone.showproposaltemplate.domain.dto.ProposalTemplateDTOMapper;
import eapli.shodrone.showproposaltemplate.repositories.ProposalTemplateRepository;
import eapli.shodrone.showproposaltemplate.services.TemplateValidator;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementation of ProposalDocumentController for generating proposal documents.
 */
@UseCaseController
public class ProposalDocumentControllerImpl implements ProposalDocumentController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ShowProposalRepository showProposalRepository = PersistenceContext.repositories().showProposals();
    private final ProposalTemplateRepository templateRepository = PersistenceContext.repositories().proposalTemplates();
    private final ProposalDocumentGenerator documentGenerator;
    private final ProposalTemplateDTOMapper templateMapper = new ProposalTemplateDTOMapper();

    /**
     * Constructor for ProposalDocumentControllerImpl.
     */
    public ProposalDocumentControllerImpl() {
        this.documentGenerator = new ProposalDocumentGeneratorImpl();
    }

    @Override
    public Iterable<ProposalTemplateDTO> listValidatedTemplates() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN, ShodroneRoles.CRM_MANAGER);

        List<ProposalTemplateDTO> validatedTemplates = new ArrayList<>();

        for (ProposalTemplate template : templateRepository.findAll()) {
            validatedTemplates.add(templateMapper.toDTO(template));
        }

        return validatedTemplates;
    }

    @Override
    public GeneratedDocumentDTO generateProposalDocument(Long proposalId, String templateName) {
        return generateProposalDocument(proposalId, templateName, true);
    }

    @Override
    public GeneratedDocumentDTO generateProposalDocument(Long proposalId, String templateName, boolean includePageBreaks) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN, ShodroneRoles.CRM_MANAGER);

        Preconditions.noneNull(proposalId, templateName, "Proposal ID and template name cannot be null");

        // Find the show proposal
        Optional<ShowProposal> proposalOpt = showProposalRepository.ofIdentity(proposalId);
        if (proposalOpt.isEmpty()) {
            throw new IllegalArgumentException("Show proposal not found with ID: " + proposalId);
        }

        // Find the template
        Optional<ProposalTemplate> templateOpt = templateRepository.ofIdentity(TemplateName.valueOf(templateName));
        if (templateOpt.isEmpty()) {
            throw new IllegalArgumentException("Template not found with name: " + templateName);
        }

        ShowProposal proposal = proposalOpt.get();
        ProposalTemplate template = templateOpt.get();

        // Generate the document using the aggregate method
        GeneratedProposalDocument doc = proposal.generateDocument(template, documentGenerator);
        return new GeneratedDocumentDTO(doc.getTextContent(), doc.getTemplateUsed().name(), proposalId, doc.getGeneratedAt(), "pdf");
    }

    @Override
    public GeneratedDocumentDTO previewProposalDocument(Long proposalId, String templateName) {
        // Preview is the same as generation but could be extended with different logic
        return generateProposalDocument(proposalId, templateName, false);
    }
}
