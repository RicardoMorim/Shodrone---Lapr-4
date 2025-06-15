package eapli.shodrone.showproposal.services;

import com.itextpdf.layout.element.AreaBreak;
import com.itextpdf.layout.properties.AreaBreakType;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.GeneratedProposalDocument;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.ShowProposalFigure;
import eapli.shodrone.showproposal.domain.VideoFile;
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
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The type Proposal document generator.
 */
public class ProposalDocumentGeneratorImpl implements ProposalDocumentGenerator {

    private final GeneratedProposalDocumentRepository repository;
    private static final String PDF_OUTPUT_DIRECTORY = "generated_proposals";

    /**
     * Instantiates a new Proposal document generator.
     */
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
        // Step 1: Handle simple placeholders first
        Map<String, String> simplePlaceholders = createPlaceholderMap(showProposal);
        String resolvedContent = templateContent;
        
        for (Map.Entry<String, String> entry : simplePlaceholders.entrySet()) {
            resolvedContent = resolvedContent.replace(entry.getKey(), entry.getValue());
        }
        
        // Step 2: Handle list expansions (remove "..." and expand lists)
        resolvedContent = expandLists(resolvedContent, showProposal);
        
        return resolvedContent;
    }
    
    /**
     * Handles list expansion where "..." indicates repeated content.
     */
    private String expandLists(String content, ShowProposal showProposal) {
        StringBuilder result = new StringBuilder();
        String[] lines = content.split("\n");
        
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i];
            
            // Detect list patterns that need expansion
            if (isListHeader(line)) {
                result.append(line).append("\n");
                
                // Look for the next line to see if it contains a list template
                if (i + 1 < lines.length) {
                    String nextLine = lines[i + 1];
                    
                    if (isListTemplatePattern(nextLine)) {
                        // Expand the list based on the type
                        String expandedList = expandListContent(line, nextLine, showProposal);
                        result.append(expandedList);
                        
                        // Skip the template line since we've processed it
                        i++;
                        continue;
                    }
                }
            } else if (isListTemplatePattern(line)) {
                // This is a standalone list template line - skip it if not already processed
                // (it should have been handled by the list header above)
                continue;
            } else {
                // Regular line - keep as is
                result.append(line).append("\n");
            }
        }
        
        return result.toString();
    }
    
    /**
     * Checks if a line is a list header (starts with #).
     */
    private boolean isListHeader(String line) {
        String trimmed = line.trim();
        return trimmed.startsWith("#Lista de") || 
               trimmed.startsWith("#List of") ||
               trimmed.startsWith("#Drone") ||
               trimmed.startsWith("#Figure");
    }
    
    /**
     * Checks if a line contains a list template pattern with "..." or repeatable placeholders.
     */
    private boolean isListTemplatePattern(String line) {
        // Look for patterns like "[position] – [figure name]" or similar
        return line.contains("...") || 
               (line.contains("[") && line.contains("]") && line.contains("–"));
    }
    
    /**
     * Expands list content based on the actual data from the proposal.
     */
    private String expandListContent(String headerLine, String templateLine, ShowProposal showProposal) {
        StringBuilder expandedContent = new StringBuilder();
        
        // Remove "..." from template line
        String cleanTemplate = templateLine.replace("...", "").trim();
        
        if (isDroneList(headerLine)) {
            expandedContent.append(expandDroneList(cleanTemplate, showProposal));
        } else if (isFigureList(headerLine)) {
            expandedContent.append(expandFigureList(cleanTemplate, showProposal));
        } else {
            // Unknown list type - return the template as-is but cleaned
            expandedContent.append(cleanTemplate).append("\n");
        }
        
        return expandedContent.toString();
    }
    
    /**
     * Checks if this is a drone list.
     */
    private boolean isDroneList(String headerLine) {
        return headerLine.toLowerCase().contains("drone") || 
               headerLine.toLowerCase().contains("utilizados") ||
               headerLine.toLowerCase().contains("used");
    }
    
    /**
     * Checks if this is a figure list.
     */
    private boolean isFigureList(String headerLine) {
        return headerLine.toLowerCase().contains("figura") || 
               headerLine.toLowerCase().contains("figure");
    }
    
    /**
     * Expands drone list based on actual proposal data.
     */
    private String expandDroneList(String template, ShowProposal showProposal) {
        StringBuilder result = new StringBuilder();

        Map<String, Integer> droneUsage = getDroneUsageFromProposal(showProposal);
        
        for (Map.Entry<String, Integer> entry : droneUsage.entrySet()) {
            String droneModel = entry.getKey();
            Integer quantity = entry.getValue();
            
            // Replace placeholders in template
            String expandedLine = template
                .replace("[model]", droneModel)
                .replace("[quantity]", quantity.toString());

            result.append(expandedLine).append("\n");
        }
        
        return result.toString();
    }
    
    /**
     * Expands figure list based on actual proposal data.
     */
    private String expandFigureList(String template, ShowProposal showProposal) {
        StringBuilder result = new StringBuilder();
        
        // Get actual figure data from the proposal
        List<String> figures = getFiguresFromProposal(showProposal);
        
        for (int i = 0; i < figures.size(); i++) {
            String figureName = figures.get(i);
            
            // Replace placeholders in template
            String expandedLine = template
                .replace("[position in show]", String.valueOf(i + 1))
                .replace("[figure name]", figureName)
                .replace("[1]", String.valueOf(i + 1))
                .replace("[Corporate Logo]", figureName);
            
            result.append(expandedLine).append("\n");
        }
        
        return result.toString();
    }
    
    /**
     * Gets drone usage data from the proposal.
     * Replace this with actual data access from your domain model.
     */
    private Map<String, Integer> getDroneUsageFromProposal(ShowProposal showProposal) {

        return showProposal.getDroneModelQuantitiesMap();
    }
    
    /**
     * Gets figure list from the proposal.
     * Replace this with actual data access from your domain model.
     */
    private List<String> getFiguresFromProposal(ShowProposal showProposal) {
        List<ShowProposalFigure> figures = showProposal.getFigures().stream().sorted(Comparator.comparingInt(ShowProposalFigure::getPosition)).toList();

        return figures.stream().map(f -> f.getFigure().code().toString()).toList();
    }
    
    /**
     * Creates (non-list) placeholders.
     */
    private Map<String, String> createPlaceholderMap(ShowProposal showProposal) {
        Map<String, String> placeholders = new HashMap<>();
        
        // Customer data
        placeholders.put("[Company name]", showProposal.getShowRequest().getCustomer().getName().toString());
        placeholders.put("[VAT Number]", showProposal.getShowRequest().getCustomer().getVatNumber().toString());
            
        //  Customer representative name
        placeholders.put("[customer representative name]", showProposal.getShowRequest().getCustomer().getRepresentatives().iterator().next().toString());
    
        // Address
        String address = String.format("%s, %s %s, %s",
                showProposal.getShowRequest().getPlace().street(),
                showProposal.getShowRequest().getPlace().zipCode(),
                showProposal.getShowRequest().getPlace().city(),
                showProposal.getShowRequest().getPlace().country());
        placeholders.put("[Address with postal code and country]", address);
        placeholders.put("[address with postal code and country]", address);
        placeholders.put("[GPS coordinates of the location]", address);

        placeholders.put("[CRM Manager Name]", showProposal.getCreatedBy().toString());

        // Proposal data
        placeholders.put("[proposal number]", showProposal.identity().toString());
        placeholders.put("[date]", LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        placeholders.put("[show proposal number]", showProposal.identity().toString());

        // Event data
        placeholders.put("[date of the event]",
                showProposal.getShowTime().dateTime().toLocalDate().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        placeholders.put("[time of the event]",
                showProposal.getShowTime().dateTime().toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm")));
        placeholders.put("[duration]", String.valueOf(showProposal.getDuration().minutes()));

        // insurance
        String insuranceValue = String.valueOf(PlaceholderResolverImpl.calculateEnsurance(showProposal));
        placeholders.put("[valor do seguro]", insuranceValue);
        placeholders.put("[insurance amount]", insuranceValue);

        // Video links
        if (showProposal.hasVideo()) {
            VideoFile video = showProposal.getVideoFile().get();
            placeholders.put("[link to show's simulation video]", video.getServingUrl(showProposal.identity()));
        } else {
            placeholders.put("[link to show's simulation video]", "No video available");
        }
        
        // PDF links
        String pdfUrl = String.format("http://localhost:8080/api/proposals/%d/pdf", showProposal.identity());
        placeholders.put("[link to proposal document]", pdfUrl);
        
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