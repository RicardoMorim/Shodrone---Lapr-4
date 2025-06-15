package eapli.shodrone.showproposaltemplate.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Template content test.
 */
class TemplateContentTest {

    /**
     * Value of valid content should create instance.
     */
    @Test
    void valueOf_validContent_shouldCreateInstance() {
        String validContent = "Hello [customerName], this is your proposal.";
        TemplateContent templateContent = TemplateContent.valueOf(validContent);
        assertNotNull(templateContent);
        assertEquals(validContent, templateContent.content());
    }

    /**
     * Value of null content should throw illegal argument exception.
     */
    @Test
    void valueOf_nullContent_shouldThrowIllegalArgumentException() {
        assertThrows(NullPointerException.class, () -> TemplateContent.valueOf(null));
    }

    /**
     * Value of empty content should throw illegal argument exception.
     */
    @Test
    void valueOf_emptyContent_shouldThrowIllegalArgumentException() {
        // Assuming templates cannot be empty. If they can, this test should change.
        assertThrows(IllegalArgumentException.class, () -> TemplateContent.valueOf(""));
    }

    /**
     * Value of blank content should throw illegal argument exception.
     */
    @Test
    void valueOf_blankContent_shouldThrowIllegalArgumentException() {
        // Assuming templates cannot be just whitespace.
        assertThrows(IllegalArgumentException.class, () -> TemplateContent.valueOf("   "));
    }

    /**
     * Equals same instance should return true.
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        TemplateContent content1 = TemplateContent.valueOf("Some content");
        assertEquals(content1, content1);
    }

    /**
     * Equals different instances same value should return true.
     */
    @Test
    void equals_differentInstancesSameValue_shouldReturnTrue() {
        TemplateContent content1 = TemplateContent.valueOf("Some content");
        TemplateContent content2 = TemplateContent.valueOf("Some content");
        assertEquals(content1, content2);
    }

    /**
     * Equals different values should return false.
     */
    @Test
    void equals_differentValues_shouldReturnFalse() {
        TemplateContent content1 = TemplateContent.valueOf("Some content");
        TemplateContent content2 = TemplateContent.valueOf("Other content");
        assertNotEquals(content1, content2);
    }

    /**
     * Equals null object should return false.
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        TemplateContent content1 = TemplateContent.valueOf("Some content");
        assertNotEquals(null, content1);
    }

    /**
     * Equals different class should return false.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        TemplateContent content1 = TemplateContent.valueOf("Some content");
        assertNotEquals("Some content", content1);
    }

    /**
     * Hash code same value should be equal.
     */
    @Test
    void hashCode_sameValue_shouldBeEqual() {
        TemplateContent content1 = TemplateContent.valueOf("Some content");
        TemplateContent content2 = TemplateContent.valueOf("Some content");
        assertEquals(content1.hashCode(), content2.hashCode());
    }

    /**
     * Hash code different value should likely be different.
     */
    @Test
    void hashCode_differentValue_shouldLikelyBeDifferent() {
        TemplateContent content1 = TemplateContent.valueOf("Some content");
        TemplateContent content2 = TemplateContent.valueOf("Other content");
        assertNotEquals(content1.hashCode(), content2.hashCode());
    }

    /**
     * To string should return content.
     */
    @Test
    void toString_shouldReturnContent() {
        String validContent = "Content for toString test.";
        TemplateContent templateContent = TemplateContent.valueOf(validContent);
        assertEquals(validContent, templateContent.toString());
    }

    /**
     * Content getter should return correct content.
     */
    @Test
    void content_getter_shouldReturnCorrectContent() {
        String validContent = "Getter test content.";
        TemplateContent templateContent = TemplateContent.valueOf(validContent);
        assertEquals(validContent, templateContent.content());
    }
}