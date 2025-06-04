package eapli.shodrone.showproposaltemplate.domain;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

class ValidationResultTest {

    @Test
    void constructor_validAndNoErrorMessages_shouldCreateInstance() {
        ValidationResult result = new ValidationResult(true, Collections.emptyList());
        assertTrue(result.isValid());
        assertTrue(result.errorMessages().isEmpty());
    }

    @Test
    void constructor_invalidAndWithErrorMessages_shouldCreateInstance() {
        List<String> errors = List.of("Error 1", "Error 2");
        ValidationResult result = new ValidationResult(false, errors);
        assertFalse(result.isValid());
        assertEquals(errors, result.errorMessages());
    }

    @Test
    void constructor_nullErrorMessages_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ValidationResult(true, null));
    }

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

    @Test
    void isValid_getter_shouldReturnCorrectStatus() {
        ValidationResult resultValid = new ValidationResult(true, Collections.emptyList());
        assertTrue(resultValid.isValid());

        ValidationResult resultInvalid = new ValidationResult(false, List.of("Error"));
        assertFalse(resultInvalid.isValid());
    }

    @Test
    void equals_sameInstance_shouldReturnTrue() {
        ValidationResult result1 = new ValidationResult(true, Collections.emptyList());
        assertEquals(result1, result1);
    }

    @Test
    void equals_differentInstancesSameValues_shouldReturnTrue() {
        ValidationResult result1 = new ValidationResult(false, List.of("Error"));
        ValidationResult result2 = new ValidationResult(false, List.of("Error"));
        assertEquals(result1, result2);
    }

    @Test
    void equals_differentIsValid_shouldReturnFalse() {
        ValidationResult result1 = new ValidationResult(true, Collections.emptyList());
        ValidationResult result2 = new ValidationResult(false, Collections.emptyList());
        assertNotEquals(result1, result2);
    }

    @Test
    void equals_differentErrorMessages_shouldReturnFalse() {
        ValidationResult result1 = new ValidationResult(false, List.of("Error 1"));
        ValidationResult result2 = new ValidationResult(false, List.of("Error 2"));
        assertNotEquals(result1, result2);
    }

    @Test
    void equals_nullObject_shouldReturnFalse() {
        ValidationResult result1 = new ValidationResult(true, Collections.emptyList());
        assertNotEquals(null, result1);
    }

    @Test
    void equals_differentClass_shouldReturnFalse() {
        ValidationResult result1 = new ValidationResult(true, Collections.emptyList());
        assertNotEquals("A string", result1);
    }

    @Test
    void hashCode_sameValues_shouldBeEqual() {
        ValidationResult result1 = new ValidationResult(false, List.of("Error"));
        ValidationResult result2 = new ValidationResult(false, List.of("Error"));
        assertEquals(result1.hashCode(), result2.hashCode());
    }

    @Test
    void hashCode_differentValues_shouldLikelyBeDifferent() {
        ValidationResult result1 = new ValidationResult(true, Collections.emptyList());
        ValidationResult result2 = new ValidationResult(false, List.of("Error"));
        assertNotEquals(result1.hashCode(), result2.hashCode());
    }
}