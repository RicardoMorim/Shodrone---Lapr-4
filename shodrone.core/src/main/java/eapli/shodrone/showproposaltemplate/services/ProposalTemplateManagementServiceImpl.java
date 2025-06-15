package eapli.shodrone.showproposaltemplate.services;

import eapli.framework.application.ApplicationService;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposaltemplate.domain.ProposalTemplate;
import eapli.shodrone.showproposaltemplate.domain.TemplateContent;
import eapli.shodrone.showproposaltemplate.domain.TemplateName;
import eapli.shodrone.showproposaltemplate.domain.ValidationResult;
import eapli.shodrone.showproposaltemplate.domain.dto.ProposalTemplateDTO;
import eapli.shodrone.showproposaltemplate.domain.dto.ProposalTemplateDTOMapper;
import eapli.shodrone.showproposaltemplate.domain.factory.ProposalTemplateFactory;
import eapli.shodrone.showproposaltemplate.repositories.ProposalTemplateRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;


/**
 * The type Proposal template management service.
 */
@ApplicationService
public class ProposalTemplateManagementServiceImpl implements ProposalTemplateManagementService {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
    private final ProposalTemplateRepository proposalTemplateRepository = PersistenceContext.repositories().proposalTemplates(txCtx);
    private final TemplateValidator templateValidator = new AntlrTemplateValidatorImpl();
    private final ProposalTemplateFactory proposalTemplateFactory = new ProposalTemplateFactory();
    private final ProposalTemplateDTOMapper dtoMapper = new ProposalTemplateDTOMapper();


    @Override
    public ProposalTemplateDTO registerTemplate(ProposalTemplateDTO dto) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);

        if (dto == null || dto.getName() == null || dto.getName().isBlank() ||
                dto.getContent() == null || dto.getContent().isBlank() ||
                dto.getDescription() == null || dto.getDescription().isBlank() ||
                dto.getLanguage() == null || dto.getLanguage().isBlank() ||
                dto.getType() == null || dto.getType().isBlank()) {
            throw new IllegalArgumentException("Proposal template DTO contains null or blank fields.");
        }

        TemplateName templateName = TemplateName.valueOf(dto.getName());
        if (proposalTemplateRepository.findByName(templateName).isPresent()) {
            throw new IllegalStateException("A proposal template with the name '" + dto.getName() + "' already exists.");
        }

        txCtx.beginTransaction();

        try {
            ProposalTemplate newTemplate = proposalTemplateFactory.createProposalTemplate(dto, templateValidator);

            ProposalTemplate savedTemplate = proposalTemplateRepository.save(newTemplate);
            txCtx.commit();
            return dtoMapper.toDTO(savedTemplate);
        } catch (IllegalArgumentException e) { // Catch validation exceptions from domain or factory
            txCtx.rollback();
            throw new IllegalArgumentException("Failed to register template: " + e.getMessage(), e);
        } catch (Exception e) { // Catch other persistence or unexpected errors
            txCtx.rollback();
            throw new RuntimeException("An unexpected error occurred while registering the template.", e);
        }
    }

    @Override
    public List<ProposalTemplateDTO> listTemplates() {
         authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        Iterable<ProposalTemplate> templates = proposalTemplateRepository.findAll();
        return StreamSupport.stream(templates.spliterator(), false)
                .map(dtoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ProposalTemplateDTO> getTemplateDetails(String templateNameString) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        TemplateName templateName = TemplateName.valueOf(templateNameString);
        return proposalTemplateRepository.findByName(templateName).map(dtoMapper::toDTO);
    }

    @Override
    public ProposalTemplateDTO updateTemplate(String templateNameString, ProposalTemplateDTO dto) {
         authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        Preconditions.nonNull(dto);
        TemplateName templateName = TemplateName.valueOf(templateNameString);

        txCtx.beginTransaction();
        try {
            ProposalTemplate template = proposalTemplateRepository.findByName(templateName)
                    .orElseThrow(() -> new IllegalArgumentException("Proposal template not found: " + templateNameString));

            // Update details
            template.updateDetails(dto.getDescription(), dto.getLanguage(), dto.getType());

            // Update content with re-validation
            if (dto.getContent() != null && !dto.getContent().equals(template.content().content())) {
                TemplateContent newContent = TemplateContent.valueOf(dto.getContent());
                ValidationResult validationResult = template.updateContent(newContent, templateValidator);
                if (!validationResult.isValid()) {
                    throw new IllegalArgumentException("Updated template content is invalid: " + String.join(", ", validationResult.errorMessages()));
                }
            }

            ProposalTemplate updatedTemplate = proposalTemplateRepository.save(template);
            txCtx.commit();
            return dtoMapper.toDTO(updatedTemplate);

        } catch (IllegalArgumentException e) {
            txCtx.rollback();
            throw e; // Re-throw to be handled by UI/controller
        } catch (Exception e) {
            txCtx.rollback();
            throw new RuntimeException("An unexpected error occurred while updating the template.", e);
        }
    }

}