package eapli.shodrone.showproposaltemplate.domain;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Validation result test.
 */
class ValidationResultTest {

    /**
     * Constructor valid and no error messages should create instance.
     */
    @Test
    void constructor_validAndNoErrorMessages_shouldCreateInstance() {
        ValidationResult result = new ValidationResult(true, Collections.emptyList());
        assertTrue(result.isValid());
        assertTrue(result.errorMessages().isEmpty());
    }

    /**
     * Constructor invalid and with error messages should create instance.
     */
    @Test
    void constructor_invalidAndWithErrorMessages_shouldCreateInstance() {
        List<String> errors = List.of("Error 1", "Error 2");
        ValidationResult result = new ValidationResult(false, errors);
        assertFalse(result.isValid());
        assertEquals(errors, result.errorMessages());
    }

    /**
     * Constructor null error messages should throw illegal argument exception.
     */
    @Test
    void constructor_nullErrorMessages_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ValidationResult(true, null));
    }

    /**
     * Error messages should return defensive copy.
     */
    @Test
    void errorMessages_shouldReturnDefensiveCopy() {
        List<String> originalErrors = new java.util.ArrayList<>();
        originalErrors.add("Initial error");
        ValidationResult result = new ValidationResult(false, originalErrors);

        List<String> retrievedErrors = result.errorMessages();
        assertThrows(UnsupportedOperationException.class, () -> retrievedErrors.add("New error"),
                "Should not be able to modify the retrieved list of error messages.");

        originalErrors.add("Another error to original list"); // Modify original list
        assertEquals(1, result.errorMessages().size(), "Internal list should not be affected by external modifications to original list.");
    }

    /**
     * Is valid getter should return correct status.
     */
    @Test
    void isValid_getter_shouldReturnCorrectStatus() {
        ValidationResult resultValid = new ValidationResult(true, Collections.emptyList());
        assertTrue(resultValid.isValid());

        ValidationResult resultInvalid = new ValidationResult(false, List.of("Error"));
        assertFalse(resultInvalid.isValid());
    }

    /**
     * Equals same instance should return true.
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        ValidationResult result1 = new ValidationResult(true, Collections.emptyList());
        assertEquals(result1, result1);
    }

    /**
     * Equals different instances same values should return true.
     */
    @Test
    void equals_differentInstancesSameValues_shouldReturnTrue() {
        ValidationResult result1 = new ValidationResult(false, List.of("Error"));
        ValidationResult result2 = new ValidationResult(false, List.of("Error"));
        assertEquals(result1, result2);
    }

    /**
     * Equals different is valid should return false.
     */
    @Test
    void equals_differentIsValid_shouldReturnFalse() {
        ValidationResult result1 = new ValidationResult(true, Collections.emptyList());
        ValidationResult result2 = new ValidationResult(false, Collections.emptyList());
        assertNotEquals(result1, result2);
    }

    /**
     * Equals different error messages should return false.
     */
    @Test
    void equals_differentErrorMessages_shouldReturnFalse() {
        ValidationResult result1 = new ValidationResult(false, List.of("Error 1"));
        ValidationResult result2 = new ValidationResult(false, List.of("Error 2"));
        assertNotEquals(result1, result2);
    }

    /**
     * Equals null object should return false.
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        ValidationResult result1 = new ValidationResult(true, Collections.emptyList());
        assertNotEquals(null, result1);
    }

    /**
     * Equals different class should return false.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        ValidationResult result1 = new ValidationResult(true, Collections.emptyList());
        assertNotEquals("A string", result1);
    }

    /**
     * Hash code same values should be equal.
     */
    @Test
    void hashCode_sameValues_shouldBeEqual() {
        ValidationResult result1 = new ValidationResult(false, List.of("Error"));
        ValidationResult result2 = new ValidationResult(false, List.of("Error"));
        assertEquals(result1.hashCode(), result2.hashCode());
    }

    /**
     * Hash code different values should likely be different.
     */
    @Test
    void hashCode_differentValues_shouldLikelyBeDifferent() {
        ValidationResult result1 = new ValidationResult(true, Collections.emptyList());
        ValidationResult result2 = new ValidationResult(false, List.of("Error"));
        assertNotEquals(result1.hashCode(), result2.hashCode());
    }
}