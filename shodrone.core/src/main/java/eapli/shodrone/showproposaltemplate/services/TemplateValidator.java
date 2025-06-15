package eapli.shodrone.showproposaltemplate.services;


import eapli.framework.domain.services.DomainService;
import eapli.shodrone.showproposaltemplate.domain.TemplateContent;
import eapli.shodrone.showproposaltemplate.domain.ValidationResult;

/**
 * The interface Template validator.
 */
@DomainService
public interface TemplateValidator {
    /**
     * Validates the syntax of the given template content.
     *
     * @param templateContent The content to validate.
     * @return A ValidationResult indicating success or failure with error messages.
     */
    ValidationResult validate(TemplateContent templateContent);
}