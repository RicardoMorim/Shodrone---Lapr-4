package eapli.shodrone.showproposaltemplate.domain.factory;

import eapli.framework.validations.Preconditions;
import eapli.shodrone.showproposaltemplate.domain.ProposalTemplate;
import eapli.shodrone.showproposaltemplate.domain.TemplateContent;
import eapli.shodrone.showproposaltemplate.domain.TemplateName;
import eapli.shodrone.showproposaltemplate.domain.ValidationResult;
import eapli.shodrone.showproposaltemplate.domain.dto.ProposalTemplateDTO;
import eapli.shodrone.showproposaltemplate.services.TemplateContentPreprocessor;
import eapli.shodrone.showproposaltemplate.services.TemplateFileService;
import eapli.shodrone.showproposaltemplate.services.TemplateValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * The type Proposal template factory.
 */
public class ProposalTemplateFactory {

    private static final Logger LOGGER = LoggerFactory.getLogger(ProposalTemplateFactory.class);
    private final TemplateContentPreprocessor preprocessor = new TemplateContentPreprocessor();
    private final TemplateFileService fileService = new TemplateFileService();

    /**
     * Creates a new ProposalTemplate from the provided DTO after validation.
     *
     * @param dto       The DTO containing template data
     * @param validator The validator to use for content validation
     * @return A new ProposalTemplate instance
     * @throws IllegalArgumentException if the DTO data is invalid
     * @throws IllegalStateException    if the template content fails validation
     */
    public ProposalTemplate createProposalTemplate(ProposalTemplateDTO dto, TemplateValidator validator) {
        Preconditions.noneNull(dto, validator);

        LOGGER.debug("Creating proposal template from DTO: {}", dto.getName());

        try {
            // Create value objects
            TemplateName name = TemplateName.valueOf(dto.getName());

            // Preprocess content before creating TemplateContent
            String processedContent = preprocessor.preprocess(dto.getContent());
            TemplateContent content = TemplateContent.valueOf(processedContent);

            // Validate content (the template class will validate it again during construction)
            ValidationResult validationResult = validator.validate(content);
            if (!validationResult.isValid()) {
                String errorMessage = "Initial template content is invalid: " +
                        String.join("; ", validationResult.errorMessages());
                LOGGER.warn("Template validation failed: {}", errorMessage);
                throw new IllegalStateException("Failed to register template: " + errorMessage);
            }

            // Create template
            ProposalTemplate template = new ProposalTemplate(name,  dto.getDescription(), content,
                    dto.getLanguage(), dto.getType(), validator);

            LOGGER.debug("Successfully created proposal template: {}", dto.getName());
            return template;

        } catch (IllegalArgumentException e) {
            LOGGER.error("Invalid data provided for template creation: {}", e.getMessage());
            throw new IllegalArgumentException("Failed to create template: " + e.getMessage(), e);
        }
    }

    /**
     * Creates a ProposalTemplate from a file.
     *
     * @param filePath    Path to the template file
     * @param name        Template name
     * @param description Template description
     * @param language    Template language
     * @param type        Template type
     * @param validator   The validator to use
     * @return A new ProposalTemplate instance
     * @throws IllegalArgumentException if file cannot be read or data is invalid
     */
    public ProposalTemplate createProposalTemplateFromFile(String filePath, String name,
                                                           String description, String language, String type, TemplateValidator validator) {

        try {
            String content = fileService.readTemplateFile(filePath);
            ProposalTemplateDTO dto = new ProposalTemplateDTO(name, description, content, language, type);
            return createProposalTemplate(dto, validator);
        } catch (Exception e) {
            LOGGER.error("Failed to create template from file: {}", filePath, e);
            throw new IllegalArgumentException("Failed to create template from file: " + e.getMessage(), e);
        }
    }
}