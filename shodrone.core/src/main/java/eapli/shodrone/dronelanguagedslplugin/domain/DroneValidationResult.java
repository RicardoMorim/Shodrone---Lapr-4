package eapli.shodrone.dronelanguagedslplugin.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.shodrone.figureanalysisdslplugin.domain.ValidationError;
import eapli.shodrone.figureanalysisdslplugin.domain.ValidationWarning;

import java.util.*;

/**
 * Value object representing the result of drone DSL validation.
 * Contains validation status, errors, warnings, and parsed drone script data.
 */
public class DroneValidationResult implements ValueObject {

    private final boolean isValid;
    private final List<ValidationError> errors;
    private final List<ValidationWarning> warnings;
    private final ParsedDroneScript parsedScript;

    /**
     * Instantiates a new Drone validation result.
     *
     * @param isValid      the is valid
     * @param errors       the errors
     * @param warnings     the warnings
     * @param parsedScript the parsed script
     */
    public DroneValidationResult(boolean isValid, List<ValidationError> errors,
                                 List<ValidationWarning> warnings, ParsedDroneScript parsedScript) {
        this.isValid = isValid;
        this.errors = errors != null ? new ArrayList<>(errors) : new ArrayList<>();
        this.warnings = warnings != null ? new ArrayList<>(warnings) : new ArrayList<>();
        this.parsedScript = parsedScript;
    }

    /**
     * Creates a successful validation result.
     *
     * @param parsedScript the parsed script
     * @return the drone validation result
     */
    public static DroneValidationResult success(ParsedDroneScript parsedScript) {
        return new DroneValidationResult(true, new ArrayList<>(), new ArrayList<>(), parsedScript);
    }

    /**
     * Creates a successful validation result with warnings.
     *
     * @param parsedScript the parsed script
     * @param warnings     the warnings
     * @return the drone validation result
     */
    public static DroneValidationResult success(ParsedDroneScript parsedScript, List<ValidationWarning> warnings) {
        return new DroneValidationResult(true, new ArrayList<>(), warnings, parsedScript);
    }

    /**
     * Creates a failed validation result.
     *
     * @param errors the errors
     * @return the drone validation result
     */
    public static DroneValidationResult failure(List<ValidationError> errors) {
        return new DroneValidationResult(false, errors, new ArrayList<>(), null);
    }

    /**
     * Creates a failed validation result with a single error.
     *
     * @param error the error
     * @return the drone validation result
     */
    public static DroneValidationResult failure(ValidationError error) {
        List<ValidationError> errors = new ArrayList<>();
        errors.add(error);
        return new DroneValidationResult(false, errors, new ArrayList<>(), null);
    }

    /**
     * Creates a failed validation result with partial parsing data.
     *
     * @param parsedScript the parsed script
     * @param errors       the errors
     * @param warnings     the warnings
     * @return the drone validation result
     */
    public static DroneValidationResult failure(ParsedDroneScript parsedScript,
                                                List<ValidationError> errors, 
                                                List<ValidationWarning> warnings) {
        return new DroneValidationResult(false, errors, warnings, parsedScript);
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
     * Gets errors.
     *
     * @return the errors
     */
    public List<ValidationError> getErrors() {
        return Collections.unmodifiableList(errors);
    }

    /**
     * Gets warnings.
     *
     * @return the warnings
     */
    public List<ValidationWarning> getWarnings() {
        return Collections.unmodifiableList(warnings);
    }

    /**
     * Gets parsed script.
     *
     * @return the parsed script
     */
    public ParsedDroneScript getParsedScript() {
        return parsedScript;
    }

    /**
     * Has warnings boolean.
     *
     * @return the boolean
     */
    public boolean hasWarnings() {
        return !warnings.isEmpty();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DroneValidationResult)) return false;
        DroneValidationResult that = (DroneValidationResult) o;
        return isValid == that.isValid &&
                Objects.equals(errors, that.errors) &&
                Objects.equals(warnings, that.warnings) &&
                Objects.equals(parsedScript, that.parsedScript);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isValid, errors, warnings, parsedScript);
    }

    @Override
    public String toString() {
        return String.format("DroneValidationResult[valid=%s, errors=%d, warnings=%d]",
                isValid, errors.size(), warnings.size());
    }
}
