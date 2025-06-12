package eapli.shodrone.dslplugin.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.strings.util.StringPredicates;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class PluginId implements ValueObject, Comparable<PluginId> {

    @Column(name = "PLUGIN_ID")
    private String id;

    protected PluginId() {
        // for JPA
    }

    public PluginId(final String id) {
        if (StringPredicates.isNullOrEmpty(id)) {
            throw new IllegalArgumentException("Plugin ID should neither be null nor empty");
        }
        this.id = id;
    }

    public static PluginId valueOf(final String id) {
        return new PluginId(id);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PluginId)) return false;
        PluginId pluginId = (PluginId) o;
        return Objects.equals(id, pluginId.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return this.id;
    }

    @Override
    public int compareTo(PluginId other) {
        return this.id.compareTo(other.id);
    }
}