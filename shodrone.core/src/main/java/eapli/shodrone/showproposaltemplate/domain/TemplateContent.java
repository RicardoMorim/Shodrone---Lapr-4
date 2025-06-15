package eapli.shodrone.showproposaltemplate.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.strings.util.StringPredicates;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Lob;
import lombok.EqualsAndHashCode;


/**
 * The type Template content.
 */
@Embeddable
@EqualsAndHashCode
public class TemplateContent implements ValueObject {
    private static final long serialVersionUID = 1L;

    @Lob // For potentially large template strings
    private String content;

    /**
     * Instantiates a new Template content.
     */
    protected TemplateContent() {
        // for ORM
    }

    private TemplateContent(String content) {
        Preconditions.ensure(!StringPredicates.isNullOrEmpty(content.trim()), "Template content cannot be null.");
        // no need to validate content here, as it will be validated in the ProposalTemplate constructor (not null check is defensive as it wouldnt pass the antlr parser anyway)
        this.content = content;
    }

    /**
     * Value of template content.
     *
     * @param content the content
     * @return the template content
     */
    public static TemplateContent valueOf(String content) {
        return new TemplateContent(content);
    }

    /**
     * Content string.
     *
     * @return the string
     */
    public String content() {
        return this.content;
    }

    @Override
    public String toString() {
        return this.content;
    }
}