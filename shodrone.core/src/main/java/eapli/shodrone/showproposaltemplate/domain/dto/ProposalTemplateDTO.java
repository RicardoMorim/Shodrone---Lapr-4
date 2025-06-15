package eapli.shodrone.showproposaltemplate.domain.dto;

import eapli.framework.representations.dto.DTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * The type Proposal template dto.
 */
@DTO
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProposalTemplateDTO {
    private String name;
    private String description;
    private String content;
    private String language;
    private String type;


    /**
     * New proposal template dto proposal template dto.
     *
     * @param name        the name
     * @param description the description
     * @param content     the content
     * @param language    the language
     * @param type        the type
     * @return the proposal template dto
     */
    public static ProposalTemplateDTO newProposalTemplateDTO(String name, String description, String content, String language, String type) {
        return new ProposalTemplateDTO(name, description, content, language, type);
    }


    @Override
    public String toString() {
        return "ProposalTemplateDTO{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", language='" + language + '\'' +
                ", type='" + type + '\'' +
                // Content might be too long for a simple toString, consider omitting or truncating
                ", content='[length=" + (content != null ? content.length() : 0) + "]'}";
    }
}