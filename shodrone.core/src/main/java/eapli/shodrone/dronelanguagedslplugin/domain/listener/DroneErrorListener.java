package eapli.shodrone.dronelanguagedslplugin.domain.listener;

import eapli.shodrone.figureanalysisdslplugin.domain.ErrorType;
import eapli.shodrone.figureanalysisdslplugin.domain.ValidationError;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.Token;

import java.util.List;

/**
 * The type Drone error listener.
 */
public class DroneErrorListener extends BaseErrorListener {
    private final List<ValidationError> errors;

    /**
     * Instantiates a new Drone error listener.
     *
     * @param errors the errors
     */
    public DroneErrorListener(List<ValidationError> errors) {
        this.errors = errors;
    }

    @Override
    public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                            int line, int charPositionInLine, String msg, RecognitionException e) {

        String enhancedMessage = enhanceErrorMessage(msg, offendingSymbol, line);
        errors.add(new ValidationError(line, charPositionInLine, enhancedMessage, ErrorType.SYNTAX_ERROR));
    }

    private String enhanceErrorMessage(String originalMsg, Object offendingSymbol, int line) {
        if (originalMsg.contains("expecting") && originalMsg.contains("Position")) {
            return "Syntax error: It looks like you're trying to declare a variable in the middle of instructions. " +
                    "All variable declarations must come before any function calls. " +
                    "Move your 'Position' declaration to the top of the file after the version line.";
        }

        if (originalMsg.contains("mismatched input") && offendingSymbol instanceof Token) {
            Token token = (Token) offendingSymbol;
            String tokenText = token.getText();

            if (tokenText.matches("[a-zA-Z][a-zA-Z0-9_]*")) {
                return String.format("Undefined variable '%s'. Make sure you declare it before using it. " +
                        "Example: 'Position %s = (0, 0, 0);'", tokenText, tokenText);
            }
        }

        return originalMsg; // Return original if no enhancement possible
    }
}