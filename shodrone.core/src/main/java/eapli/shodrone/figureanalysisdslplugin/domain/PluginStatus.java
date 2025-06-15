package eapli.shodrone.figureanalysisdslplugin.domain;

/**
 * The enum Plugin status.
 */
public enum PluginStatus {
    /**
     * Deployed plugin status.
     */
    DEPLOYED,   // Plugin has been deployed but not yet activated
    /**
     * Active plugin status.
     */
    ACTIVE,     // Plugin is active and ready to use
    /**
     * Inactive plugin status.
     */
    INACTIVE,   // Plugin has been deactivated
    /**
     * The Failed.
     */
    FAILED      // Plugin deployment or activation failed
}