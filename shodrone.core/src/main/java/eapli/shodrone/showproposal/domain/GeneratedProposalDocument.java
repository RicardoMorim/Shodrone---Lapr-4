package eapli.shodrone.showproposal.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposaltemplate.domain.TemplateName;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * The type Generated proposal document.
 */
@Entity
@Getter
public class GeneratedProposalDocument implements AggregateRoot<Long> {

    private static final long serialVersionUID = 1L;

    @Version
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "show_proposal_id", nullable = false)
    private ShowProposal showProposal;

    @Embedded
    private TemplateName templateUsed;

    @Lob
    @Column(name = "document_content")
    private String textContent;

    @Lob
    @Column(name = "pdf_content")
    private byte[] pdfContent;

    @Column(name = "generated_at", nullable = false)
    private LocalDateTime generatedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "document_status", nullable = false)
    private DocumentStatus status;

    @Column(name = "file_name")
    private String fileName;

    /**
     * Instantiates a new Generated proposal document.
     */
    protected GeneratedProposalDocument() {
        // for ORM
    }

    /**
     * Instantiates a new Generated proposal document.
     *
     * @param showProposal the show proposal
     * @param templateUsed the template used
     * @param textContent  the text content
     * @param pdfContent   the pdf content
     */
    public GeneratedProposalDocument(ShowProposal showProposal, TemplateName templateUsed,
                                     String textContent, byte[] pdfContent) {
        Preconditions.noneNull(showProposal, templateUsed, textContent, pdfContent);

        this.showProposal = showProposal;
        this.templateUsed = templateUsed;
        this.textContent = textContent;
        this.pdfContent = pdfContent;
        this.generatedAt = LocalDateTime.now();
        this.status = DocumentStatus.GENERATED;
        this.fileName = generateFileName();
    }

    private String generateFileName() {
        return String.format("proposal_%s_%s.pdf",
                showProposal.identity(),
                generatedAt.format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")));
    }

    /**
     * Mark as sent.
     */
    public void markAsSent() {
        if (this.status != DocumentStatus.GENERATED) {
            throw new IllegalStateException("Document can only be sent if it's in GENERATED status.");
        }
        this.status = DocumentStatus.SENT;
    }

    @Override
    public Long identity() {
        return this.id;
    }

    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Generates a serving URL for this PDF document.
     *
     * @return the pdf serving url
     */
    public String getPdfServingUrl() {
        return String.format("http://localhost:8080/api/proposals/%d/pdf", getShowProposal().identity());
    }

    /**
     * Generates a URL for PDF metadata information.
     *
     * @return the pdf info url
     */
    public String getPdfInfoUrl() {
        return String.format("http://localhost:8080/api/proposals/%d/pdf/info", getShowProposal().identity());
    }
}