package eapli.shodrone.figureanalysisdslplugin.domain;

import eapli.framework.domain.model.ValueObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * The type Dsl validation result.
 */
public class DSLValidationResult implements ValueObject {

    private final boolean isValid;
    private final List<ValidationError> errors;
    private final List<ValidationWarning> warnings;
    private final ParsedFigure parsedFigure;

    /**
     * Instantiates a new Dsl validation result.
     *
     * @param isValid      the is valid
     * @param errors       the errors
     * @param warnings     the warnings
     * @param parsedFigure the parsed figure
     */
    public DSLValidationResult(boolean isValid, List<ValidationError> errors,
                               List<ValidationWarning> warnings, ParsedFigure parsedFigure) {
        this.isValid = isValid;
        this.errors = errors != null ? new ArrayList<>(errors) : new ArrayList<>();
        this.warnings = warnings != null ? new ArrayList<>(warnings) : new ArrayList<>();
        this.parsedFigure = parsedFigure;
    }

    /**
     * Success dsl validation result.
     *
     * @param parsedFigure the parsed figure
     * @return the dsl validation result
     */
    public static DSLValidationResult success(ParsedFigure parsedFigure) {
        return new DSLValidationResult(true, new ArrayList<>(), new ArrayList<>(), parsedFigure);
    }

    /**
     * Success dsl validation result.
     *
     * @param parsedFigure the parsed figure
     * @param warnings     the warnings
     * @return the dsl validation result
     */
    public static DSLValidationResult success(ParsedFigure parsedFigure, List<ValidationWarning> warnings) {
        return new DSLValidationResult(true, new ArrayList<>(), warnings, parsedFigure);
    }

    /**
     * Failure dsl validation result.
     *
     * @param errors the errors
     * @return the dsl validation result
     */
    public static DSLValidationResult failure(List<ValidationError> errors) {
        return new DSLValidationResult(false, errors, new ArrayList<>(), null);
    }

    /**
     * Failure dsl validation result.
     *
     * @param error the error
     * @return the dsl validation result
     */
    public static DSLValidationResult failure(ValidationError error) {
        List<ValidationError> errors = new ArrayList<>();
        errors.add(error);
        return new DSLValidationResult(false, errors, new ArrayList<>(), null);
    }

    /**
     * Failure dsl validation result.
     *
     * @param parsedFigure the parsed figure
     * @param errors       the errors
     * @param warnings     the warnings
     * @return the dsl validation result
     */
    public static DSLValidationResult failure(ParsedFigure parsedFigure, List<ValidationError> errors, List<ValidationWarning> warnings) {
        return new DSLValidationResult(false, errors, warnings, parsedFigure);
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
     * Gets parsed figure.
     *
     * @return the parsed figure
     */
    public ParsedFigure getParsedFigure() {
        return parsedFigure;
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
        if (!(o instanceof DSLValidationResult)) return false;
        DSLValidationResult that = (DSLValidationResult) o;
        return isValid == that.isValid &&
                Objects.equals(errors, that.errors) &&
                Objects.equals(warnings, that.warnings) &&
                Objects.equals(parsedFigure, that.parsedFigure);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isValid, errors, warnings, parsedFigure);
    }
}