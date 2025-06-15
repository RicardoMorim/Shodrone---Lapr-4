package eapli.shodrone.showproposaltemplate.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

import java.util.regex.Pattern;

/**
 * The type Template name.
 */
@Embeddable
@EqualsAndHashCode
public class TemplateName implements ValueObject, Comparable<TemplateName> {
    private static final long serialVersionUID = 1L;
    private static final int MAX_LENGTH = 50;
    // Allows alphanumeric characters, hyphens, and underscores.
    // Does not allow starting or ending with hyphen/underscore, or consecutive hyphens/underscores.
    private static final Pattern VALID_NAME_PATTERN = Pattern.compile("^[a-zA-Z0-9](?:[a-zA-Z0-9_-]*[a-zA-Z0-9])?$");


    private String name;

    /**
     * Instantiates a new Template name.
     */
    protected TemplateName() {
        // for ORM
    }

    private TemplateName(String name) {
        Preconditions.nonNull(name, "Template name cannot be null.");
        Preconditions.nonEmpty(name, "Template name cannot be empty.");
        Preconditions.ensure(name.length() <= MAX_LENGTH, "Template name cannot exceed " + MAX_LENGTH + " characters.");
        Preconditions.ensure(VALID_NAME_PATTERN.matcher(name).matches(),
                "Template name must be alphanumeric and can contain hyphens or underscores, but not at the start/end or consecutively.");
        this.name = name;
    }

    /**
     * Value of template name.
     *
     * @param name the name
     * @return the template name
     */
    public static TemplateName valueOf(String name) {
        return new TemplateName(name);
    }

    /**
     * Name string.
     *
     * @return the string
     */
    public String name() {
        return this.name;
    }

    @Override
    public String toString() {
        return this.name;
    }

    @Override
    public int compareTo(TemplateName o) {
        return this.name.compareTo(o.name);
    }
}