package eapli.shodrone.showproposaltemplate.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TemplateContentTest {

    @Test
    void valueOf_validContent_shouldCreateInstance() {
        String validContent = "Hello [customerName], this is your proposal.";
        TemplateContent templateContent = TemplateContent.valueOf(validContent);
        assertNotNull(templateContent);
        assertEquals(validContent, templateContent.content());
    }

    @Test
    void valueOf_nullContent_shouldThrowIllegalArgumentException() {
        assertThrows(NullPointerException.class, () -> TemplateContent.valueOf(null));
    }

    @Test
    void valueOf_emptyContent_shouldThrowIllegalArgumentException() {
        // Assuming templates cannot be empty. If they can, this test should change.
        assertThrows(IllegalArgumentException.class, () -> TemplateContent.valueOf(""));
    }

    @Test
    void valueOf_blankContent_shouldThrowIllegalArgumentException() {
        // Assuming templates cannot be just whitespace.
        assertThrows(IllegalArgumentException.class, () -> TemplateContent.valueOf("   "));
    }

    @Test
    void equals_sameInstance_shouldReturnTrue() {
        TemplateContent content1 = TemplateContent.valueOf("Some content");
        assertEquals(content1, content1);
    }

    @Test
    void equals_differentInstancesSameValue_shouldReturnTrue() {
        TemplateContent content1 = TemplateContent.valueOf("Some content");
        TemplateContent content2 = TemplateContent.valueOf("Some content");
        assertEquals(content1, content2);
    }

    @Test
    void equals_differentValues_shouldReturnFalse() {
        TemplateContent content1 = TemplateContent.valueOf("Some content");
        TemplateContent content2 = TemplateContent.valueOf("Other content");
        assertNotEquals(content1, content2);
    }

    @Test
    void equals_nullObject_shouldReturnFalse() {
        TemplateContent content1 = TemplateContent.valueOf("Some content");
        assertNotEquals(null, content1);
    }

    @Test
    void equals_differentClass_shouldReturnFalse() {
        TemplateContent content1 = TemplateContent.valueOf("Some content");
        assertNotEquals("Some content", content1);
    }

    @Test
    void hashCode_sameValue_shouldBeEqual() {
        TemplateContent content1 = TemplateContent.valueOf("Some content");
        TemplateContent content2 = TemplateContent.valueOf("Some content");
        assertEquals(content1.hashCode(), content2.hashCode());
    }

    @Test
    void hashCode_differentValue_shouldLikelyBeDifferent() {
        TemplateContent content1 = TemplateContent.valueOf("Some content");
        TemplateContent content2 = TemplateContent.valueOf("Other content");
        assertNotEquals(content1.hashCode(), content2.hashCode());
    }

    @Test
    void toString_shouldReturnContent() {
        String validContent = "Content for toString test.";
        TemplateContent templateContent = TemplateContent.valueOf(validContent);
        assertEquals(validContent, templateContent.toString());
    }

    @Test
    void content_getter_shouldReturnCorrectContent() {
        String validContent = "Getter test content.";
        TemplateContent templateContent = TemplateContent.valueOf(validContent);
        assertEquals(validContent, templateContent.content());
    }
}