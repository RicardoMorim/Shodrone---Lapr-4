package eapli.shodrone.dslplugin.domain;

import eapli.framework.domain.model.ValueObject;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Command implements ValueObject {

    private final CommandType type;
    private final Map<String, Object> parameters;
    private final String originalText;

    public Command(CommandType type, Map<String, Object> parameters, String originalText) {
        this.type = type;
        this.parameters = parameters != null ? new HashMap<>(parameters) : new HashMap<>();
        this.originalText = originalText;
    }

    public CommandType getType() {
        return type;
    }

    public Map<String, Object> getParameters() {
        return Collections.unmodifiableMap(parameters);
    }

    public String getOriginalText() {
        return originalText;
    }

    public Object getParameter(String key) {
        return parameters.get(key);
    }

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