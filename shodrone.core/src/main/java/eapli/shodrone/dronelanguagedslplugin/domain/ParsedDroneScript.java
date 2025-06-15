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

    /**
     * Instantiates a new Parsed drone script.
     *
     * @param droneType     the drone type
     * @param version       the version
     * @param commands      the commands
     * @param variables     the variables
     * @param variableTypes the variable types
     */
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

    /**
     * Gets drone type.
     *
     * @return the drone type
     */
    public DroneType getDroneType() {
        return droneType;
    }

    /**
     * Gets version.
     *
     * @return the version
     */
    public String getVersion() {
        return version;
    }

    /**
     * Gets commands.
     *
     * @return the commands
     */
    public List<DroneCommand> getCommands() {
        return Collections.unmodifiableList(commands);
    }

    /**
     * Gets variables.
     *
     * @return the variables
     */
    public Map<String, Object> getVariables() {
        return Collections.unmodifiableMap(variables);
    }

    /**
     * Gets variable types.
     *
     * @return the variable types
     */
    public Map<String, DroneVariableType> getVariableTypes() {
        return Collections.unmodifiableMap(variableTypes);
    }

    /**
     * Gets command count.
     *
     * @return the command count
     */
    public int getCommandCount() {
        return commands.size();
    }

    /**
     * Has commands boolean.
     *
     * @return the boolean
     */
    public boolean hasCommands() {
        return !commands.isEmpty();
    }

    /**
     * Has variable boolean.
     *
     * @param variableName the variable name
     * @return the boolean
     */
    public boolean hasVariable(String variableName) {
        return variables.containsKey(variableName);
    }

    /**
     * Gets variable.
     *
     * @param variableName the variable name
     * @return the variable
     */
    public Object getVariable(String variableName) {
        return variables.get(variableName);
    }

    /**
     * Gets variable type.
     *
     * @param variableName the variable name
     * @return the variable type
     */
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
