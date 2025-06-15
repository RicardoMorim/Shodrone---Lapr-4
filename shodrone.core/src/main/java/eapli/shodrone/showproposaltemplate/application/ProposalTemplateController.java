package eapli.shodrone.showproposaltemplate.application;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.shodrone.showproposaltemplate.domain.dto.ProposalTemplateDTO;

import java.util.List;
import java.util.Optional;

/**
 * The interface Proposal template controller.
 */
public interface ProposalTemplateController {

    /**
     * Registers a new proposal template.
     *
     * @param dto The DTO containing the template data.
     * @return The DTO of the registered template.
     * @throws IllegalArgumentException    if the DTO is invalid or validation fails.
     * @throws IllegalStateException       if a template with the same name already exists.
     * @throws IntegrityViolationException if a persistence integrity issue occurs.
     * @throws ConcurrencyException        if a data concurrency issue occurs.
     */
    ProposalTemplateDTO registerProposalTemplate(ProposalTemplateDTO dto)
            throws IllegalArgumentException, IllegalStateException, IntegrityViolationException, ConcurrencyException;

    /**
     * Lists all registered proposal templates.
     *
     * @return A list of DTOs representing the proposal templates.
     */
    List<ProposalTemplateDTO> listProposalTemplates();

    /**
     * Retrieves the details of a specific proposal template.
     *
     * @param templateName The name of the template to retrieve.
     * @return An Optional containing the template DTO if found, otherwise empty.
     */
    Optional<ProposalTemplateDTO> getProposalTemplateDetails(String templateName);

    /**
     * Updates an existing proposal template.
     *
     * @param templateName The name of the template to update.
     * @param dto          The DTO containing the updated data.
     * @return The DTO of the updated template.
     * @throws IllegalArgumentException    if the DTO is invalid, template not found, or validation fails.
     * @throws IntegrityViolationException if a persistence integrity issue occurs.
     * @throws ConcurrencyException        if a data concurrency issue occurs.
     */
    ProposalTemplateDTO updateProposalTemplate(String templateName, ProposalTemplateDTO dto)
            throws IllegalArgumentException, IntegrityViolationException, ConcurrencyException;

    /**
     * List available template files list.
     *
     * @return the list
     */
    List<String> listAvailableTemplateFiles();

    /**
     * Read template file string.
     *
     * @param filePath the file path
     * @return the string
     */
    String readTemplateFile(String filePath);
}