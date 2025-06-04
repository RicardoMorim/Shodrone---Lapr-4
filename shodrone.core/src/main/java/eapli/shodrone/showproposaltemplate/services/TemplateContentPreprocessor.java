package eapli.shodrone.showproposaltemplate.services;

import eapli.framework.domain.services.DomainService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service responsible for preprocessing template content to ensure
 * it's in the correct format for validation and storage.
 */
@DomainService
public class TemplateContentPreprocessor {

    private static final Logger LOGGER = LoggerFactory.getLogger(TemplateContentPreprocessor.class);

    /**
     * Preprocesses template content to normalize formatting and
     * ensure consistency.
     *
     * @param rawContent The raw template content
     * @return Preprocessed content ready for validation
     */
    public String preprocess(String rawContent) {
        if (rawContent == null || rawContent.trim().isEmpty()) {
            throw new IllegalArgumentException("Template content cannot be null or empty");
        }

        LOGGER.debug("Preprocessing template content with {} characters", rawContent.length());

        String processed = rawContent;

        // Normalize line endings
        processed = normalizeLineEndings(processed);

        // Ensure content ends with newline for ANTLR compatibility
        processed = ensureTrailingNewline(processed);

        // Clean up excessive blank lines while preserving structure
        processed = normalizeBlankLines(processed);

        // Remove trailing whitespace from each line
        processed = removeTrailingWhitespace(processed);

        LOGGER.debug("Preprocessing complete. Output has {} characters", processed.length());

        return processed;
    }

    private String normalizeLineEndings(String content) {
        // Convert all line endings to \n
        return content.replaceAll("\\r\\n|\\r", "\n");
    }

    private String ensureTrailingNewline(String content) {
        if (!content.endsWith("\n")) {
            content = content + "\n";
        }
        return content;
    }

    private String normalizeBlankLines(String content) {
        // Replace multiple consecutive blank lines with maximum of 2
        return content.replaceAll("\\n{4,}", "\n\n\n");
    }

    private String removeTrailingWhitespace(String content) {
        String[] lines = content.split("\n");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < lines.length; i++) {
            String line = lines[i];

            // Remove trailing whitespace but preserve leading whitespace for formatting
            line = line.replaceAll("\\s+$", "");

            result.append(line);
            if (i < lines.length - 1) {
                result.append("\n");
            }
        }

        return result.toString();
    }
}