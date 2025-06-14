package eapli.shodrone.dronelanguagedslplugin.domain;

import eapli.framework.domain.model.ValueObject;

import java.util.*;

/**
 * Value object representing a parsed drone script.
 * Contains the drone type, version, commands, and variables from the parsed DSL.
 */
public class ParsedDroneScript implements ValueObject {

    private final DroneType droneType;
    private final String version;
    private final List<DroneCommand> commands;
    private final Map<String, Object> variables;
    private final Map<String, DroneVariableType> variableTypes;

    public ParsedDroneScript(DroneType droneType, String version, 
                             List<DroneCommand> commands, 
                             Map<String, Object> variables,
                             Map<String, DroneVariableType> variableTypes) {
        this.droneType = droneType;
        this.version = version;
        this.commands = commands != null ? new ArrayList<>(commands) : new ArrayList<>();
        this.variables = variables != null ? new HashMap<>(variables) : new HashMap<>();
        this.variableTypes = variableTypes != null ? new HashMap<>(variableTypes) : new HashMap<>();
    }

    public DroneType getDroneType() {
        return droneType;
    }

    public String getVersion() {
        return version;
    }

    public List<DroneCommand> getCommands() {
        return Collections.unmodifiableList(commands);
    }

    public Map<String, Object> getVariables() {
        return Collections.unmodifiableMap(variables);
    }

    public Map<String, DroneVariableType> getVariableTypes() {
        return Collections.unmodifiableMap(variableTypes);
    }

    public int getCommandCount() {
        return commands.size();
    }

    public boolean hasCommands() {
        return !commands.isEmpty();
    }

    public boolean hasVariable(String variableName) {
        return variables.containsKey(variableName);
    }

    public Object getVariable(String variableName) {
        return variables.get(variableName);
    }

    public DroneVariableType getVariableType(String variableName) {
        return variableTypes.get(variableName);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ParsedDroneScript)) return false;
        ParsedDroneScript that = (ParsedDroneScript) o;
        return droneType == that.droneType &&
                Objects.equals(version, that.version) &&
                Objects.equals(commands, that.commands) &&
                Objects.equals(variables, that.variables) &&
                Objects.equals(variableTypes, that.variableTypes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(droneType, version, commands, variables, variableTypes);
    }

    @Override
    public String toString() {
        return String.format("ParsedDroneScript[type=%s, version=%s, commands=%d, variables=%d]",
                droneType, version, commands.size(), variables.size());
    }
}
