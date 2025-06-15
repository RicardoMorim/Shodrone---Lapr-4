package eapli.shodrone.figureanalysisdslplugin.domain;

/**
 * The enum Error type.
 */
public enum ErrorType {
    /**
     * The Syntax error.
     */
    SYNTAX_ERROR("Syntax Error"),
    /**
     * The Semantic error.
     */
    SEMANTIC_ERROR("Semantic Error"),
    /**
     * The Missing parameter.
     */
    MISSING_PARAMETER("Missing Parameter"),
    /**
     * The Invalid command.
     */
    INVALID_COMMAND("Invalid Command"),
    /**
     * The Type mismatch.
     */
    TYPE_MISMATCH("Type Mismatch"),
    /**
     * The Evaluation error.
     */
    EVALUATION_ERROR("Invalid Evaluation"),
    /**
     * The Version mismatch.
     */
    VERSION_MISMATCH("Version Mismatch"),
    /**
     * The Invalid variable type.
     */
    INVALID_VARIABLE_TYPE("Invalid Variable Type"),
    /**
     * The Unsupported function.
     */
    UNSUPPORTED_FUNCTION("Unsupported Function"),
    /**
     * The Invalid parameter count.
     */
    INVALID_PARAMETER_COUNT("Invalid Parameter Count"),
    /**
     * The Invalid drone type.
     */
    INVALID_DRONE_TYPE("Invalid Drone Type"),
    /**
     * The Undefined variable.
     */
    UNDEFINED_VARIABLE("Undefined Variable");

    private final String description;

    ErrorType(String description) {
        this.description = description;
    }

    /**
     * Gets description.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }
}