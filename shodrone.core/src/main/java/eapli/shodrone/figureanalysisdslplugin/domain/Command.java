package eapli.shodrone.figureanalysisdslplugin.domain;

import eapli.framework.domain.model.ValueObject;
import lombok.Getter;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The type Command.
 */
@Getter
public class Command implements ValueObject {

    private final CommandType type;
    private final Map<String, Object> parameters;
    private final String originalText;

    /**
     * Instantiates a new Command.
     *
     * @param type         the type
     * @param parameters   the parameters
     * @param originalText the original text
     */
    public Command(CommandType type, Map<String, Object> parameters, String originalText) {
        this.type = type;
        this.parameters = parameters != null ? new HashMap<>(parameters) : new HashMap<>();
        this.originalText = originalText;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Command)) return false;
        Command command = (Command) o;
        return type == command.type &&
                Objects.equals(parameters, command.parameters) &&
                Objects.equals(originalText, command.originalText);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, parameters, originalText);
    }

    @Override
    public String toString() {
        return String.format("Command{type=%s, parameters=%s}", type, parameters);
    }
}