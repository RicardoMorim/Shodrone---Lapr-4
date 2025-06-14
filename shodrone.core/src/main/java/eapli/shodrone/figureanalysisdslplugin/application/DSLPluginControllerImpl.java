package eapli.shodrone.figureanalysisdslplugin.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.figureanalysisdslplugin.domain.*;
import eapli.shodrone.figureanalysisdslplugin.domain.dto.*;
import eapli.shodrone.figureanalysisdslplugin.services.DSLAnalyzerFacade;
import eapli.shodrone.figureanalysisdslplugin.services.DSLAnalyzerFacadeImpl;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of DSL Plugin Controller following the established patterns.
 * Handles plugin deployment, activation, deactivation, and testing operations.
 */
@UseCaseController
public class DSLPluginControllerImpl implements DSLPluginController {

    private static final Logger LOGGER = LoggerFactory.getLogger(DSLPluginControllerImpl.class);

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final DSLPluginDTOMapper dtoMapper = new DSLPluginDTOMapper();


    @Override
    public DSLValidationResultDTO testDSLCode(String dslCode) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN, ShodroneRoles.SHOW_DESIGNER);

        try {
            DSLAnalyzerFacade analyzer = new DSLAnalyzerFacadeImpl();
            DSLValidationResult result = analyzer.validateSyntax(dslCode);

            LOGGER.debug("DSL validation completed. Valid: {}, Errors: {}, Warnings: {}",
                    result.isValid(), result.getErrors().size(), result.getWarnings().size());

            return dtoMapper.toValidationResultDTO(result);

        } catch (Exception e) {
            LOGGER.error("Error during DSL code testing: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to test DSL code", e);
        }
    }
}