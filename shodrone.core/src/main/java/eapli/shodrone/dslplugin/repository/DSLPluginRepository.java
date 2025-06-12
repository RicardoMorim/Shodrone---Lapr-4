package eapli.shodrone.dslplugin.repository;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.dslplugin.domain.DSLPlugin;
import eapli.shodrone.dslplugin.domain.PluginId;
import eapli.shodrone.dslplugin.domain.PluginName;
import eapli.shodrone.dslplugin.domain.PluginStatus;

import java.util.Optional;

/**
 * Repository interface for DSL Plugin domain entities.
 * Follows the established repository pattern in the workspace.
 */
public interface DSLPluginRepository extends DomainRepository<PluginId, DSLPlugin> {

    /**
     * Finds a DSL plugin by its unique identifier.
     *
     * @param id the plugin identifier
     * @return an optional containing the plugin if found, empty otherwise
     */
    Optional<DSLPlugin> findById(PluginId id);

    /**
     * Finds a DSL plugin by its name.
     *
     * @param name the plugin name
     * @return an optional containing the plugin if found, empty otherwise
     */
    Optional<DSLPlugin> findByName(PluginName name);

    /**
     * Finds all DSL plugins with a specific status.
     *
     * @param status the plugin status to filter by
     * @return an iterable of plugins with the specified status
     */
    Iterable<DSLPlugin> findByStatus(PluginStatus status);

    /**
     * Finds all active DSL plugins.
     *
     * @return an iterable of active plugins
     */
    Iterable<DSLPlugin> findActivePlugins();

    /**
     * Checks if a plugin with the given name already exists.
     *
     * @param name the plugin name to check
     * @return true if a plugin with the name exists, false otherwise
     */
    boolean existsByName(PluginName name);

    /**
     * Saves a DSL plugin entity.
     *
     * @param entity the plugin to save
     * @return the saved plugin entity
     */
    @Override
    DSLPlugin save(DSLPlugin entity);

    /**
     * Finds all DSL plugins.
     *
     * @return an iterable of all plugins
     */
    @Override
    Iterable<DSLPlugin> findAll();
}