package eapli.shodrone.showproposaltemplate.domain;

import eapli.shodrone.showproposaltemplate.services.AntlrTemplateValidatorImpl;
import eapli.shodrone.showproposaltemplate.services.TemplateValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * The type Proposal template test.
 */
class ProposalTemplateTest {

    private TemplateName name;
    private TemplateContent content;
    private String description;
    private String language;
    private String type;
    private TemplateValidator mockValidator;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        name = TemplateName.valueOf("test-template");
        content = TemplateContent.valueOf("Initial content with [placeholder]");
        description = "Test Description";
        language = "en";
        type = "standard";
        mockValidator = Mockito.mock(TemplateValidator.class);
        when(mockValidator.validate(any(TemplateContent.class)))
                .thenReturn(ValidationResult.success());
    }

    /**
     * Constructor valid parameters should create instance.
     */
    @Test
    void constructor_validParameters_shouldCreateInstance() {
        when(mockValidator.validate(any(TemplateContent.class))).thenReturn(new ValidationResult(true, Collections.emptyList()));

        ProposalTemplate template = new ProposalTemplate(name, description, content, language, type, mockValidator);

        assertNotNull(template);
        assertEquals(name, template.identity());
        assertEquals(name, template.templateName());
        assertEquals(description, template.description());
        assertEquals(content, template.content());
        assertEquals(language, template.language());
        assertEquals(type, template.type());
    }

    /**
     * Constructor initial validation fails should throw illegal argument exception.
     */
    @Test
    void constructor_initialValidationFails_shouldThrowIllegalArgumentException() {
        when(mockValidator.validate(content)).thenReturn(new ValidationResult(false, Collections.singletonList("Initial validation failed")));
        assertThrows(IllegalArgumentException.class, () -> new ProposalTemplate(name, description, content, language, type, mockValidator));
    }

    /**
     * Constructor null template name should throw illegal argument exception.
     */
    @Test
    void constructor_nullTemplateName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ProposalTemplate(null, description, content, language, type, mockValidator));
    }

    /**
     * Constructor null description should throw illegal argument exception.
     */
    @Test
    void constructor_nullDescription_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ProposalTemplate(name, null, content, language, type, mockValidator));
    }

    /**
     * Constructor empty description should throw illegal argument exception.
     */
    @Test
    void constructor_emptyDescription_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ProposalTemplate(name, "", content, language, type, mockValidator));
    }

    /**
     * Constructor null content should throw illegal argument exception.
     */
    @Test
    void constructor_nullContent_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ProposalTemplate(name, description, null, language, type, mockValidator));
    }

    /**
     * Constructor null language should throw illegal argument exception.
     */
    @Test
    void constructor_nullLanguage_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ProposalTemplate(name, description, content, null, type, mockValidator));
    }

    /**
     * Constructor empty language should throw illegal argument exception.
     */
    @Test
    void constructor_emptyLanguage_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ProposalTemplate(name, description, content, "", type, mockValidator));
    }

    /**
     * Constructor null type should throw illegal argument exception.
     */
    @Test
    void constructor_nullType_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ProposalTemplate(name, description, content, language, null, mockValidator));
    }

    /**
     * Constructor empty type should throw illegal argument exception.
     */
    @Test
    void constructor_emptyType_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ProposalTemplate(name, description, content, language, "", mockValidator));
    }

    /**
     * Constructor null validator should throw illegal argument exception.
     */
    @Test
    void constructor_nullValidator_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ProposalTemplate(name, description, content, language, type, null));
    }

    /**
     * Update content valid new content and successful validation should update content.
     */
    @Test
    void updateContent_validNewContentAndSuccessfulValidation_shouldUpdateContent() {
        when(mockValidator.validate(content)).thenReturn(new ValidationResult(true, Collections.emptyList()));
        ProposalTemplate template = new ProposalTemplate(name, description, content, language, type, mockValidator);

        TemplateContent newContent = TemplateContent.valueOf("Updated content is valid.");
        ValidationResult successfulValidation = new ValidationResult(true, Collections.emptyList());
        when(mockValidator.validate(newContent)).thenReturn(successfulValidation);

        ValidationResult result = template.updateContent(newContent, mockValidator);

        assertTrue(result.isValid());
        assertEquals(newContent, template.content());
    }

    /**
     * Update content validation fails should not update content and return failure.
     */
    @Test
    void updateContent_validationFails_shouldNotUpdateContentAndReturnFailure() {
        when(mockValidator.validate(content)).thenReturn(new ValidationResult(true, Collections.emptyList()));
        ProposalTemplate template = new ProposalTemplate(name, description, content, language, type, mockValidator);

        TemplateContent newContent = TemplateContent.valueOf("Updated content is invalid.");
        ValidationResult failedValidation = new ValidationResult(false, Collections.singletonList("Syntax error"));
        when(mockValidator.validate(newContent)).thenReturn(failedValidation);

        ValidationResult result = template.updateContent(newContent, mockValidator);

        assertFalse(result.isValid());
        assertEquals(Collections.singletonList("Syntax error"), result.errorMessages());
        assertEquals(content, template.content()); // Content should remain unchanged
    }

    /**
     * Update content null new content should throw illegal argument exception.
     */
    @Test
    void updateContent_nullNewContent_shouldThrowIllegalArgumentException() {
        when(mockValidator.validate(content)).thenReturn(new ValidationResult(true, Collections.emptyList()));
        ProposalTemplate template = new ProposalTemplate(name, description, content, language, type, mockValidator);
        assertThrows(IllegalArgumentException.class, () -> template.updateContent(null, mockValidator));
    }

    /**
     * Update content null validator should throw illegal argument exception.
     */
    @Test
    void updateContent_nullValidator_shouldThrowIllegalArgumentException() {
        when(mockValidator.validate(content)).thenReturn(new ValidationResult(true, Collections.emptyList()));
        ProposalTemplate template = new ProposalTemplate(name, description, content, language, type, mockValidator);
        TemplateContent newContent = TemplateContent.valueOf("Some new content");
        assertThrows(IllegalArgumentException.class, () -> template.updateContent(newContent, null));
    }

    /**
     * Update details valid new details should update.
     */
    @Test
    void updateDetails_validNewDetails_shouldUpdate() {
        when(mockValidator.validate(content)).thenReturn(new ValidationResult(true, Collections.emptyList()));
        ProposalTemplate template = new ProposalTemplate(name, description, content, language, type, mockValidator);

        String newDescription = "New Updated Description";
        String newLanguage = "fr";
        String newType = "premium";

        template.updateDetails(newDescription, newLanguage, newType);

        assertEquals(newDescription, template.description());
        assertEquals(newLanguage, template.language());
        assertEquals(newType, template.type());
    }

    /**
     * Update details null description should throw illegal argument exception.
     */
    @Test
    void updateDetails_nullDescription_shouldThrowIllegalArgumentException() {
        when(mockValidator.validate(content)).thenReturn(new ValidationResult(true, Collections.emptyList()));
        ProposalTemplate template = new ProposalTemplate(name, description, content, language, type, mockValidator);
        assertThrows(IllegalArgumentException.class, () -> template.updateDetails(null, "fr", "premium"));
    }

    /**
     * Update details empty language should throw illegal argument exception.
     */
    @Test
    void updateDetails_emptyLanguage_shouldThrowIllegalArgumentException() {
        when(mockValidator.validate(content)).thenReturn(new ValidationResult(true, Collections.emptyList()));
        ProposalTemplate template = new ProposalTemplate(name, description, content, language, type, mockValidator);
        assertThrows(IllegalArgumentException.class, () -> template.updateDetails("New Desc", "", "premium"));
    }

    /**
     * Equals same instance should return true.
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        when(mockValidator.validate(content)).thenReturn(new ValidationResult(true, Collections.emptyList()));
        ProposalTemplate template1 = new ProposalTemplate(name, description, content, language, type, mockValidator);
        assertEquals(template1, template1);
    }

    /**
     * Equals different instances same identity should return true.
     */
    @Test
    void equals_differentInstancesSameIdentity_shouldReturnTrue() {
        when(mockValidator.validate(content)).thenReturn(new ValidationResult(true, Collections.emptyList()));
        ProposalTemplate template1 = new ProposalTemplate(name, description, content, language, type, mockValidator);
        ProposalTemplate template2 = new ProposalTemplate(name, "Diff Desc", TemplateContent.valueOf("Diff content"), "fr", "vip", mockValidator);
        assertEquals(template1, template2);
    }

    /**
     * Equals different identity should return false.
     */
    @Test
    void equals_differentIdentity_shouldReturnFalse() {
        when(mockValidator.validate(content)).thenReturn(new ValidationResult(true, Collections.emptyList()));
        ProposalTemplate template1 = new ProposalTemplate(name, description, content, language, type, mockValidator);
        TemplateName otherName = TemplateName.valueOf("other-template");
        ProposalTemplate template2 = new ProposalTemplate(otherName, description, content, language, type, mockValidator);
        assertNotEquals(template1, template2);
    }

    /**
     * Hash code based on identity.
     */
    @Test
    void hashCode_basedOnIdentity() {
        when(mockValidator.validate(content)).thenReturn(new ValidationResult(true, Collections.emptyList()));
        ProposalTemplate template1 = new ProposalTemplate(name, description, content, language, type, mockValidator);
        ProposalTemplate template2 = new ProposalTemplate(name, "Diff Desc", TemplateContent.valueOf("Diff content"), "fr", "vip", mockValidator);
        assertEquals(template1.hashCode(), template2.hashCode());
    }

    /**
     * Same as checks identity.
     */
    @Test
    void sameAs_checksIdentity() {
        when(mockValidator.validate(content)).thenReturn(new ValidationResult(true, Collections.emptyList()));
        ProposalTemplate template1 = new ProposalTemplate(name, description, content, language, type, mockValidator);
        ProposalTemplate template2 = new ProposalTemplate(name, "Diff Desc", TemplateContent.valueOf("Diff content"), "fr", "vip", mockValidator);
        TemplateName otherName = TemplateName.valueOf("other-template");
        ProposalTemplate template3 = new ProposalTemplate(otherName, description, content, language, type, mockValidator);

        assertTrue(template1.sameAs(template2));
        assertFalse(template1.sameAs(template3));
        assertFalse(template1.sameAs(null));
        assertFalse(template1.sameAs(new Object()));
    }
}