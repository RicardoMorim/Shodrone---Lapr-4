package eapli.shodrone.figure.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Keyword test.
 */
class KeywordTest {

    /**
     * Ensure keyword cannot be null.
     */
    @Test
    void ensureKeywordCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> new Keyword(null));
    }

    /**
     * Ensure keyword cannot be empty.
     */
    @Test
    void ensureKeywordCannotBeEmpty() {
        assertThrows(IllegalArgumentException.class, () -> new Keyword(""));
        // Test with only spaces, which should also be considered empty after trim if Preconditions.nonEmpty checks after trim.
        // Keyword constructor trims first, then Preconditions.nonEmpty. So " " becomes "" which is then rejected.
        assertThrows(IllegalArgumentException.class, () -> new Keyword("   "));
    }

    /**
     * Ensure valid keyword is accepted.
     */
    @Test
    void ensureValidKeywordIsAccepted() {
        String validKeyword = "ValidKeyword";
        Keyword keyword = new Keyword(validKeyword);
        assertEquals(validKeyword, keyword.getValue());
    }

    /**
     * Ensure keyword is trimmed.
     */
    @Test
    void ensureKeywordIsTrimmed() {
        String keywordWithSpaces = "  TrimmedKeyword  ";
        String expectedKeyword = "TrimmedKeyword";
        Keyword keyword = new Keyword(keywordWithSpaces);
        assertEquals(expectedKeyword, keyword.getValue());
    }

    /**
     * Ensure value of creates valid keyword.
     */
    @Test
    void ensureValueOfCreatesValidKeyword() {
        String validKeyword = "KeywordFromValueOff";
        Keyword keyword = Keyword.valueOf(validKeyword);
        assertEquals(validKeyword, keyword.getValue());
    }

    /**
     * Ensure value of trims keyword.
     */
    @Test
    void ensureValueOfTrimsKeyword() {
        String keywordWithSpaces = "  Trimmed ValueOf  ";
        String expectedKeyword = "Trimmed ValueOf";
        Keyword keyword = Keyword.valueOf(keywordWithSpaces);
        assertEquals(expectedKeyword, keyword.getValue());
    }

    /**
     * Test to string.
     */
    @Test
    void testToString() {
        String validKeyword = "TestToString";
        Keyword keyword = new Keyword(validKeyword);
        assertEquals(validKeyword, keyword.toString());
    }

    /**
     * Test equals and hash code.
     */
    @Test
    void testEqualsAndHashCode() {
        Keyword keyword1 = new Keyword("Identical");
        Keyword keyword2 = new Keyword(" Identical "); // Will be trimmed to "Identical"
        Keyword keyword3 = new Keyword("Different");

        assertEquals(keyword1, keyword2);
        assertNotEquals(keyword1, keyword3);
        assertEquals(keyword1.hashCode(), keyword2.hashCode());
        assertNotEquals(keyword1.hashCode(), keyword3.hashCode());

        assertNotEquals(keyword1, null);
        assertNotEquals(keyword1, new Object());
    }

    /**
     * Test equals with same instance.
     */
    @Test
    void testEqualsWithSameInstance() {
        Keyword keyword1 = new Keyword("Identical");
        assertEquals(keyword1, keyword1);
    }

    /**
     * Test compare to.
     */
    @Test
    void testCompareTo() {
        Keyword keyword1 = new Keyword("Alpha");
        Keyword keyword2 = new Keyword("Beta");
        Keyword keyword3 = new Keyword(" Alpha "); // Will be trimmed

        assertTrue(keyword1.compareTo(keyword2) < 0);
        assertTrue(keyword2.compareTo(keyword1) > 0);
        assertEquals(0, keyword1.compareTo(keyword3));
    }


}