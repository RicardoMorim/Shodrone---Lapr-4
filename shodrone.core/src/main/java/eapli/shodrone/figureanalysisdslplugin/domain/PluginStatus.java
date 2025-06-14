package eapli.shodrone.figureanalysisdslplugin.domain;

public enum PluginStatus {
    DEPLOYED,   // Plugin has been deployed but not yet activated
    ACTIVE,     // Plugin is active and ready to use
    INACTIVE,   // Plugin has been deactivated
    FAILED      // Plugin deployment or activation failed
}