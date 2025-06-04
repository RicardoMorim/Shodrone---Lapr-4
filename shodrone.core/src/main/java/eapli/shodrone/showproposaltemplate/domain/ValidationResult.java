package eapli.shodrone.showproposaltemplate.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import lombok.EqualsAndHashCode;

import java.util.Collections;
import java.util.List;

@EqualsAndHashCode
public class ValidationResult implements ValueObject {
    private static final long serialVersionUID = 1L;

    private final boolean isValid;
    private final List<String> errorMessages;

    public ValidationResult(boolean isValid, List<String> errorMessages) {
        Preconditions.nonNull(errorMessages, "Error messages list cannot be null.");
        this.isValid = isValid;
        this.errorMessages = List.copyOf(errorMessages);
    }

    public boolean isValid() {
        return isValid;
    }

    public List<String> errorMessages() {
        return errorMessages; // Already unmodifiable
    }

    public static ValidationResult success() {
        return new ValidationResult(true, Collections.emptyList());
    }

    public static ValidationResult failure(List<String> errors) {
        return new ValidationResult(false, errors);
    }

    public static ValidationResult failure(String error) {
        return new ValidationResult(false, Collections.singletonList(error));
    }
}