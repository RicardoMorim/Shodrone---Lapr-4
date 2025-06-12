package eapli.shodrone.dslplugin.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.strings.util.StringPredicates;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Lob;
import java.util.Objects;

@Embeddable
public class GrammarDefinition implements ValueObject {

    @Lob
    @Column(name = "GRAMMAR_CONTENT")
    private String grammarContent;

    @Column(name = "GRAMMAR_TYPE")
    private String grammarType;

    protected GrammarDefinition() {
        // for JPA
    }

    public GrammarDefinition(final String grammarContent, final String grammarType) {
        if (StringPredicates.isNullOrEmpty(grammarContent)) {
            throw new IllegalArgumentException("Grammar content should neither be null nor empty");
        }
        if (StringPredicates.isNullOrEmpty(grammarType)) {
            throw new IllegalArgumentException("Grammar type should neither be null nor empty");
        }
        this.grammarContent = grammarContent;
        this.grammarType = grammarType;
    }

    public static GrammarDefinition of(final String grammarContent, final String grammarType) {
        return new GrammarDefinition(grammarContent, grammarType);
    }

    public String grammarContent() {
        return this.grammarContent;
    }

    public String grammarType() {
        return this.grammarType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GrammarDefinition)) return false;
        GrammarDefinition that = (GrammarDefinition) o;
        return Objects.equals(grammarContent, that.grammarContent) &&
                Objects.equals(grammarType, that.grammarType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(grammarContent, grammarType);
    }
}