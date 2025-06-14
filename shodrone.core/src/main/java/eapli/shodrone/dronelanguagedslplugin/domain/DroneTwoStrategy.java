package eapli.shodrone.dronelanguagedslplugin.domain;

import eapli.shodrone.figureanalysisdslplugin.domain.ErrorType;
import eapli.shodrone.figureanalysisdslplugin.domain.ValidationError;

import java.util.*;

/**
 * Strategy implementation for DroneTwo version validation.
 * DroneTwo supports Point type (instead of Position) and extended function set including moveCircle.
 */
public class DroneTwoStrategy implements DroneVersionStrategy {

    private static final Set<String> SUPPORTED_TYPES = Set.of(
            "Point", "Vector", "LinearVelocity", "AngularVelocity", "Distance", "Time"
    );

    private static final Set<String> SUPPORTED_FUNCTIONS = Set.of(
            "takeOff", "land", "move", "movePath", "moveCircle", "hoover", "lightsOn", "lightsOff"
    );

    @Override
    public boolean isValidType(String typeName) {
        return SUPPORTED_TYPES.contains(typeName);
    }

    @Override
    public boolean isValidFunction(String functionName) {
        return SUPPORTED_FUNCTIONS.contains(functionName);
    }

    @Override
    public List<ValidationError> validateFunctionCall(String functionName, List<Object> args, 
                                                     int line, int column) {
        List<ValidationError> errors = new ArrayList<>();

        if (!isValidFunction(functionName)) {
            errors.add(new ValidationError(line, column, 
                    "Function '" + functionName + "' is not supported in DroneTwo", 
                    ErrorType.INVALID_COMMAND));
            return errors;
        }

        // Validate argument counts and types for each function
        switch (functionName) {
            case "takeOff":
                if (args.size() != 2) {
                    errors.add(new ValidationError(line, column,
                            "takeOff requires exactly 2 arguments: <height>, <velocity>",
                            ErrorType.MISSING_PARAMETER));
                }
                break;
            case "land":
                if (args.size() != 1) {
                    errors.add(new ValidationError(line, column,
                            "land requires exactly 1 argument: <velocity>",
                            ErrorType.MISSING_PARAMETER));
                }
                break;
            case "move":
                if (args.size() != 2 && args.size() != 3) {
                    errors.add(new ValidationError(line, column,
                            "move requires 2 or 3 arguments: <point/vector>, <velocity> [, <duration>]",
                            ErrorType.MISSING_PARAMETER));
                }
                break;
            case "movePath":
                if (args.size() != 2) {
                    errors.add(new ValidationError(line, column,
                            "movePath requires exactly 2 arguments: <array of points>, <velocity>",
                            ErrorType.MISSING_PARAMETER));
                }
                break;
            case "moveCircle":
                if (args.size() != 3) {
                    errors.add(new ValidationError(line, column,
                            "moveCircle requires exactly 3 arguments: <center point>, <angle/duration>, <angular velocity>",
                            ErrorType.MISSING_PARAMETER));
                }
                break;
            case "hoover":
                if (args.size() != 1) {
                    errors.add(new ValidationError(line, column,
                            "hoover requires exactly 1 argument: <time>",
                            ErrorType.MISSING_PARAMETER));
                }
                break;
            case "lightsOn":
                if (args.size() != 1) {
                    errors.add(new ValidationError(line, column,
                            "lightsOn requires exactly 1 argument: <color> in DroneTwo",
                            ErrorType.MISSING_PARAMETER));
                }
                break;
            case "lightsOff":
                if (args.size() != 0) {
                    errors.add(new ValidationError(line, column,
                            "lightsOff takes no arguments",
                            ErrorType.MISSING_PARAMETER));
                }
                break;
            case "blink":
                // DroneTwo doesn't support blink
                errors.add(new ValidationError(line, column,
                        "blink function is not available in DroneTwo",
                        ErrorType.INVALID_COMMAND));
                break;
        }

        return errors;
    }

    @Override
    public Set<String> getSupportedFunctions() {
        return new HashSet<>(SUPPORTED_FUNCTIONS);
    }

    @Override
    public Set<String> getSupportedTypes() {
        return new HashSet<>(SUPPORTED_TYPES);
    }

    @Override
    public String getExpectedVersion() {
        return "0.666";
    }

    @Override
    public DroneType getDroneType() {
        return DroneType.DRONE_TWO;
    }

    @Override
    public List<ValidationError> validateTypeAssignment(String typeName, Object value, 
                                                       int line, int column) {
        List<ValidationError> errors = new ArrayList<>();

        if (!isValidType(typeName)) {
            errors.add(new ValidationError(line, column,
                    "Type '" + typeName + "' is not supported in DroneTwo",
                    ErrorType.TYPE_MISMATCH));
        }

        
        return errors;
    }
}
