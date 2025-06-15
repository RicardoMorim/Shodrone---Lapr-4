package eapli.shodrone.drone.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Drone} entity.
 * Tests cover constructor validation, identity, equality, and getter methods.
 */
class DroneTest {

    private DroneModel model1;
    private DroneModel model2;
    private Drone drone1;
    private Drone drone1Clone;
    private Drone drone2DifferentSerial;
    private Drone drone3DifferentModel;

    /**
     * Sets up test fixtures before each test.
     */
    @BeforeEach
    void setUp() {
        model1 = new DroneModel("TestModelX");
        model2 = new DroneModel("TestModelY");

        drone1 = new Drone("SN001", model1);
        drone1Clone = new Drone("SN001", model1); // Same as drone1
        drone2DifferentSerial = new Drone("SN002", model1); // Different serial number
        drone3DifferentModel = new Drone("SN001", model2); // Different model
    }

    /**
     * Test that a drone is created with valid parameters.
     */
    @Test
    void constructor_validParameters_shouldCreateInstance() {
        assertNotNull(drone1);
        assertEquals("SN001", drone1.getSerialNumber());
        assertEquals(model1, drone1.getDroneModel());
    }

    /**
     * Test that creating a drone with a null serial number throws an exception.
     */
    @Test
    void constructor_nullSerialNumber_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Drone(null, model1));
    }

    /**
     * Test that creating a drone with an empty serial number throws an exception.
     */
    @Test
    void constructor_emptySerialNumber_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Drone("", model1));
    }

    /**
     * Test that creating a drone with a null model throws an exception.
     */
    @Test
    void constructor_nullDroneModel_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Drone("SN003", null));
    }

    /**
     * Test that the identity method returns the correct serial number.
     */
    @Test
    void identity_shouldReturnCorrectSerialNumber() {
        assertEquals("SN001", drone1.identity());
    }

    /**
     * Test that equals returns true for the same instance.
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        assertTrue(drone1.equals(drone1));
    }

    /**
     * Test that equals returns false for a different serial number.
     */
    @Test
    void equals_differentSerialNumber_shouldReturnFalse() {
        assertFalse(drone1.equals(drone2DifferentSerial));
    }

    /**
     * Test that equals returns false when compared to null.
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        assertFalse(drone1.equals(null));
    }

    /**
     * Test that equals returns false when compared to a different class.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        assertFalse(drone1.equals(new Object()));
    }

    /**
     * Test that hashCode is likely different for different identities.
     */
    @Test
    void hashCode_differentIdentity_shouldLikelyBeDifferent() {
        assertNotEquals(drone1.hashCode(), drone2DifferentSerial.hashCode());
    }

    /**
     * Test that sameAs returns true for the same instance.
     */
    @Test
    void sameAs_sameInstance_shouldReturnTrue() {
        assertTrue(drone1.sameAs(drone1));
    }

    /**
     * Test that sameAs returns true for identical values.
     */
    @Test
    void sameAs_identicalValues_shouldReturnTrue() {
        assertTrue(drone1.sameAs(drone1Clone));
    }

    /**
     * Test that sameAs returns false for a different serial number.
     */
    @Test
    void sameAs_differentSerialNumber_shouldReturnFalse() {
        assertFalse(drone1.sameAs(drone2DifferentSerial));
    }

    /**
     * Test that sameAs returns false for a different drone model.
     */
    @Test
    void sameAs_differentDroneModel_shouldReturnFalse() {
        assertFalse(drone1.sameAs(drone3DifferentModel));
    }

    /**
     * Test that sameAs returns false when compared to null.
     */
    @Test
    void sameAs_nullObject_shouldReturnFalse() {
        assertFalse(drone1.sameAs(null));
    }

    /**
     * Test that sameAs returns false when compared to a different class.
     */
    @Test
    void sameAs_differentClass_shouldReturnFalse() {
        assertFalse(drone1.sameAs(new Object()));
    }

    /**
     * Test that getSerialNumber returns the correct value.
     */
    @Test
    void getSerialNumber_shouldReturnCorrectValue() {
        assertEquals("SN001", drone1.getSerialNumber());
    }

    /**
     * Test that getDroneModel returns the correct value.
     */
    @Test
    void getDroneModel_shouldReturnCorrectValue() {
        assertEquals(model1, drone1.getDroneModel());
    }
}