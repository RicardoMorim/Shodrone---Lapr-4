package eapli.shodrone.showproposal.services;

import com.itextpdf.layout.element.AreaBreak;
import com.itextpdf.layout.properties.AreaBreakType;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.GeneratedProposalDocument;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.repositories.GeneratedProposalDocumentRepository;
import eapli.shodrone.showproposaltemplate.domain.ProposalTemplate;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Text;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class ProposalDocumentGeneratorImpl implements ProposalDocumentGenerator {

    private final GeneratedProposalDocumentRepository repository;
    private static final String PDF_OUTPUT_DIRECTORY = "generated_proposals";

    public ProposalDocumentGeneratorImpl() {
        this.repository = PersistenceContext.repositories().generatedProposalDocuments();
        createOutputDirectoryIfNotExists();
    }

    @Override
    public GeneratedProposalDocument generateAndSaveDocument(ShowProposal showProposal, ProposalTemplate template) {
        Preconditions.noneNull(showProposal, template);

        // 1. Resolve placeholders
        String resolvedContent = resolvePlaceholders(template.content().content(), showProposal);

        // 2. Generate PDF content for database storage
        byte[] pdfContent = generatePDF(resolvedContent, "temp.pdf");

        // 3. Create meaningful filename
        String fileName = createFileName(showProposal);

        // 4. Save PDF file to filesystem
        String savedFilePath = savePDFToFile(pdfContent, fileName);

        // 5. Create and save document entity
        GeneratedProposalDocument document = new GeneratedProposalDocument(
                showProposal,
                template.identity(),
                resolvedContent,
                pdfContent
        );

        GeneratedProposalDocument savedDocument = repository.save(document);

        // 6. Provide user feedback
        System.out.println("=".repeat(60));
        System.out.println("✅ PROPOSAL DOCUMENT GENERATED SUCCESSFULLY!");
        System.out.println("=".repeat(60));
        System.out.printf("📄 PDF File: %s%n", savedFilePath);
        System.out.printf("💾 Database ID: %s%n", savedDocument.identity());
        System.out.printf("📊 File Size: %.2f KB%n", pdfContent.length / 1024.0);
        System.out.printf("🏢 Customer: %s%n", showProposal.getShowRequest().getCustomer().getName());
        System.out.println("=".repeat(60));

        return savedDocument;
    }

    @Override
    public byte[] generatePDF(String textContent, String fileName) {
        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            // Create PDF writer and document
            PdfWriter writer = new PdfWriter(outputStream);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc);

            // Set up fonts
            PdfFont regularFont = PdfFontFactory.createFont();
            PdfFont boldFont = PdfFontFactory.createFont();

            // Split content into lines - RESPECT THE TEMPLATE'S ORIGINAL FORMATTING
            String[] lines = textContent.split("\n", -1); // -1 to preserve trailing empty lines

            for (String line : lines) {
                // Handle special template directives
                if (line.trim().equals("[page break]")) {
                    document.add(new AreaBreak(AreaBreakType.NEXT_PAGE));
                    continue;
                }

                // Handle section headers (lines starting with #)
                if (line.trim().startsWith("#")) {
                    String headerText = line.trim().substring(1).trim(); // Remove # and trim
                    Paragraph headerParagraph = new Paragraph(new Text(headerText).setFont(boldFont).setBold())
                            .setFontSize(12)
                            .setMarginTop(10)
                            .setMarginBottom(5);
                    document.add(headerParagraph);
                    continue;
                }

                // For ALL other content, simply add as-is with minimal formatting
                Paragraph paragraph = new Paragraph(line)
                        .setFont(regularFont)
                        .setFontSize(11)
                        .setMarginBottom(0); // Let template control spacing through empty lines

                // Only apply special formatting to specific structural elements
                if (line.trim().isEmpty()) {
                    // Empty lines in template = spacing in PDF
                    paragraph.setMarginBottom(6);
                } else if (line.contains("Proposta de Show") || line.contains("Show Proposal")) {
                    // Title - center and make bold
                    paragraph.setTextAlignment(TextAlignment.CENTER)
                            .setFont(boldFont)
                            .setBold()
                            .setFontSize(14)
                            .setMarginTop(10)
                            .setMarginBottom(10);
                } else if (line.startsWith("Referência") || line.startsWith("Reference")) {
                    // Reference line - right align
                    paragraph.setTextAlignment(TextAlignment.RIGHT)
                            .setFont(boldFont)
                            .setBold()
                            .setMarginBottom(10);
                }

                document.add(paragraph);
            }

            document.close();
            return outputStream.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate PDF: " + e.getMessage(), e);
        }
    }

    @Override
    public String resolvePlaceholders(String templateContent, ShowProposal showProposal) {
        Map<String, String> placeholders = createPlaceholderMap(showProposal);

        String resolvedContent = templateContent;
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            resolvedContent = resolvedContent.replace(entry.getKey(), entry.getValue());
        }

        return resolvedContent;
    }

    private Map<String, String> createPlaceholderMap(ShowProposal showProposal) {
        Map<String, String> placeholders = new HashMap<>();

        // Customer data
        placeholders.put("[Company name]",
                showProposal.getShowRequest().getCustomer().getName().toString());
        placeholders.put("[Customer Representative Name]",
                showProposal.getShowRequest().getCustomer().getName().toString()); // Same as company for now
        placeholders.put("[VAT Number]",
                showProposal.getShowRequest().getCustomer().getVatNumber().toString());

        // Address using Place fields (not GPS coordinates)
        String address = String.format("%s, %s %s, %s",
                showProposal.getShowRequest().getPlace().street(),
                showProposal.getShowRequest().getPlace().zipCode(),
                showProposal.getShowRequest().getPlace().city(),
                showProposal.getShowRequest().getPlace().country());
        placeholders.put("[Address with postal code and country]", address);
        placeholders.put("[GPS coordinates of the location]", address);

        // Proposal data
        placeholders.put("[proposal number]", showProposal.identity().toString());
        placeholders.put("[show proposal number]", showProposal.identity().toString());
        placeholders.put("[date]", LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));

        // Event data
        placeholders.put("[date of the event]",
                showProposal.getShowTime().dateTime().toLocalDate().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        placeholders.put("[time of the event]",
                showProposal.getShowTime().dateTime().toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm")));
        placeholders.put("[duration]", String.valueOf(showProposal.getDuration().minutes()));

        // Business placeholders
        placeholders.put("[valor do seguro]", String.valueOf(PlaceholderResolverImpl.calculateEnsurance(showProposal)));
        placeholders.put("[insurance amount]", String.valueOf(PlaceholderResolverImpl.calculateEnsurance(showProposal)));
        placeholders.put("[link to show's simulation video]",
                "https://shodrone.com/simulations/" + showProposal.identity() + ".mp4");
        placeholders.put("[link to show video]", // Alternative placeholder name
                "https://shodrone.com/simulations/" + showProposal.identity() + ".mp4");
        placeholders.put("[CRM Manager Name]", "CRM Manager");

        // Drone and figure data - Build actual lists based on proposal
        placeholders.put("[model]", "DroneX Pro 500"); // This should come from actual proposal data
        placeholders.put("[quantity]", String.valueOf(showProposal.getTotalDroneCount()));

        // Figure data - should be built from actual proposal figures
        placeholders.put("[position in show] – [figure name]",
                "1 - " + showProposal.getShowDescription().value());

        return placeholders;
    }

    private String createFileName(ShowProposal showProposal) {
        String timestamp = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String customerName = showProposal.getShowRequest().getCustomer().getName().firstName()
                .replaceAll("[^a-zA-Z0-9]", "_");

        return String.format("Proposal_%s_%s_%s.pdf",
                customerName,
                showProposal.identity(),
                timestamp);
    }

    private void createOutputDirectoryIfNotExists() {
        try {
            Path outputPath = Paths.get(PDF_OUTPUT_DIRECTORY);
            if (!Files.exists(outputPath)) {
                Files.createDirectories(outputPath);
                System.out.println("Created directory: " + outputPath.toAbsolutePath());
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to create output directory: " + e.getMessage(), e);
        }
    }

    private String savePDFToFile(byte[] pdfContent, String fileName) {
        try {
            Path outputPath = Paths.get(PDF_OUTPUT_DIRECTORY, fileName);

            try (FileOutputStream fos = new FileOutputStream(outputPath.toFile())) {
                fos.write(pdfContent);
            }

            return outputPath.toAbsolutePath().toString();

        } catch (IOException e) {
            throw new RuntimeException("Failed to save PDF to file: " + e.getMessage(), e);
        }
    }
}