package eapli.shodrone.drone.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DroneTest {

    private DroneModel model1;
    private DroneModel model2;
    private Drone drone1;
    private Drone drone1Clone;
    private Drone drone2DifferentSerial;
    private Drone drone3DifferentModel;

    @BeforeEach
    void setUp() {
        model1 = new DroneModel("TestModelX");
        model2 = new DroneModel("TestModelY");

        drone1 = new Drone("SN001", model1);
        drone1Clone = new Drone("SN001", model1); // Same as drone1
        drone2DifferentSerial = new Drone("SN002", model1); // Different serial number
        drone3DifferentModel = new Drone("SN001", model2); // Different model
    }

    @Test
    void constructor_validParameters_shouldCreateInstance() {
        assertNotNull(drone1);
        assertEquals("SN001", drone1.getSerialNumber());
        assertEquals(model1, drone1.getDroneModel());
    }

    @Test
    void constructor_nullSerialNumber_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Drone(null, model1));
    }

    @Test
    void constructor_emptySerialNumber_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Drone("", model1));
    }

    @Test
    void constructor_nullDroneModel_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Drone("SN003", null));
    }

    @Test
    void identity_shouldReturnCorrectSerialNumber() {
        assertEquals("SN001", drone1.identity());
    }

    @Test
    void equals_sameInstance_shouldReturnTrue() {
        assertTrue(drone1.equals(drone1));
    }


    @Test
    void equals_differentSerialNumber_shouldReturnFalse() {
        assertFalse(drone1.equals(drone2DifferentSerial));
    }

    @Test
    void equals_nullObject_shouldReturnFalse() {
        assertFalse(drone1.equals(null));
    }

    @Test
    void equals_differentClass_shouldReturnFalse() {
        assertFalse(drone1.equals(new Object()));
    }


    @Test
    void hashCode_differentIdentity_shouldLikelyBeDifferent() {
        assertNotEquals(drone1.hashCode(), drone2DifferentSerial.hashCode());
    }

    @Test
    void sameAs_sameInstance_shouldReturnTrue() {
        assertTrue(drone1.sameAs(drone1));
    }

    @Test
    void sameAs_identicalValues_shouldReturnTrue() {
        assertTrue(drone1.sameAs(drone1Clone));
    }

    @Test
    void sameAs_differentSerialNumber_shouldReturnFalse() {
        assertFalse(drone1.sameAs(drone2DifferentSerial));
    }

    @Test
    void sameAs_differentDroneModel_shouldReturnFalse() {
        assertFalse(drone1.sameAs(drone3DifferentModel));
    }

    @Test
    void sameAs_nullObject_shouldReturnFalse() {
        assertFalse(drone1.sameAs(null));
    }

    @Test
    void sameAs_differentClass_shouldReturnFalse() {
        assertFalse(drone1.sameAs(new Object()));
    }

    @Test
    void getSerialNumber_shouldReturnCorrectValue() {
        assertEquals("SN001", drone1.getSerialNumber());
    }

    @Test
    void getDroneModel_shouldReturnCorrectValue() {
        assertEquals(model1, drone1.getDroneModel());
    }
}
