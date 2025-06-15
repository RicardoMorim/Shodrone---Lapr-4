package eapli.shodrone.showproposaltemplate.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Template name test.
 */
class TemplateNameTest {

    /**
     * Value of valid name should create instance.
     */
    @Test
    void valueOf_validName_shouldCreateInstance() {
        String validName = "standard-en";
        TemplateName templateName = TemplateName.valueOf(validName);
        assertNotNull(templateName);
        assertEquals(validName, templateName.name());
    }

    /**
     * Value of null name should throw illegal argument exception.
     */
    @Test
    void valueOf_nullName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> TemplateName.valueOf(null));
    }

    /**
     * Value of empty name should throw illegal argument exception.
     */
    @Test
    void valueOf_emptyName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> TemplateName.valueOf(""));
    }

    /**
     * Value of blank name should throw illegal argument exception.
     */
    @Test
    void valueOf_blankName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> TemplateName.valueOf("   "));
    }

    /**
     * Value of name too long should throw illegal argument exception.
     */
    @Test
    void valueOf_nameTooLong_shouldThrowIllegalArgumentException() {
        // Assuming a max length, e.g., 50 characters for this test
        String longName = "a".repeat(51);
        assertThrows(IllegalArgumentException.class, () -> TemplateName.valueOf(longName));
    }

    /**
     * Value of name with invalid characters should throw illegal argument exception.
     */
    @Test
    void valueOf_nameWithInvalidCharacters_shouldThrowIllegalArgumentException() {
        // Assuming names should be alphanumeric with hyphens/underscores
        assertThrows(IllegalArgumentException.class, () -> TemplateName.valueOf("standard en!"));
        assertThrows(IllegalArgumentException.class, () -> TemplateName.valueOf("standard/en"));
    }


    /**
     * Equals same instance should return true.
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        TemplateName name1 = TemplateName.valueOf("template-a");
        assertEquals(name1, name1);
    }

    /**
     * Equals different instances same value should return true.
     */
    @Test
    void equals_differentInstancesSameValue_shouldReturnTrue() {
        TemplateName name1 = TemplateName.valueOf("template-a");
        TemplateName name2 = TemplateName.valueOf("template-a");
        assertEquals(name1, name2);
    }

    /**
     * Equals different values should return false.
     */
    @Test
    void equals_differentValues_shouldReturnFalse() {
        TemplateName name1 = TemplateName.valueOf("template-a");
        TemplateName name2 = TemplateName.valueOf("template-b");
        assertNotEquals(name1, name2);
    }

    /**
     * Equals null object should return false.
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        TemplateName name1 = TemplateName.valueOf("template-a");
        assertNotEquals(null, name1);
    }

    /**
     * Equals different class should return false.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        TemplateName name1 = TemplateName.valueOf("template-a");
        assertNotEquals("template-a", name1);
    }

    /**
     * Hash code same value should be equal.
     */
    @Test
    void hashCode_sameValue_shouldBeEqual() {
        TemplateName name1 = TemplateName.valueOf("template-a");
        TemplateName name2 = TemplateName.valueOf("template-a");
        assertEquals(name1.hashCode(), name2.hashCode());
    }

    /**
     * Hash code different value should likely be different.
     */
    @Test
    void hashCode_differentValue_shouldLikelyBeDifferent() {
        TemplateName name1 = TemplateName.valueOf("template-a");
        TemplateName name2 = TemplateName.valueOf("template-b");
        assertNotEquals(name1.hashCode(), name2.hashCode());
    }

    /**
     * To string should return name.
     */
    @Test
    void toString_shouldReturnName() {
        String validName = "my-template_01";
        TemplateName templateName = TemplateName.valueOf(validName);
        assertEquals(validName, templateName.toString());
    }

    /**
     * Name getter should return correct name.
     */
    @Test
    void name_getter_shouldReturnCorrectName() {
        String validName = "getter-test";
        TemplateName templateName = TemplateName.valueOf(validName);
        assertEquals(validName, templateName.name());
    }
}