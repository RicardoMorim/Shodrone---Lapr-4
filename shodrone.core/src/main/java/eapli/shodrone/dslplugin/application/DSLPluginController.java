package eapli.shodrone.dslplugin.application;

import eapli.shodrone.dslplugin.domain.PluginStatus;
import eapli.shodrone.dslplugin.domain.dto.DSLPluginConfigDTO;
import eapli.shodrone.dslplugin.domain.dto.DSLPluginDTO;
import eapli.shodrone.dslplugin.domain.dto.DSLValidationResultDTO;

/**
 * Controller interface for DSL Plugin management operations.
 * Defines the contract for deploying, activating, and testing DSL plugins.
 */
public interface DSLPluginController {

    /**
     * Deploys a new DSL plugin to the system.
     *
     * @param pluginConfig the plugin configuration containing name, version, and grammar definition
     * @return the deployed plugin as DTO
     * @throws IllegalArgumentException if the plugin configuration is invalid
     */
    DSLPluginDTO deployDSLPlugin(DSLPluginConfigDTO pluginConfig);

    /**
     * Activates a deployed DSL plugin.
     *
     * @param pluginId the identifier of the plugin to activate
     * @return the activated plugin as DTO
     * @throws IllegalArgumentException if the plugin is not found
     * @throws IllegalStateException if the plugin cannot be activated
     */
    DSLPluginDTO activatePlugin(String pluginId);

    /**
     * Deactivates an active DSL plugin.
     *
     * @param pluginId the identifier of the plugin to deactivate
     * @return the deactivated plugin as DTO
     * @throws IllegalArgumentException if the plugin is not found
     * @throws IllegalStateException if the plugin cannot be deactivated
     */
    DSLPluginDTO deactivatePlugin(String pluginId);

    /**
     * Tests DSL code against the plugin's grammar.
     *
     * @param pluginId the identifier of the plugin to use for testing
     * @param dslCode the DSL code to test
     * @return validation result containing errors, warnings, and parsed data
     * @throws IllegalArgumentException if the plugin is not found or not active
     */
    DSLValidationResultDTO testDSLCode(String pluginId, String dslCode);

    /**
     * Lists all DSL plugins in the system.
     *
     * @return an iterable of all plugins as DTOs
     */
    Iterable<DSLPluginDTO> listAllPlugins();

    /**
     * Lists DSL plugins by status.
     *
     * @param status the status to filter by
     * @return an iterable of plugins with the specified status
     */
    Iterable<DSLPluginDTO> listPluginsByStatus(PluginStatus status);

    /**
     * Finds a specific DSL plugin by its identifier.
     *
     * @param pluginId the plugin identifier
     * @return the plugin as DTO if found, null otherwise
     */
    DSLPluginDTO findPluginById(String pluginId);
}