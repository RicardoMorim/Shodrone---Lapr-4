package eapli.shodrone.showproposaltemplate.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;

import eapli.shodrone.showproposaltemplate.services.TemplateValidator;
import jakarta.persistence.*;


/**
 * The type Proposal template.
 */
@Entity
public class ProposalTemplate implements AggregateRoot<TemplateName> {

    private static final long serialVersionUID = 1L;

    @Version
    private Long version;

    @EmbeddedId
    private TemplateName id;

    @Column(nullable = false)
    private String description;

    @Embedded
    @AttributeOverride(name = "content", column = @Column(name = "template_content", columnDefinition = "CLOB"))
    private TemplateContent content;

    @Column(nullable = false, length = 10)
    private String language;

    @Column(nullable = false, length = 50)
    private String type;


    /**
     * Instantiates a new Proposal template.
     */
    protected ProposalTemplate() {
        // for ORM
    }

    /**
     * Instantiates a new Proposal template.
     *
     * @param id          the id
     * @param description the description
     * @param content     the content
     * @param language    the language
     * @param type        the type
     * @param validator   the validator
     */
    public ProposalTemplate(TemplateName id, String description, TemplateContent content, String language, String type, TemplateValidator validator) {
        Preconditions.noneNull(id, description, content, language, type, validator,
                "Template ID, description, content, language, type, and validator must not be null.");
        Preconditions.nonEmpty(description, "Description cannot be empty.");
        Preconditions.nonEmpty(language, "Language cannot be empty.");
        Preconditions.nonEmpty(type, "Type cannot be empty.");

        ValidationResult initialValidation = validator.validate(content);
        Preconditions.ensure(initialValidation.isValid(),
                "Initial template content is invalid: " + String.join(", ", initialValidation.errorMessages()));

        this.id = id;
        this.description = description;
        this.content = content;
        this.language = language;
        this.type = type;
    }

    @Override
    public TemplateName identity() {
        return this.id;
    }

    /**
     * Template name template name.
     *
     * @return the template name
     */
    public TemplateName templateName() {
        return this.id;
    }

    /**
     * Description string.
     *
     * @return the string
     */
    public String description() {
        return this.description;
    }

    /**
     * Content template content.
     *
     * @return the template content
     */
    public TemplateContent content() {
        return this.content;
    }

    /**
     * Language string.
     *
     * @return the string
     */
    public String language() {
        return this.language;
    }

    /**
     * Type string.
     *
     * @return the string
     */
    public String type() {
        return this.type;
    }


    /**
     * Update content validation result.
     *
     * @param newContent the new content
     * @param validator  the validator
     * @return the validation result
     */
    public ValidationResult updateContent(TemplateContent newContent, TemplateValidator validator) {
        Preconditions.noneNull(newContent, validator, "New content and validator cannot be null.");
        ValidationResult validationResult = validator.validate(newContent);
        if (validationResult.isValid()) {
            this.content = newContent;
        }
        return validationResult;
    }

    /**
     * Update details.
     *
     * @param newDescription the new description
     * @param newLanguage    the new language
     * @param newType        the new type
     */
    public void updateDetails(String newDescription, String newLanguage, String newType) {
        Preconditions.nonEmpty(newDescription, "Description cannot be empty.");
        Preconditions.nonEmpty(newLanguage, "Language cannot be empty.");
        Preconditions.nonEmpty(newType, "Type cannot be empty.");

        this.description = newDescription;
        this.language = newLanguage;
        this.type = newType;
    }


    @Override
    public boolean equals(final Object o) {
        return DomainEntities.areEqual(this, o);
    }

    @Override
    public int hashCode() {
        return DomainEntities.hashCode(this);
    }

    @Override
    public boolean sameAs(final Object other) {
        if (!(other instanceof ProposalTemplate)) {
            return false;
        }

        final ProposalTemplate that = (ProposalTemplate) other;
        if (this == that) {
            return true;
        }

        return identity().equals(that.identity());
    }
}