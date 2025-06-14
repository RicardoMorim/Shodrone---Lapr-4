package eapli.shodrone.figureanalysisdslplugin.domain;

import eapli.framework.domain.model.ValueObject;

import java.util.*;

public class ParsedFigure implements ValueObject {

    private final String figureName;
    private final String version;
    private final List<Command> commands;
    private final Map<String, Object> variables;

    public ParsedFigure(String figureName, String version, List<Command> commands, Map<String, Object> variables) {
        this.figureName = figureName;
        this.version = version;
        this.commands = commands != null ? new ArrayList<>(commands) : new ArrayList<>();
        this.variables = variables != null ? new HashMap<>(variables) : new HashMap<>();
    }

    public String getFigureName() {
        return figureName;
    }

    public String getVersion() {
        return version;
    }

    public List<Command> getCommands() {
        return Collections.unmodifiableList(commands);
    }

    public Map<String, Object> getVariables() {
        return Collections.unmodifiableMap(variables);
    }

    public int getCommandCount() {
        return commands.size();
    }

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