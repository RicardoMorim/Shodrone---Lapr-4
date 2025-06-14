package eapli.shodrone.figureanalysisdslplugin.domain;

import eapli.framework.domain.model.ValueObject;

import java.util.Objects;

public class ValidationError implements ValueObject {

    private final int line;
    private final int column;
    private final String message;
    private final ErrorType errorType;

    public ValidationError(int line, int column, String message, ErrorType errorType) {
        this.line = line;
        this.column = column;
        this.message = message;
        this.errorType = errorType;
    }

    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }

    public String getMessage() {
        return message;
    }

    public ErrorType getErrorType() {
        return errorType;
    }

    @Override
    public String toString() {
        return String.format("[%s] Line %d:%d - %s", errorType, line, column, message);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ValidationError)) return false;
        ValidationError that = (ValidationError) o;
        return line == that.line &&
                column == that.column &&
                Objects.equals(message, that.message) &&
                errorType == that.errorType;
    }

    @Override
    public int hashCode() {
        return Objects.hash(line, column, message, errorType);
    }
}