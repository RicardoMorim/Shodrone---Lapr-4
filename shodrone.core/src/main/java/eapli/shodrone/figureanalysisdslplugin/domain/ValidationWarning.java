package eapli.shodrone.figureanalysisdslplugin.domain;

import eapli.framework.domain.model.ValueObject;

import java.util.Objects;

/**
 * The type Validation warning.
 */
public class ValidationWarning implements ValueObject {

    private final int line;
    private final int column;
    private final String message;

    /**
     * Instantiates a new Validation warning.
     *
     * @param line    the line
     * @param column  the column
     * @param message the message
     */
    public ValidationWarning(int line, int column, String message) {
        this.line = line;
        this.column = column;
        this.message = message;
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

    @Override
    public String toString() {
        return String.format("[WARNING] Line %d:%d - %s", line, column, message);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ValidationWarning)) return false;
        ValidationWarning that = (ValidationWarning) o;
        return line == that.line &&
                column == that.column &&
                Objects.equals(message, that.message);
    }

    @Override
    public int hashCode() {
        return Objects.hash(line, column, message);
    }
}