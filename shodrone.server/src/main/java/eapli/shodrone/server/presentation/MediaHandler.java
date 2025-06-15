package eapli.shodrone.server.presentation;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.GeneratedProposalDocument;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.VideoFile;
import eapli.shodrone.showproposal.repositories.GeneratedProposalDocumentRepository;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Optional;

import static eapli.shodrone.server.presentation.Utils.handleCors;

class MediaHandler implements HttpHandler {
    private final ShowProposalRepository proposalRepository = PersistenceContext.repositories().showProposals();
    private final GeneratedProposalDocumentRepository documentRepository = PersistenceContext.repositories().generatedProposalDocuments();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();

        System.out.printf("[HTTP] %s %s%n", method, path);

        // Handle CORS preflight
        if ("OPTIONS".equals(method)) {
            handleCors(exchange);
            return;
        }

        if ("GET".equals(method)) {
            if (path.matches("/api/proposals/\\d+/video")) {
                handleVideoRequest(exchange, path);
            } else if (path.matches("/api/proposals/\\d+/video/info")) {
                handleVideoInfoRequest(exchange, path);
            } else if (path.matches("/api/proposals/\\d+/pdf")) {
                handlePdfRequest(exchange, path);
            } else if (path.matches("/api/proposals/\\d+/pdf/info")) {
                handlePdfInfoRequest(exchange, path);
            } else if (path.matches("/api/proposals/\\d+/info")) {
                handleProposalInfoRequest(exchange, path);
            } else {
                sendError(exchange, 404, "Endpoint not found");
            }
        } else {
            sendError(exchange, 405, "Method not allowed");
        }
    }

    private boolean isProposalAccessibleToClient(ShowProposal proposal) {
        String status = String.valueOf(proposal.getStatus());
        return !"SENT".equals(status) &&
                !"ACCEPTED".equals(status) &&
                !"SHOW_CREATED".equals(status);
    }

    private void handleProposalInfoRequest(HttpExchange exchange, String path) throws IOException {
        try {
            Long proposalId = extractProposalId(path);

            Optional<ShowProposal> proposalOpt = proposalRepository.ofIdentity(proposalId);
            if (proposalOpt.isEmpty()) {
                sendError(exchange, 404, "Proposal not found");
                return;
            }

            ShowProposal proposal = proposalOpt.get();

            // Check if proposal is accessible to client
            if (isProposalAccessibleToClient(proposal)) {
                sendError(exchange, 403, "Proposal not available for client access. Current status: " + proposal.getStatus());
                return;
            }

            Optional<GeneratedProposalDocument> documentOpt = documentRepository.findLatestByProposalId(proposalId);

            // Build comprehensive proposal info
            StringBuilder jsonBuilder = new StringBuilder();
            jsonBuilder.append("{\n");
            jsonBuilder.append(String.format("  \"proposalId\": %d,\n", proposalId));
            jsonBuilder.append(String.format("  \"status\": \"%s\",\n", proposal.getStatus()));
            jsonBuilder.append(String.format("  \"hasVideo\": %s,\n", proposal.hasVideo()));
            jsonBuilder.append(String.format("  \"hasPdf\": %s,\n", documentOpt.isPresent()));

            // Video information
            if (proposal.hasVideo()) {
                VideoFile videoFile = proposal.getVideoFile().get();
                jsonBuilder.append("  \"video\": {\n");
                jsonBuilder.append(String.format("    \"fileName\": \"%s\",\n", videoFile.getFileName()));
                jsonBuilder.append(String.format("    \"sizeMB\": %.2f,\n", videoFile.getFileSizeMB()));
                jsonBuilder.append(String.format("    \"url\": \"http://localhost:8080/api/proposals/%d/video\"\n", proposalId));
                jsonBuilder.append("  },\n");
            } else {
                jsonBuilder.append("  \"video\": null,\n");
            }

            // PDF information
            if (documentOpt.isPresent()) {
                GeneratedProposalDocument document = documentOpt.get();
                jsonBuilder.append("  \"pdf\": {\n");
                jsonBuilder.append(String.format("    \"templateId\": \"%s\",\n", document.getId()));
                jsonBuilder.append(String.format("    \"generatedAt\": \"%s\",\n", document.getGeneratedAt()));
                jsonBuilder.append(String.format("    \"sizeKB\": %.2f,\n", document.getPdfContent().length / 1024.0));
                jsonBuilder.append(String.format("    \"url\": \"http://localhost:8080/api/proposals/%d/pdf\"\n", proposalId));
                jsonBuilder.append("  },\n");
            } else {
                jsonBuilder.append("  \"pdf\": null,\n");
            }

            // URLs for direct access
            jsonBuilder.append("  \"urls\": {\n");
            jsonBuilder.append(String.format("    \"videoUrl\": %s,\n",
                proposal.hasVideo() ? "\"http://localhost:8080/api/proposals/" + proposalId + "/video\"" : "null"));
            jsonBuilder.append(String.format("    \"pdfUrl\": %s,\n",
                documentOpt.isPresent() ? "\"http://localhost:8080/api/proposals/" + proposalId + "/pdf\"" : "null"));
            jsonBuilder.append(String.format("    \"videoInfoUrl\": \"http://localhost:8080/api/proposals/%d/video/info\",\n", proposalId));
            jsonBuilder.append(String.format("    \"pdfInfoUrl\": \"http://localhost:8080/api/proposals/%d/pdf/info\"\n", proposalId));
            jsonBuilder.append("  }\n");
            jsonBuilder.append("}");

            String jsonResponse = jsonBuilder.toString();

            // Set CORS headers
            setCorsHeaders(exchange);
            exchange.getResponseHeaders().set("Content-Type", "application/json");

            exchange.sendResponseHeaders(200, jsonResponse.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(jsonResponse.getBytes());
            }

            System.out.printf("📊 [HTTP] ✅ Served complete info for proposal %d (status: %s, hasVideo: %s, hasPdf: %s)%n",
                    proposalId, proposal.getStatus(), proposal.hasVideo(), documentOpt.isPresent());

        } catch (NumberFormatException e) {
            sendError(exchange, 400, "Invalid proposal ID");
        } catch (Exception e) {
            System.err.printf("📊 [HTTP] Error retrieving proposal info: %s%n", e.getMessage());
            sendError(exchange, 500, "Error retrieving proposal info");
        }
    }

    private void handleVideoRequest(HttpExchange exchange, String path) throws IOException {
        try {
            Long proposalId = extractProposalId(path);

            Optional<ShowProposal> proposalOpt = proposalRepository.ofIdentity(proposalId);
            if (proposalOpt.isEmpty()) {
                sendError(exchange, 404, "Proposal not found");
                return;
            }

            ShowProposal proposal = proposalOpt.get();

            // Check if proposal is accessible to client
            if (isProposalAccessibleToClient(proposal)) {
                sendError(exchange, 403, "Video not available for client access. Current status: " + proposal.getStatus());
                return;
            }

            if (!proposal.hasVideo()) {
                sendError(exchange, 404, "No video found for this proposal");
                return;
            }

            VideoFile videoFile = proposal.getVideoFile().get();
            byte[] videoContent = videoFile.getVideoContent();

            // Set CORS headers
            setCorsHeaders(exchange);

            // Send video with proper headers
            exchange.getResponseHeaders().set("Content-Type", videoFile.getMimeType());
            exchange.getResponseHeaders().set("Content-Disposition",
                    "inline; filename=\"" + videoFile.getFileName() + "\"");
            exchange.getResponseHeaders().set("Accept-Ranges", "bytes");

            exchange.sendResponseHeaders(200, videoContent.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(videoContent);
            }

            System.out.printf("[HTTP] Served video: %s (%.2f MB)%n",
                    videoFile.getFileName(), videoFile.getFileSizeMB());

        } catch (NumberFormatException e) {
            sendError(exchange, 400, "Invalid proposal ID");
        } catch (Exception e) {
            System.err.printf("[HTTP] Error serving video: %s%n", e.getMessage());
            sendError(exchange, 500, "Internal server error");
        }
    }

    private void handlePdfRequest(HttpExchange exchange, String path) throws IOException {
        try {
            Long proposalId = extractProposalId(path);

            Optional<ShowProposal> proposalOpt = proposalRepository.ofIdentity(proposalId);
            if (proposalOpt.isEmpty()) {
                sendError(exchange, 404, "Proposal not found");
                return;
            }

            ShowProposal proposal = proposalOpt.get();

            // Check if proposal is accessible to client
            if (isProposalAccessibleToClient(proposal)) {
                sendError(exchange, 403, "PDF not available for client access. Current status: " + proposal.getStatus());
                return;
            }

            Optional<GeneratedProposalDocument> documentOpt = documentRepository.findLatestByProposalId(proposalId);
            if (documentOpt.isEmpty()) {
                sendError(exchange, 404, "No PDF document found for this proposal");
                return;
            }

            GeneratedProposalDocument document = documentOpt.get();
            byte[] pdfContent = document.getPdfContent();

            if (pdfContent == null || pdfContent.length == 0) {
                sendError(exchange, 404, "PDF content not available");
                return;
            }

            String fileName = String.format("Proposal_%d_%s.pdf", 
                proposalId, 
                document.getGeneratedAt().toLocalDate().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"))
            );

            // Set CORS headers
            setCorsHeaders(exchange);

            // Send PDF with proper headers
            exchange.getResponseHeaders().set("Content-Type", "application/pdf");
            exchange.getResponseHeaders().set("Content-Disposition",
                    "inline; filename=\"" + fileName + "\"");
            exchange.getResponseHeaders().set("Accept-Ranges", "bytes");

            exchange.sendResponseHeaders(200, pdfContent.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(pdfContent);
            }

            System.out.printf("[HTTP] Served PDF: %s (%.2f KB)%n",
                    fileName, pdfContent.length / 1024.0);

        } catch (NumberFormatException e) {
            sendError(exchange, 400, "Invalid proposal ID");
        } catch (Exception e) {
            System.err.printf("[HTTP] Error serving PDF: %s%n", e.getMessage());
            sendError(exchange, 500, "Internal server error");
        }
    }

    private void handleVideoInfoRequest(HttpExchange exchange, String path) throws IOException {
        try {
            Long proposalId = extractProposalId(path);

            Optional<ShowProposal> proposalOpt = proposalRepository.ofIdentity(proposalId);
            if (proposalOpt.isEmpty()) {
                sendError(exchange, 404, "Proposal not found");
                return;
            }

            ShowProposal proposal = proposalOpt.get();

            // Check if proposal is accessible to client
            if (isProposalAccessibleToClient(proposal)) {
                sendError(exchange, 403, "Video info not available for client access. Current status: " + proposal.getStatus());
                return;
            }

            if (!proposal.hasVideo()) {
                sendError(exchange, 404, "No video found for this proposal");
                return;
            }

            VideoFile videoFile = proposal.getVideoFile().get();

            String jsonResponse = String.format("""
                {
                    "proposalId": %d,
                    "fileName": "%s",
                    "format": "%s",
                    "sizeMB": %.2f,
                    "mimeType": "%s",
                    "uploadedAt": "%s",
                    "servingUrl": "http://localhost:8080/api/proposals/%d/video"
                }
                """, 
                proposalId,
                videoFile.getFileName(),
                videoFile.getFileFormat(),
                videoFile.getFileSizeMB(),
                videoFile.getMimeType(),
                videoFile.getUploadTimestamp(),
                proposalId
            );

            // Set CORS headers
            setCorsHeaders(exchange);
            exchange.getResponseHeaders().set("Content-Type", "application/json");

            exchange.sendResponseHeaders(200, jsonResponse.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(jsonResponse.getBytes());
            }

            System.out.printf("[HTTP] Served video info for proposal %d%n", proposalId);

        } catch (NumberFormatException e) {
            sendError(exchange, 400, "Invalid proposal ID");
        } catch (Exception e) {
            System.err.printf("[HTTP] Error retrieving video info: %s%n", e.getMessage());
            sendError(exchange, 500, "Error retrieving video info");
        }
    }

    private void handlePdfInfoRequest(HttpExchange exchange, String path) throws IOException {
        try {
            Long proposalId = extractProposalId(path);

            Optional<ShowProposal> proposalOpt = proposalRepository.ofIdentity(proposalId);
            if (proposalOpt.isEmpty()) {
                sendError(exchange, 404, "Proposal not found");
                return;
            }

            ShowProposal proposal = proposalOpt.get();

            // Check if proposal is accessible to client
            if (isProposalAccessibleToClient(proposal)) {
                sendError(exchange, 403, "PDF info not available for client access. Current status: " + proposal.getStatus());
                return;
            }

            Optional<GeneratedProposalDocument> documentOpt = documentRepository.findLatestByProposalId(proposalId);
            if (documentOpt.isEmpty()) {
                sendError(exchange, 404, "PDF document not found");
                return;
            }

            GeneratedProposalDocument document = documentOpt.get();

            String jsonResponse = String.format("""
                {
                    "proposalId": %d,
                    "templateId": "%s",
                    "generatedAt": "%s",
                    "sizeKB": %.2f,
                    "sizeMB": %.2f,
                    "pdfUrl": "http://localhost:8080/api/proposals/%d/pdf",
                    "hasContent": %s
                }
                """, 
                proposalId,
                document.getId(),
                document.getGeneratedAt(),
                document.getPdfContent().length / 1024.0,
                document.getPdfContent().length / (1024.0 * 1024.0),
                proposalId,
                document.getPdfContent() != null && document.getPdfContent().length > 0
            );

            // Set CORS headers
            setCorsHeaders(exchange);
            exchange.getResponseHeaders().set("Content-Type", "application/json");

            exchange.sendResponseHeaders(200, jsonResponse.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(jsonResponse.getBytes());
            }

            System.out.printf("[HTTP] Served PDF info for proposal %d%n", proposalId);

        } catch (NumberFormatException e) {
            sendError(exchange, 400, "Invalid proposal ID");
        } catch (Exception e) {
            System.err.printf("[HTTP] Error retrieving PDF info: %s%n", e.getMessage());
            sendError(exchange, 500, "Error retrieving PDF info");
        }
    }

    private void handleProposalInfoRequest(HttpExchange exchange, String path) throws IOException {
        try {
            Long proposalId = extractProposalId(path);
            
            Optional<ShowProposal> proposalOpt = proposalRepository.ofIdentity(proposalId);
            if (proposalOpt.isEmpty()) {
                sendError(exchange, 404, "Proposal not found");
                return;
            }

            ShowProposal proposal = proposalOpt.get();
            Optional<GeneratedProposalDocument> documentOpt = documentRepository.findLatestByProposalId(proposalId);

            // Build comprehensive proposal info
            StringBuilder jsonBuilder = new StringBuilder();
            jsonBuilder.append("{\n");
            jsonBuilder.append(String.format("  \"proposalId\": %d,\n", proposalId));
            jsonBuilder.append(String.format("  \"status\": \"%s\",\n", proposal.getStatus()));
            jsonBuilder.append(String.format("  \"hasVideo\": %s,\n", proposal.hasVideo()));
            jsonBuilder.append(String.format("  \"hasPdf\": %s,\n", documentOpt.isPresent()));
            
            // Video information
            if (proposal.hasVideo()) {
                VideoFile videoFile = proposal.getVideoFile().get();
                jsonBuilder.append("  \"video\": {\n");
                jsonBuilder.append(String.format("    \"fileName\": \"%s\",\n", videoFile.getFileName()));
                jsonBuilder.append(String.format("    \"sizeMB\": %.2f,\n", videoFile.getFileSizeMB()));
                jsonBuilder.append(String.format("    \"url\": \"http://localhost:8080/api/proposals/%d/video\"\n", proposalId));
                jsonBuilder.append("  },\n");
            } else {
                jsonBuilder.append("  \"video\": null,\n");
            }
            
            // PDF information
            if (documentOpt.isPresent()) {
                GeneratedProposalDocument document = documentOpt.get();
                jsonBuilder.append("  \"pdf\": {\n");
                jsonBuilder.append(String.format("    \"templateId\": \"%s\",\n", document.getId()));
                jsonBuilder.append(String.format("    \"generatedAt\": \"%s\",\n", document.getGeneratedAt()));
                jsonBuilder.append(String.format("    \"sizeKB\": %.2f,\n", document.getPdfContent().length / 1024.0));
                jsonBuilder.append(String.format("    \"url\": \"http://localhost:8080/api/proposals/%d/pdf\"\n", proposalId));
                jsonBuilder.append("  },\n");
            } else {
                jsonBuilder.append("  \"pdf\": null,\n");
            }
            
            // URLs for direct access
            jsonBuilder.append("  \"urls\": {\n");
            jsonBuilder.append(String.format("    \"videoUrl\": %s,\n", 
                proposal.hasVideo() ? "\"http://localhost:8080/api/proposals/" + proposalId + "/video\"" : "null"));
            jsonBuilder.append(String.format("    \"pdfUrl\": %s,\n", 
                documentOpt.isPresent() ? "\"http://localhost:8080/api/proposals/" + proposalId + "/pdf\"" : "null"));
            jsonBuilder.append(String.format("    \"videoInfoUrl\": \"http://localhost:8080/api/proposals/%d/video/info\",\n", proposalId));
            jsonBuilder.append(String.format("    \"pdfInfoUrl\": \"http://localhost:8080/api/proposals/%d/pdf/info\"\n", proposalId));
            jsonBuilder.append("  }\n");
            jsonBuilder.append("}");

            String jsonResponse = jsonBuilder.toString();

            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, jsonResponse.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(jsonResponse.getBytes());
            }

            System.out.printf("[HTTP] Served complete info for proposal %d (hasVideo: %s, hasPdf: %s)%n",
                    proposalId, proposal.hasVideo(), documentOpt.isPresent());

        } catch (NumberFormatException e) {
            sendError(exchange, 400, "Invalid proposal ID");
        } catch (Exception e) {
            System.err.printf("[HTTP] Error retrieving proposal info: %s%n", e.getMessage());
            sendError(exchange, 500, "Error retrieving proposal info");
        }
    }

    private Long extractProposalId(String path) {
        String[] pathParts = path.split("/");
        return Long.parseLong(pathParts[3]);
    }

    private void setCorsHeaders(HttpExchange exchange) {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type, Authorization");
    }

    private void sendError(HttpExchange exchange, int statusCode, String message) throws IOException {
        String errorResponse = String.format("""
            {
                "error": "%s",
                "status": %d,
                "timestamp": "%s"
            }
            """, message, statusCode, java.time.LocalDateTime.now());

        // Set CORS headers for error responses too
        setCorsHeaders(exchange);
        exchange.getResponseHeaders().set("Content-Type", "application/json");

        exchange.sendResponseHeaders(statusCode, errorResponse.length());
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(errorResponse.getBytes());
        }
    }
}