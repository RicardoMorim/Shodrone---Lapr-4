package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.drone.domain.Drone;
import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.drone.repositories.DroneInventory;

import jakarta.persistence.TypedQuery;
import java.util.Optional;

/**
 * The type Jpa drone inventory.
 */
public class JpaDroneInventory extends JpaAutoTxRepository<Drone, String, String> implements DroneInventory {

    /**
     * Instantiates a new Jpa drone inventory.
     *
     * @param autoTx the auto tx
     */
    public JpaDroneInventory(TransactionalContext autoTx) {
        super(autoTx, "serialNumber");
    }

    /**
     * Instantiates a new Jpa drone inventory.
     *
     * @param puname the puname
     */
    public JpaDroneInventory(String puname) {
        super(puname, "serialNumber");
    }

    @Override
    public Optional<DroneModel> findModelByName(String modelName) {
        final TypedQuery<DroneModel> query = entityManager().createQuery(
                "SELECT DISTINCT d.droneModel FROM Drone d WHERE d.droneModel.modelName = :modelName",
                DroneModel.class);
        query.setParameter("modelName", modelName);

        return query.getResultStream().findFirst();
    }

    @Override
    public int countActiveDronesByModel(DroneModel model) {
        final TypedQuery<Long> query = entityManager().createQuery(
                "SELECT COUNT(d) FROM Drone d WHERE d.droneModel = :model",
                Long.class);
        query.setParameter("model", model);

        return query.getSingleResult().intValue();
    }

    @Override
    public Iterable<DroneModel> findAllAvailableModels() {
        final TypedQuery<DroneModel> query = entityManager().createQuery(
                "SELECT DISTINCT d.droneModel FROM Drone d",
                DroneModel.class);

        return query.getResultList();
    }

    @Override
    public Iterable<Drone> findAllActive() {
        final TypedQuery<Drone> query = entityManager().createQuery(
                "SELECT d FROM Drone d ",
                Drone.class);

        return query.getResultList();
    }

    @Override
    public Optional<Drone> ofIdentity(String id) {
        return super.ofIdentity(id);
    }

    @Override
    public void deleteOfIdentity(String entityId) {
        super.deleteOfIdentity(entityId);
    }
}