package eapli.shodrone.dronelanguagedslplugin.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.dronelanguagedslplugin.domain.*;
import eapli.shodrone.dronelanguagedslplugin.domain.dto.*;
import eapli.shodrone.dronelanguagedslplugin.services.DroneDSLAnalyzerFacade;
import eapli.shodrone.dronelanguagedslplugin.services.DroneDSLAnalyzerFacadeImpl;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of Drone DSL Plugin Controller following the established patterns.
 * Handles drone script validation, testing, and analysis operations.
 * Supports both DroneOne and DroneTwo versions with version-specific validation.
 */
@UseCaseController
public class DroneDSLPluginControllerImpl implements DroneDSLPluginController {

    private static final Logger LOGGER = LoggerFactory.getLogger(DroneDSLPluginControllerImpl.class);

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final DroneDTOMapper dtoMapper = new DroneDTOMapper();

    @Override
    public DroneValidationResultDTO testDroneDSLCode(String dslCode) {
        // Ensure user has proper authorization
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN, ShodroneRoles.SHOW_DESIGNER);

        if (dslCode == null || dslCode.trim().isEmpty()) {
            throw new IllegalArgumentException("DSL code cannot be null or empty");
        }

        try {
            LOGGER.debug("Starting drone DSL validation for code length: {}", dslCode.length());
              DroneDSLAnalyzerFacade analyzer = new DroneDSLAnalyzerFacadeImpl();
            DroneValidationResult result = analyzer.validateSyntax(dslCode);

            LOGGER.debug("Drone DSL validation completed. Valid: {}, Errors: {}, Warnings: {}, Type: {}", 
                    result.isValid(), 
                    result.getErrors().size(), 
                    result.getWarnings().size(),
                    result.getParsedScript() != null ? result.getParsedScript().getDroneType() : "UNKNOWN");

            return dtoMapper.toValidationResultDTO(result);

        } catch (IllegalArgumentException e) {
            LOGGER.warn("Invalid drone DSL code provided: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            LOGGER.error("Error during drone DSL code testing: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to test drone DSL code", e);
        }
    }
}
