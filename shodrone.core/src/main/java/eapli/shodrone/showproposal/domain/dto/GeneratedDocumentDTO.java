package eapli.shodrone.showproposal.domain.dto;

import lombok.Getter;

import java.time.LocalDateTime;

/**
 * DTO representing a generated proposal document.
 */
@Getter
public class GeneratedDocumentDTO {

    /**
     * -- GETTER --
     *  Gets the generated document content.
     *
     * @return the document content
     */
    private final String content;
    /**
     * -- GETTER --
     *  Gets the template name used for generation.
     *
     * @return the template name
     */
    private final String templateName;
    /**
     * -- GETTER --
     *  Gets the proposal ID.
     *
     * @return the proposal ID
     */
    private final Long proposalId;
    /**
     * -- GETTER --
     *  Gets the generation timestamp.
     *
     * @return the generation timestamp
     */
    private final LocalDateTime generationTimestamp;
    /**
     * -- GETTER --
     *  Gets the document type.
     *
     * @return the document type
     */
    private final String documentType;

    /**
     * Constructor for GeneratedDocumentDTO.
     *
     * @param content             the generated document content
     * @param templateName        the name of the template used
     * @param proposalId          the ID of the show proposal
     * @param generationTimestamp when the document was generated
     * @param documentType        the type of document (e.g., "TEXT", "PDF")
     */
    public GeneratedDocumentDTO(String content, String templateName, Long proposalId,
                                LocalDateTime generationTimestamp, String documentType) {
        this.content = content;
        this.templateName = templateName;
        this.proposalId = proposalId;
        this.generationTimestamp = generationTimestamp;
        this.documentType = documentType;
    }


    /**
     * Gets the document size in characters.
     *
     * @return the document size
     */
    public int getDocumentSize() {
        return content != null ? content.length() : 0;
    }

    @Override
    public String toString() {
        return String.format("GeneratedDocument{template='%s', proposal=%d, type='%s', size=%d chars, generated=%s}",
                templateName, proposalId, documentType, getDocumentSize(), generationTimestamp);
    }
}
