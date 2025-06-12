package eapli.shodrone.dslplugin.domain.dto;

import eapli.shodrone.dslplugin.domain.PluginStatus;

/**
 * Data Transfer Object for DSL Plugin information.
 */
public class DSLPluginDTO {

    public final String id;
    public final String name;
    public final String version;
    public final PluginStatus status;
    public final String deploymentDate;
    public final String grammarType;
    public final boolean isActive;

    public DSLPluginDTO(String id, String name, String version, PluginStatus status,
                        String deploymentDate, String grammarType, boolean isActive) {
        this.id = id;
        this.name = name;
        this.version = version;
        this.status = status;
        this.deploymentDate = deploymentDate;
        this.grammarType = grammarType;
        this.isActive = isActive;
    }

    @Override
    public String toString() {
        return String.format("DSLPlugin[%s] %s v%s (%s)", id, name, version, status);
    }
}