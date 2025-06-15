package eapli.shodrone.dronelanguagedslplugin.domain;

import eapli.framework.domain.model.ValueObject;

import java.util.*;

/**
 * Value object representing a drone command parsed from the DSL.
 * Contains command type, parameters, and original text.
 */
public class DroneCommand implements ValueObject {

    private final DroneCommandType type;
    private final Map<String, Object> parameters;
    private final String originalText;
    private final int lineNumber;

    /**
     * Instantiates a new Drone command.
     *
     * @param type         the type
     * @param parameters   the parameters
     * @param originalText the original text
     * @param lineNumber   the line number
     */
    public DroneCommand(DroneCommandType type, Map<String, Object> parameters,
                        String originalText, int lineNumber) {
        this.type = type;
        this.parameters = parameters != null ? new HashMap<>(parameters) : new HashMap<>();
        this.originalText = originalText;
        this.lineNumber = lineNumber;
    }

    /**
     * Gets type.
     *
     * @return the type
     */
    public DroneCommandType getType() {
        return type;
    }

    /**
     * Gets parameters.
     *
     * @return the parameters
     */
    public Map<String, Object> getParameters() {
        return Collections.unmodifiableMap(parameters);
    }

    /**
     * Gets parameter.
     *
     * @param key the key
     * @return the parameter
     */
    public Object getParameter(String key) {
        return parameters.get(key);
    }

    /**
     * Has parameter boolean.
     *
     * @param key the key
     * @return the boolean
     */
    public boolean hasParameter(String key) {
        return parameters.containsKey(key);
    }

    /**
     * Gets original text.
     *
     * @return the original text
     */
    public String getOriginalText() {
        return originalText;
    }

    /**
     * Gets line number.
     *
     * @return the line number
     */
    public int getLineNumber() {
        return lineNumber;
    }

    /**
     * Gets the number of parameters for this command.
     *
     * @return the parameter count
     */
    public int getParameterCount() {
        return parameters.size();
    }

    /**
     * Checks if this command has the expected number of parameters.
     *
     * @param expectedCount the expected count
     * @return the boolean
     */
    public boolean hasParameterCount(int expectedCount) {
        return parameters.size() == expectedCount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DroneCommand)) return false;
        DroneCommand that = (DroneCommand) o;
        return lineNumber == that.lineNumber &&
                type == that.type &&
                Objects.equals(parameters, that.parameters) &&
                Objects.equals(originalText, that.originalText);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, parameters, originalText, lineNumber);
    }

    @Override
    public String toString() {
        return String.format("DroneCommand{type=%s, parameters=%s, line=%d}", 
                type, parameters, lineNumber);
    }
}
