package eapli.shodrone.dslplugin.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.dslplugin.domain.*;
import eapli.shodrone.dslplugin.domain.dto.*;
import eapli.shodrone.dslplugin.repository.DSLPluginRepository;
import eapli.shodrone.dslplugin.services.DSLAnalyzerFacade;
import eapli.shodrone.dslplugin.services.DSLAnalyzerFacadeImpl;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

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
    public DSLPluginDTO deployDSLPlugin(DSLPluginConfigDTO pluginConfig) {
        LOGGER.debug("Starting deployDSLPlugin with name: {}, version: {}",
                pluginConfig.getName(), pluginConfig.getVersion());

        // Authorization
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN);

        // Validation
        if (pluginConfig == null) {
            throw new IllegalArgumentException("Plugin configuration cannot be null");
        }

        DSLPlugin savedPlugin;
        final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();

        try {
            txCtx.beginTransaction();

            DSLPluginRepository pluginRepoInTx = PersistenceContext.repositories().dslPlugins(txCtx);

            // Check if plugin with same name already exists
            PluginName pluginName = PluginName.valueOf(pluginConfig.getName());
            if (pluginRepoInTx.existsByName(pluginName)) {
                throw new IntegrityViolationException("Plugin with name '" + pluginConfig.getName() + "' already exists");
            }

            // Create plugin entity
            PluginId pluginId = PluginId.valueOf(generatePluginId(pluginConfig.getName()));
            PluginVersion pluginVersion = PluginVersion.valueOf(pluginConfig.getVersion());
            GrammarDefinition grammarDef = GrammarDefinition.of(
                    pluginConfig.getGrammarDefinition(),
                    "ANTLR4"
            );

            DSLPlugin newPlugin = new DSLPlugin(pluginId, pluginName, pluginVersion, grammarDef);

            // Test plugin deployment by creating analyzer
            try {
                DSLAnalyzerFacade analyzer = new DSLAnalyzerFacadeImpl();
                if (!analyzer.isReady()) {
                    newPlugin.markAsFailed();
                    LOGGER.warn("Plugin deployment failed - analyzer not ready");
                }
            } catch (Exception e) {
                newPlugin.markAsFailed();
                LOGGER.warn("Plugin deployment failed during analyzer creation: {}", e.getMessage());
            }

            savedPlugin = pluginRepoInTx.save(newPlugin);
            txCtx.commit();

            LOGGER.debug("Plugin deployed successfully with ID: {}", savedPlugin.identity());

        } catch (final IntegrityViolationException | ConcurrencyException e) {
            LOGGER.error("Persistence error while deploying plugin: {}", e.getMessage(), e);
            if (txCtx.isActive()) {
                txCtx.rollback();
            }
            throw e;
        } catch (final Exception e) {
            LOGGER.error("Unexpected error while deploying plugin: {}", e.getMessage(), e);
            if (txCtx.isActive()) {
                txCtx.rollback();
            }
            throw new RuntimeException("Failed to deploy plugin", e);
        }

        return dtoMapper.toDTO(savedPlugin);
    }

    @Override
    public DSLPluginDTO activatePlugin(String pluginId) {
        LOGGER.debug("Activating plugin with ID: {}", pluginId);

        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN);

        DSLPlugin updatedPlugin;
        final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();

        try {
            txCtx.beginTransaction();

            DSLPluginRepository pluginRepoInTx = PersistenceContext.repositories().dslPlugins(txCtx);

            PluginId id = PluginId.valueOf(pluginId);
            DSLPlugin plugin = pluginRepoInTx.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Plugin with ID '" + pluginId + "' not found"));

            plugin.activate();
            updatedPlugin = pluginRepoInTx.save(plugin);

            txCtx.commit();
            LOGGER.debug("Plugin activated successfully: {}", pluginId);

        } catch (final Exception e) {
            LOGGER.error("Error activating plugin: {}", e.getMessage(), e);
            if (txCtx.isActive()) {
                txCtx.rollback();
            }
            throw e;
        }

        return dtoMapper.toDTO(updatedPlugin);
    }

    @Override
    public DSLPluginDTO deactivatePlugin(String pluginId) {
        LOGGER.debug("Deactivating plugin with ID: {}", pluginId);

        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN);

        DSLPlugin updatedPlugin;
        final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();

        try {
            txCtx.beginTransaction();

            DSLPluginRepository pluginRepoInTx = PersistenceContext.repositories().dslPlugins(txCtx);

            PluginId id = PluginId.valueOf(pluginId);
            DSLPlugin plugin = pluginRepoInTx.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Plugin with ID '" + pluginId + "' not found"));

            plugin.deactivate();
            updatedPlugin = pluginRepoInTx.save(plugin);

            txCtx.commit();
            LOGGER.debug("Plugin deactivated successfully: {}", pluginId);

        } catch (final Exception e) {
            LOGGER.error("Error deactivating plugin: {}", e.getMessage(), e);
            if (txCtx.isActive()) {
                txCtx.rollback();
            }
            throw e;
        }

        return dtoMapper.toDTO(updatedPlugin);
    }

    @Override
    public DSLValidationResultDTO testDSLCode(String pluginId, String dslCode) {
        LOGGER.debug("Testing DSL code with plugin: {}", pluginId);

        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN, ShodroneRoles.SHOW_DESIGNER);

        final DSLPluginRepository pluginRepo = PersistenceContext.repositories().dslPlugins();

        PluginId id = PluginId.valueOf(pluginId);
        DSLPlugin plugin = pluginRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Plugin with ID '" + pluginId + "' not found"));

        if (!plugin.isActive()) {
            throw new IllegalStateException("Plugin '" + pluginId + "' is not active");
        }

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

    @Override
    public Iterable<DSLPluginDTO> listAllPlugins() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN, ShodroneRoles.SHOW_DESIGNER);

        final DSLPluginRepository pluginRepo = PersistenceContext.repositories().dslPlugins();
        return dtoMapper.toDTOList(pluginRepo.findAll());
    }

    @Override
    public Iterable<DSLPluginDTO> listPluginsByStatus(PluginStatus status) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN, ShodroneRoles.SHOW_DESIGNER);

        final DSLPluginRepository pluginRepo = PersistenceContext.repositories().dslPlugins();
        return dtoMapper.toDTOList(pluginRepo.findByStatus(status));
    }

    @Override
    public DSLPluginDTO findPluginById(String pluginId) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.DRONE_TECH, ShodroneRoles.ADMIN, ShodroneRoles.SHOW_DESIGNER);

        final DSLPluginRepository pluginRepo = PersistenceContext.repositories().dslPlugins();

        PluginId id = PluginId.valueOf(pluginId);
        Optional<DSLPlugin> plugin = pluginRepo.findById(id);

        return plugin.map(dtoMapper::toDTO).orElse(null);
    }

    private String generatePluginId(String pluginName) {
        // Simple ID generation based on plugin name and timestamp
        String sanitized = pluginName.replaceAll("[^a-zA-Z0-9]", "").toUpperCase();
        long timestamp = System.currentTimeMillis() % 10000; // Last 4 digits
        return String.format("DSL-%s-%d", sanitized, timestamp);
    }
}