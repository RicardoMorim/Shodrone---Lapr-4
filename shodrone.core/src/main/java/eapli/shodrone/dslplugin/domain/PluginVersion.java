package eapli.shodrone.dslplugin.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.strings.util.StringPredicates;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class PluginVersion implements ValueObject, Comparable<PluginVersion> {

    @Column(name = "PLUGIN_VERSION")
    private String version;

    protected PluginVersion() {
        // for JPA
    }

    public PluginVersion(final String version) {
        if (StringPredicates.isNullOrEmpty(version)) {
            throw new IllegalArgumentException("Plugin version should neither be null nor empty");
        }
        if (!isValidVersionFormat(version)) {
            throw new IllegalArgumentException("Plugin version should follow semantic versioning (e.g., 1.0.0)");
        }
        this.version = version;
    }

    private boolean isValidVersionFormat(String version) {
        // Simple semantic versioning validation (major.minor.patch)
        return version.matches("^\\d+\\.\\d+\\.\\d+$");
    }

    public static PluginVersion valueOf(final String version) {
        return new PluginVersion(version);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PluginVersion)) return false;
        PluginVersion that = (PluginVersion) o;
        return Objects.equals(version, that.version);
    }

    @Override
    public int hashCode() {
        return Objects.hash(version);
    }

    @Override
    public String toString() {
        return this.version;
    }

    @Override
    public int compareTo(PluginVersion other) {
        return this.version.compareTo(other.version);
    }
}