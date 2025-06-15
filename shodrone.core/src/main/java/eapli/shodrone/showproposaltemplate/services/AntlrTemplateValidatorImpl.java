package eapli.shodrone.showproposaltemplate.services;

import eapli.shodrone.showproposaltemplate.domain.TemplateContent;
import eapli.shodrone.showproposaltemplate.domain.ValidationResult;
import lapr4.g4.generated.proposal.show_proposalLexer;
import lapr4.g4.generated.proposal.show_proposalParser;
import org.antlr.v4.runtime.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The type Antlr template validator.
 */
public class AntlrTemplateValidatorImpl implements TemplateValidator {

    @Override
    public ValidationResult validate(TemplateContent templateContent) {
        String content = templateContent.content();
        // Ensure content ends with a newline if it doesn't already
        if (!content.endsWith("\n") && !content.endsWith("\r\n")) {
            content = content + "\n";
        }

        CharStream input = CharStreams.fromString(content);
        show_proposalLexer lexer = new show_proposalLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        show_proposalParser parser = new show_proposalParser(tokens);

        SyntaxErrorListener errorListener = new SyntaxErrorListener();
        parser.removeErrorListeners();
        parser.addErrorListener(errorListener);

        parser.start();

        List<String> errors = errorListener.getSyntaxErrors();
        if (errors.isEmpty()) {
            return ValidationResult.success();
        } else {
            return ValidationResult.failure(errors);
        }
    }

    private static class SyntaxErrorListener extends BaseErrorListener {
        private final List<String> syntaxErrors = new ArrayList<>();

        /**
         * Gets syntax errors.
         *
         * @return the syntax errors
         */
        public List<String> getSyntaxErrors() {
            return Collections.unmodifiableList(syntaxErrors);
        }

        @Override
        public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line,
                int charPositionInLine, String msg, RecognitionException e) {
            String error = String.format("Error at line %d:%d - %s", line, charPositionInLine, msg);
            syntaxErrors.add(error);
        }
    }
}