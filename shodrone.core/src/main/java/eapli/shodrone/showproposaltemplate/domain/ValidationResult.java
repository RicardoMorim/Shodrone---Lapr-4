package eapli.shodrone.showproposaltemplate.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import lombok.EqualsAndHashCode;

import java.util.Collections;
import java.util.List;

/**
 * The type Validation result.
 */
@EqualsAndHashCode
public class ValidationResult implements ValueObject {
    private static final long serialVersionUID = 1L;

    private final boolean isValid;
    private final List<String> errorMessages;

    /**
     * Instantiates a new Validation result.
     *
     * @param isValid       the is valid
     * @param errorMessages the error messages
     */
    public ValidationResult(boolean isValid, List<String> errorMessages) {
        Preconditions.nonNull(errorMessages, "Error messages list cannot be null.");
        this.isValid = isValid;
        this.errorMessages = List.copyOf(errorMessages);
    }

    /**
     * Is valid boolean.
     *
     * @return the boolean
     */
    public boolean isValid() {
        return isValid;
    }

    /**
     * Error messages list.
     *
     * @return the list
     */
    public List<String> errorMessages() {
        return errorMessages; // Already unmodifiable
    }

    /**
     * Success validation result.
     *
     * @return the validation result
     */
    public static ValidationResult success() {
        return new ValidationResult(true, Collections.emptyList());
    }

    /**
     * Failure validation result.
     *
     * @param errors the errors
     * @return the validation result
     */
    public static ValidationResult failure(List<String> errors) {
        return new ValidationResult(false, errors);
    }

    /**
     * Failure validation result.
     *
     * @param error the error
     * @return the validation result
     */
    public static ValidationResult failure(String error) {
        return new ValidationResult(false, Collections.singletonList(error));
    }
}