package eapli.shodrone.dslplugin.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "DSL_PLUGINS")
public class DSLPlugin implements AggregateRoot<PluginId> {

    @Version
    private Long version;

    @EmbeddedId
    private PluginId id;

    @Embedded
    private PluginName name;

    @Embedded
    private PluginVersion pluginVersion;

    @Embedded
    private GrammarDefinition grammarDefinition;

    @Enumerated(EnumType.STRING)
    @Column(name = "PLUGIN_STATUS")
    private PluginStatus status;

    @Embedded
    private DeploymentDate deploymentDate;

    protected DSLPlugin() {
        // for JPA
    }

    public DSLPlugin(final PluginId id, final PluginName name, final PluginVersion version,
                     final GrammarDefinition grammarDefinition) {
        Preconditions.noneNull(id, name, version, grammarDefinition);

        this.id = id;
        this.name = name;
        this.pluginVersion = version;
        this.grammarDefinition = grammarDefinition;
        this.status = PluginStatus.DEPLOYED;
        this.deploymentDate = new DeploymentDate(LocalDateTime.now());
    }

    public void activate() {
        if (this.status == PluginStatus.DEPLOYED || this.status == PluginStatus.INACTIVE) {
            this.status = PluginStatus.ACTIVE;
        } else {
            throw new IllegalStateException("Cannot activate plugin in status: " + this.status);
        }
    }

    public void deactivate() {
        if (this.status == PluginStatus.ACTIVE) {
            this.status = PluginStatus.INACTIVE;
        } else {
            throw new IllegalStateException("Cannot deactivate plugin in status: " + this.status);
        }
    }

    public void markAsFailed() {
        this.status = PluginStatus.FAILED;
    }

    public boolean isActive() {
        return this.status == PluginStatus.ACTIVE;
    }

    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    @Override
    public PluginId identity() {
        return this.id;
    }

    public PluginName pluginName() {
        return this.name;
    }

    public PluginVersion pluginVersion() {
        return this.pluginVersion;
    }

    public GrammarDefinition grammarDefinition() {
        return this.grammarDefinition;
    }

    public PluginStatus status() {
        return this.status;
    }

    public DeploymentDate deploymentDate() {
        return this.deploymentDate;
    }
}