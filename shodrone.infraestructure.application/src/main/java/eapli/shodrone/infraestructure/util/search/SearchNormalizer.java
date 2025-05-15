package eapli.shodrone.infraestructure.util.search;

public class SearchNormalizer {
    public static String normalizeForSearch(String text) {
        if (text == null) {
            return null;
        }
        String normalized = java.text.Normalizer.normalize(text, java.text.Normalizer.Form.NFD);
        normalized = normalized.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        return normalized.toLowerCase();
    }
}
