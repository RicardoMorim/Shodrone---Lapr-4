package eapli.shodrone.dronelanguagedslplugin.domain;

import eapli.shodrone.figureanalysisdslplugin.domain.ValidationError;

import java.util.List;
import java.util.Set;

/**
 * Strategy interface for version-specific validation of drone DSL.
 * Each drone version (DroneOne, DroneTwo) has different capabilities and type systems.
 */
public interface DroneVersionStrategy {

    /**
     * Checks if the given type name is valid for this drone version.
     *
     * @param typeName the type name to validate
     * @return true if the type is supported by this drone version
     */
    boolean isValidType(String typeName);

    /**
     * Checks if the given function name is valid for this drone version.
     *
     * @param functionName the function name to validate
     * @return true if the function is supported by this drone version
     */
    boolean isValidFunction(String functionName);

    /**
     * Validates a function call with its arguments for this drone version.
     *
     * @param functionName the function being called
     * @param args         the arguments passed to the function
     * @param line         the line number for error reporting
     * @param column       the column number for error reporting
     * @return list of validation errors (empty if valid)
     */
    List<ValidationError> validateFunctionCall(String functionName, List<Object> args,
                                              int line, int column);

    /**
     * Gets the set of supported function names for this drone version.
     *
     * @return set of supported function names
     */
    Set<String> getSupportedFunctions();

    /**
     * Gets the set of supported type names for this drone version.
     *
     * @return set of supported type names
     */
    Set<String> getSupportedTypes();

    /**
     * Gets the expected version string for this drone type.
     *
     * @return the expected version string
     */
    String getExpectedVersion();

    /**
     * Gets the drone type this strategy handles.
     *
     * @return the drone type
     */
    DroneType getDroneType();

    /**
     * Validates that a variable type is compatible with the assigned value.
     *
     * @param typeName the declared type name
     * @param value    the assigned value
     * @param line     line number for error reporting
     * @param column   column number for error reporting
     * @return list of validation errors (empty if valid)
     */
    List<ValidationError> validateTypeAssignment(String typeName, Object value,
                                                int line, int column);
}
