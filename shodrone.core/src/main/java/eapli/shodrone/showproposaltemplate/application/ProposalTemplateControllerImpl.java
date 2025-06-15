package eapli.shodrone.showproposaltemplate.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.showproposaltemplate.domain.dto.ProposalTemplateDTO;
import eapli.shodrone.showproposaltemplate.services.ProposalTemplateManagementService;
import eapli.shodrone.showproposaltemplate.services.ProposalTemplateManagementServiceImpl;
import eapli.shodrone.showproposaltemplate.services.TemplateFileService;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * The type Proposal template controller.
 */
@UseCaseController
public class ProposalTemplateControllerImpl implements ProposalTemplateController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ProposalTemplateControllerImpl.class);

    private final ProposalTemplateManagementService templateService;
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final TemplateFileService fileService = new TemplateFileService();

    /**
     * Instantiates a new Proposal template controller.
     *
     * @param templateService the template service
     */
    public ProposalTemplateControllerImpl(ProposalTemplateManagementService templateService) {
        this.templateService = templateService;
    }

    /**
     * Instantiates a new Proposal template controller.
     */
    public ProposalTemplateControllerImpl() {
        this.templateService = new ProposalTemplateManagementServiceImpl();
    }

    @Override
    public ProposalTemplateDTO registerProposalTemplate(ProposalTemplateDTO dto)
            throws IllegalArgumentException, IllegalStateException, IntegrityViolationException, ConcurrencyException {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);
        LOGGER.info("Attempting to register proposal template: {}", dto.getName());
        try {
            ProposalTemplateDTO registeredDto = templateService.registerTemplate(dto);
            LOGGER.info("Successfully registered proposal template: {}", registeredDto.getName());
            return registeredDto;
        } catch (IllegalArgumentException | IllegalStateException e) {
            LOGGER.warn("Validation or business rule violation while registering template {}: {}", dto.getName(), e.getMessage());
            throw e;
        } catch (IntegrityViolationException | ConcurrencyException e) {
            LOGGER.error("Persistence error while registering template {}: {}", dto.getName(), e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            LOGGER.error("Unexpected error while registering template {}: {}", dto.getName(), e.getMessage(), e);
            throw new RuntimeException("An unexpected error occurred during template registration.", e);
        }
    }

    @Override
    public List<ProposalTemplateDTO> listProposalTemplates() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.CRM_COLLABORATOR);
        LOGGER.info("Listing all proposal templates.");
        return templateService.listTemplates();
    }

    @Override
    public Optional<ProposalTemplateDTO> getProposalTemplateDetails(String templateName) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.CRM_COLLABORATOR);
        LOGGER.info("Fetching details for proposal template: {}", templateName);
        return templateService.getTemplateDetails(templateName);
    }

    @Override
    public ProposalTemplateDTO updateProposalTemplate(String templateName, ProposalTemplateDTO dto)
            throws IllegalArgumentException, IntegrityViolationException, ConcurrencyException {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER);
        LOGGER.info("Attempting to update proposal template: {}", templateName);
        try {
            ProposalTemplateDTO updatedDto = templateService.updateTemplate(templateName, dto);
            LOGGER.info("Successfully updated proposal template: {}", updatedDto.getName());
            return updatedDto;
        } catch (IllegalArgumentException e) {
            LOGGER.warn("Validation or business rule violation while updating template {}: {}", templateName, e.getMessage());
            throw e;
        } catch (IntegrityViolationException | ConcurrencyException e) {
            LOGGER.error("Persistence error while updating template {}: {}", templateName, e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            LOGGER.error("Unexpected error while updating template {}: {}", templateName, e.getMessage(), e);
            throw new RuntimeException("An unexpected error occurred during template update.", e);
        }
    }

    @Override
    public List<String> listAvailableTemplateFiles() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);
        return fileService.listAvailableTemplateFilenames();
    }

    @Override
    public String readTemplateFile(String filePath) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);
        try {
            return fileService.readTemplateFile(filePath);
        } catch (IOException e) {
            throw new IllegalArgumentException("Failed to read template file: " + e.getMessage(), e);
        }
    }
}