package eapli.shodrone.figureanalysisdslplugin.domain.visitor;

import java.util.Map;
import java.util.HashMap;

/**
 * Helper class for DSL type inference based on your workspace grammar patterns.
 */
public class TypeInferenceHelper {

    private static final Map<String, String> TYPE_PATTERNS = new HashMap<>();

    static {
        // Initialize patterns based on your actual DSL grammar and examples

        // Geometric shapes (from your figure grammar) - exact matches
        TYPE_PATTERNS.put("line", "Line");
        TYPE_PATTERNS.put("rectangle", "Rectangle");
        TYPE_PATTERNS.put("circle", "Circle");
        TYPE_PATTERNS.put("circumference", "Circumference");

        // Position-related
        TYPE_PATTERNS.put("pos", "Position");
        TYPE_PATTERNS.put("position", "Position");
        TYPE_PATTERNS.put("axis", "Position"); // zAxis, yAxis are Position types

        // Movement-related
        TYPE_PATTERNS.put("velocity", "Velocity");
        TYPE_PATTERNS.put("vel", "Velocity");
        TYPE_PATTERNS.put("speed", "Velocity");

        // Distance-related
        TYPE_PATTERNS.put("distance", "Distance");
        TYPE_PATTERNS.put("dist", "Distance");
        TYPE_PATTERNS.put("length", "Distance");
        TYPE_PATTERNS.put("lenght", "Distance"); // Handle common typo
        TYPE_PATTERNS.put("radius", "Distance");

        // Drone-related
        TYPE_PATTERNS.put("drone", "DroneType");

        // REMOVED: Don't infer Angle type automatically to avoid false positives
        // Angular velocity is still Velocity type
        TYPE_PATTERNS.put("rot", "Velocity"); // rotVelocity is Velocity type

        // Color-related
        TYPE_PATTERNS.put("color", "Color");
        TYPE_PATTERNS.put("colour", "Color");

        // Boolean-related
        TYPE_PATTERNS.put("bool", "Boolean");
        TYPE_PATTERNS.put("flag", "Boolean");
    }

    /**
     * Infers type from variable name using patterns from your DSL examples.
     *
     * @param variableName the variable name
     * @return the string
     */
    public static String inferTypeFromName(String variableName) {
        String lowerName = variableName.toLowerCase();

        // Check for exact matches first (most reliable)
        switch (lowerName) {
            case "line" -> {
                return "Line";
            }
            case "rectangle" -> {
                return "Rectangle";
            }
            case "circle" -> {
                return "Circle";
            }
            case "circumference" -> {
                return "Circumference";
            }
        }

        // Check for patterns with 'a' prefix (common in your examples)
        if (lowerName.startsWith("a") && lowerName.length() > 1) {
            String withoutPrefix = lowerName.substring(1);

            // Check exact geometric shape matches - be very specific
            if (withoutPrefix.equals("line")) return "Line";
            if (withoutPrefix.equals("rectangle")) return "Rectangle";
            if (withoutPrefix.equals("circle")) return "Circle";
            if (withoutPrefix.equals("circumference")) return "Circumference";

            // Check other specific patterns
            if (withoutPrefix.equals("pos") || withoutPrefix.equals("position")) return "Position";
            if (withoutPrefix.equals("velocity") || withoutPrefix.equals("vel")) return "Velocity";
            if (withoutPrefix.equals("length") || withoutPrefix.equals("lenght")) return "Distance";
            if (withoutPrefix.equals("radius")) return "Distance";
            if (withoutPrefix.startsWith("drone")) return "DroneType";
        }

        // Be very conservative with contains() checks to avoid false positives
        // Only check for very specific, unambiguous patterns
        if (lowerName.contains("velocity") && !lowerName.contains("angle")) return "Velocity";
        if (lowerName.contains("distance")) return "Distance";
        if (lowerName.contains("position")) return "Position";
        if (lowerName.contains("drone")) return "DroneType";

        return null; // Cannot infer type - safer to return null than guess wrong
    }

    /**
     * Validates if a function is compatible with a given type based on your grammar.
     *
     * @param objectType   the object type
     * @param functionName the function name
     * @return the boolean
     */
    public static boolean isFunctionValidForType(String objectType, String functionName) {
        return switch (objectType) {
            case "DroneType" -> isDroneFunctionValid(functionName);
            case "Line", "Rectangle", "Circle", "Circumference" -> isGeometricShapeFunctionValid(functionName);
            case "Position", "Distance", "Velocity", "Boolean" -> false; // These types don't have methods
            default -> false;
        };
    }

    private static boolean isDroneFunctionValid(String functionName) {
        String[] validFunctions = {
                "takeOff", "land", "move", "movePath", "moveCircle", "hoover",
                "lightsOn", "lightsOff", "blink"
        };

        return isInArray(functionName, validFunctions);
    }

    private static boolean isGeometricShapeFunctionValid(String functionName) {
        String[] validFunctions = {
                "lightsOn", "lightsOff", "move", "rotate", "pause", "movePos"
        };

        return isInArray(functionName, validFunctions);
    }

    /**
     * Is in array boolean.
     *
     * @param value the value
     * @param array the array
     * @return the boolean
     */
    static boolean isInArray(String value, String[] array) {
        for (String item : array) {
            if (item.equalsIgnoreCase(value)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Gets expected argument count for a function (based on your examples).
     *
     * @param functionName the function name
     * @return the expected argument count
     */
    public static int getExpectedArgumentCount(String functionName) {
        switch (functionName.toLowerCase()) {
            case "move":
                return 3; // position, duration, velocity
            case "rotate":
                return 4; // center, axis, angle, velocity
            case "lightson":
                return 1; // color (optional)
            case "lightsoff":
                return 0;
            case "pause":
                return 1; // duration
            case "movepos":
                return 2; // position, velocity
            default:
                return -1; // Unknown function
        }
    }
}