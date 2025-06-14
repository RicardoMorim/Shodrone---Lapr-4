package eapli.shodrone.figureanalysisdslplugin.domain;

import eapli.framework.domain.model.ValueObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class DSLValidationResult implements ValueObject {

    private final boolean isValid;
    private final List<ValidationError> errors;
    private final List<ValidationWarning> warnings;
    private final ParsedFigure parsedFigure;

    public DSLValidationResult(boolean isValid, List<ValidationError> errors,
                               List<ValidationWarning> warnings, ParsedFigure parsedFigure) {
        this.isValid = isValid;
        this.errors = errors != null ? new ArrayList<>(errors) : new ArrayList<>();
        this.warnings = warnings != null ? new ArrayList<>(warnings) : new ArrayList<>();
        this.parsedFigure = parsedFigure;
    }

    public static DSLValidationResult success(ParsedFigure parsedFigure) {
        return new DSLValidationResult(true, new ArrayList<>(), new ArrayList<>(), parsedFigure);
    }

    public static DSLValidationResult success(ParsedFigure parsedFigure, List<ValidationWarning> warnings) {
        return new DSLValidationResult(true, new ArrayList<>(), warnings, parsedFigure);
    }

    public static DSLValidationResult failure(List<ValidationError> errors) {
        return new DSLValidationResult(false, errors, new ArrayList<>(), null);
    }

    public static DSLValidationResult failure(ValidationError error) {
        List<ValidationError> errors = new ArrayList<>();
        errors.add(error);
        return new DSLValidationResult(false, errors, new ArrayList<>(), null);
    }

    public static DSLValidationResult failure(ParsedFigure parsedFigure, List<ValidationError> errors, List<ValidationWarning> warnings) {
        return new DSLValidationResult(false, errors, warnings, parsedFigure);
    }

    public boolean isValid() {
        return isValid;
    }

    public List<ValidationError> getErrors() {
        return Collections.unmodifiableList(errors);
    }

    public List<ValidationWarning> getWarnings() {
        return Collections.unmodifiableList(warnings);
    }

    public ParsedFigure getParsedFigure() {
        return parsedFigure;
    }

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