package eapli.shodrone.figureanalysisdslplugin.domain;

import eapli.framework.domain.model.ValueObject;

import java.util.*;

/**
 * The type Parsed figure.
 */
public class ParsedFigure implements ValueObject {

    private final String figureName;
    private final String version;
    private final List<Command> commands;
    private final Map<String, Object> variables;

    /**
     * Instantiates a new Parsed figure.
     *
     * @param figureName the figure name
     * @param version    the version
     * @param commands   the commands
     * @param variables  the variables
     */
    public ParsedFigure(String figureName, String version, List<Command> commands, Map<String, Object> variables) {
        this.figureName = figureName;
        this.version = version;
        this.commands = commands != null ? new ArrayList<>(commands) : new ArrayList<>();
        this.variables = variables != null ? new HashMap<>(variables) : new HashMap<>();
    }

    /**
     * Gets figure name.
     *
     * @return the figure name
     */
    public String getFigureName() {
        return figureName;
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
    public List<Command> getCommands() {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ParsedFigure)) return false;
        ParsedFigure that = (ParsedFigure) o;
        return Objects.equals(figureName, that.figureName) &&
                Objects.equals(version, that.version) &&
                Objects.equals(commands, that.commands) &&
                Objects.equals(variables, that.variables);
    }

    @Override
    public int hashCode() {
        return Objects.hash(figureName, version, commands, variables);
    }
}