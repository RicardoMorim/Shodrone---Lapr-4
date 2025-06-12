package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.dslplugin.domain.DSLPlugin;
import eapli.shodrone.dslplugin.domain.PluginId;
import eapli.shodrone.dslplugin.domain.PluginName;
import eapli.shodrone.dslplugin.domain.PluginStatus;
import eapli.shodrone.dslplugin.repository.DSLPluginRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * JPA implementation of DSL Plugin Repository.
 * Follows the established JPA repository patterns in the workspace.
 */
public class JpaDSLPluginRepository extends JpaAutoTxRepository<DSLPlugin, PluginId, PluginId>
        implements DSLPluginRepository {

    public JpaDSLPluginRepository(final TransactionalContext autoTx) {
        super(autoTx, "id");
    }

    public JpaDSLPluginRepository(final String puname) {
        super(puname, Application.settings().extendedPersistenceProperties(), "id");
    }

    @Override
    public Optional<DSLPlugin> findById(PluginId id) {
        final Map<String, Object> params = new HashMap<>();
        params.put("id", id);
        return matchOne("e.id = :id", params);
    }

    @Override
    public Optional<DSLPlugin> findByName(PluginName name) {
        final Map<String, Object> params = new HashMap<>();
        params.put("name", name);
        return matchOne("e.name = :name", params);
    }

    @Override
    public Iterable<DSLPlugin> findByStatus(PluginStatus status) {
        final Map<String, Object> params = new HashMap<>();
        params.put("status", status);
        return match("e.status = :status", params);
    }

    @Override
    public Iterable<DSLPlugin> findActivePlugins() {
        return findByStatus(PluginStatus.ACTIVE);
    }

    @Override
    public boolean existsByName(PluginName name) {
        final TypedQuery<Long> query = entityManager().createQuery(
                "SELECT COUNT(e) FROM DSLPlugin e WHERE e.name = :name", Long.class);
        query.setParameter("name", name);
        return query.getSingleResult() > 0;
    }

    @Override
    public DSLPlugin save(DSLPlugin entity) {
        return super.save(entity);
    }

    @Override
    public Iterable<DSLPlugin> findAll() {
        return super.findAll();
    }
}