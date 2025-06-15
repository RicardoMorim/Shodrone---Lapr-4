package eapli.shodrone.drone.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Drone model test.
 */
class DroneModelTest {

    private DroneModel model1;
    private DroneModel model1Clone;
    private DroneModel model2;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        model1 = new DroneModel("TestModelX");
        model1Clone = new DroneModel("TestModelX"); // Same name as model1
        model2 = new DroneModel("TestModelY");   // Different name
    }

    /**
     * Constructor valid name should create instance.
     */
    @Test
    void constructor_validName_shouldCreateInstance() {
        assertNotNull(model1);
        assertEquals("TestModelX", model1.getModelName());
        assertNotNull(model1.getDrones());
        assertTrue(model1.getDrones().isEmpty());
    }

    /**
     * Constructor null name should throw illegal argument exception.
     */
    @Test
    void constructor_nullName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new DroneModel(null));
    }

    /**
     * Constructor empty name should throw illegal argument exception.
     */
    @Test
    void constructor_emptyName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new DroneModel(""));
    }

    /**
     * Identity should return model name.
     */
    @Test
    void identity_shouldReturnModelName() {
        assertEquals("TestModelX", model1.identity());
    }

    /**
     * Equals same instance should return true.
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        assertTrue(model1.equals(model1));
    }

    /**
     * Equals different instances same name should return true.
     */
    @Test
    void equals_differentInstancesSameName_shouldReturnTrue() {
        assertTrue(model1.equals(model1Clone));
    }

    /**
     * Equals different name should return false.
     */
    @Test
    void equals_differentName_shouldReturnFalse() {
        assertFalse(model1.equals(model2));
    }

    /**
     * Equals null object should return false.
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        assertFalse(model1.equals(null));
    }

    /**
     * Equals different class should return false.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        assertFalse(model1.equals(new Object()));
    }

    /**
     * Hash code same name should be equal.
     */
    @Test
    void hashCode_sameName_shouldBeEqual() {
        assertEquals(model1.hashCode(), model1Clone.hashCode());
    }

    /**
     * Hash code different name should likely be different.
     */
    @Test
    void hashCode_differentName_shouldLikelyBeDifferent() {
        // This is not a strict guarantee but highly probable for well-implemented hashCodes
        assertNotEquals(model1.hashCode(), model2.hashCode());
    }

    /**
     * Same as same instance should return true.
     */
    @Test
    void sameAs_sameInstance_shouldReturnTrue() {
        assertTrue(model1.sameAs(model1));
    }

    /**
     * Same as different instances same name should return true.
     */
    @Test
    void sameAs_differentInstancesSameName_shouldReturnTrue() {
        assertTrue(model1.sameAs(model1Clone));
    }

    /**
     * Same as different name should return false.
     */
    @Test
    void sameAs_differentName_shouldReturnFalse() {
        assertFalse(model1.sameAs(model2));
    }

    /**
     * Same as null object should return false.
     */
    @Test
    void sameAs_nullObject_shouldReturnFalse() {
        assertFalse(model1.sameAs(null));
    }

    /**
     * Same as different class should return false.
     */
    @Test
    void sameAs_differentClass_shouldReturnFalse() {
        assertFalse(model1.sameAs(new Object()));
    }

    /**
     * Gets model name should return correct name.
     */
    @Test
    void getModelName_shouldReturnCorrectName() {
        assertEquals("TestModelX", model1.getModelName());
    }

    /**
     * Gets drones on new model should return empty non null set.
     */
    @Test
    void getDrones_onNewModel_shouldReturnEmptyNonNullSet() {
        DroneModel newModel = new DroneModel("NewModelZ");
        assertNotNull(newModel.getDrones());
        assertTrue(newModel.getDrones().isEmpty());
    }
}