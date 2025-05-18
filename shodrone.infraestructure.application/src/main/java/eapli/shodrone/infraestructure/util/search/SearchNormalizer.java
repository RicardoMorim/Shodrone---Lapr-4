package eapli.shodrone.infraestructure.util.search;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * The type Search normalizer.
 */
public class SearchNormalizer {
    /**
     * Normalize for search string.
     *
     * @param text the text
     * @return the string
     */
    public static String normalizeForSearch(String text) {
        if (text == null) {
            return null;
        }
        String normalized = java.text.Normalizer.normalize(text, java.text.Normalizer.Form.NFD);
        normalized = normalized.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        return normalized.toLowerCase();
    }

    /**
     * Gets keywords from query.
     *
     * @param keywordsQuery the keywords query
     * @return the keywords from query
     */
    public static List<String> getKeywordsFromQuery(String keywordsQuery) {
        if (keywordsQuery == null || keywordsQuery.isEmpty()) {
            return Collections.emptyList();
        }

        List<String> normalizedKeywords = Collections.emptyList();

        if (!keywordsQuery.trim().isEmpty()) {
            normalizedKeywords = Arrays.stream(keywordsQuery.split(","))
                    .map(String::trim)
                    .map(SearchNormalizer::normalizeForSearch)
                    .filter(kw -> kw != null && !kw.isEmpty())
                    .collect(Collectors.toList());
        }

        return normalizedKeywords;
    }
}
