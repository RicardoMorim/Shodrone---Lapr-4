package eapli.shodrone.showproposal.services;

import eapli.shodrone.showproposal.domain.ShowProposal;

/**
 * The type Proposal formatter service.
 */
public class ProposalFormatterService {

    /**
     * The enum Format.
     */
    public enum Format {
        /**
         * Pdf format.
         */
        PDF,
        /**
         * Html format.
         */
        HTML
    }

    /**
     * Format proposal string.
     *
     * @param proposal the proposal
     * @param format   the format
     * @return the string
     */
    public String formatProposal(ShowProposal proposal, Format format) {
        switch (format) {
            case PDF:
                return formatAsPDF(proposal);
            case HTML:
                return formatAsHTML(proposal);
            default:
                throw new IllegalArgumentException("Unsupported format: " + format);
        }
    }

    private String formatAsPDF(ShowProposal proposal) {
        // Example PDF formatting logic
        return String.format("PDF Proposal\nID: %d\nCustomer: %s\nDetails: %s\nVideo Link: %s",
                proposal.identity(),
                proposal.getShowRequest().getCustomer().toString(),
                proposal.getShowDescription().value(),
                proposal.getVideoFile().map(video -> video.getFilePath()).orElse("No video available"));
    }

    private String formatAsHTML(ShowProposal proposal) {
        // Example HTML formatting logic
        return String.format("<html><body><h1>Proposal ID: %d</h1><p>Customer: %s</p><p>Details: %s</p><p>Video Link: %s</p></body></html>",
                proposal.identity(),
                proposal.getShowRequest().getCustomer().toString(),
                proposal.getShowDescription().value(),
                proposal.getVideoFile().map(video -> video.getFilePath()).orElse("No video available"));
    }
}
