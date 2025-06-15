package eapli.shodrone.figureanalysisdslplugin.domain;

import eapli.framework.domain.model.ValueObject;

import java.util.Objects;

/**
 * The type Validation error.
 */
public class ValidationError implements ValueObject {

    private final int line;
    private final int column;
    private final String message;
    private final ErrorType errorType;

    /**
     * Instantiates a new Validation error.
     *
     * @param line      the line
     * @param column    the column
     * @param message   the message
     * @param errorType the error type
     */
    public ValidationError(int line, int column, String message, ErrorType errorType) {
        this.line = line;
        this.column = column;
        this.message = message;
        this.errorType = errorType;
    }

    /**
     * Gets line.
     *
     * @return the line
     */
    public int getLine() {
        return line;
    }

    /**
     * Gets column.
     *
     * @return the column
     */
    public int getColumn() {
        return column;
    }

    /**
     * Gets message.
     *
     * @return the message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Gets error type.
     *
     * @return the error type
     */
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