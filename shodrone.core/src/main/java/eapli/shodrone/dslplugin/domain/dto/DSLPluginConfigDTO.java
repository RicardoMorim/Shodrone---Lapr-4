package eapli.shodrone.dslplugin.domain.dto;

/**
 * Data Transfer Object for DSL Plugin configuration during deployment.
 */
public class DSLPluginConfigDTO {

    private final String name;
    private final String version;
    private final String grammarDefinition;

    public DSLPluginConfigDTO(String name, String version, String grammarDefinition) {
        this.name = name;
        this.version = version;
        this.grammarDefinition = grammarDefinition;
    }

    public String getName() {
        return name;
    }

    public String getVersion() {
        return version;
    }

    public String getGrammarDefinition() {
        return grammarDefinition;
    }

    @Override
    public String toString() {
        return String.format("DSLPluginConfig[%s v%s]", name, version);
    }
}