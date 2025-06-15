package eapli.shodrone.figureanalysisdslplugin.domain;

public enum ErrorType {
    SYNTAX_ERROR("Syntax Error"),
    SEMANTIC_ERROR("Semantic Error"),
    MISSING_PARAMETER("Missing Parameter"),
    INVALID_COMMAND("Invalid Command"),
    TYPE_MISMATCH("Type Mismatch"),
    EVALUATION_ERROR("Invalid Evaluation"),
    VERSION_MISMATCH("Version Mismatch"),
    INVALID_VARIABLE_TYPE("Invalid Variable Type"),
    UNSUPPORTED_FUNCTION("Unsupported Function"),
    INVALID_PARAMETER_COUNT("Invalid Parameter Count"),
    INVALID_DRONE_TYPE("Invalid Drone Type"),
    UNDEFINED_VARIABLE("Undefined Variable");

    private final String description;

    ErrorType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}