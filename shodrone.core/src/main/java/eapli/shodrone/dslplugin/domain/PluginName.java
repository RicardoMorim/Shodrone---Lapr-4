package eapli.shodrone.dslplugin.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.strings.util.StringPredicates;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class PluginName implements ValueObject {

    @Column(name = "PLUGIN_NAME")
    private String name;

    protected PluginName() {
        // for JPA
    }

    public PluginName(final String name) {
        if (StringPredicates.isNullOrEmpty(name)) {
            throw new IllegalArgumentException("Plugin name should neither be null nor empty");
        }
        if (name.length() > 100) {
            throw new IllegalArgumentException("Plugin name should not exceed 100 characters");
        }
        this.name = name;
    }

    public static PluginName valueOf(final String name) {
        return new PluginName(name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PluginName)) return false;
        PluginName that = (PluginName) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return this.name;
    }
}