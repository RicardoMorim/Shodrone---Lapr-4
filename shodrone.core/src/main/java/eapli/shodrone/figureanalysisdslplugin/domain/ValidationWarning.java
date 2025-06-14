package eapli.shodrone.figureanalysisdslplugin.domain;

import eapli.framework.domain.model.ValueObject;

import java.util.Objects;

public class ValidationWarning implements ValueObject {

    private final int line;
    private final int column;
    private final String message;

    public ValidationWarning(int line, int column, String message) {
        this.line = line;
        this.column = column;
        this.message = message;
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