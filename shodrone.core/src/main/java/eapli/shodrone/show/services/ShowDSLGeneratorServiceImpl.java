package eapli.shodrone.show.services;

import eapli.framework.validations.Preconditions;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.ShowProposalFigure;

import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Implementation of the Show DSL Generator Service.
 * This service converts show proposals into high-level DSL descriptions
 * following the show DSL grammar and syntax.
 */
public class ShowDSLGeneratorServiceImpl implements ShowDSLGeneratorService {

    private static final String DSL_VERSION = "1.1.23";
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    // Pattern to extract drone types from figure DSL
    private static final Pattern DRONE_TYPE_PATTERN = Pattern.compile("DroneType\\s+(\\w+);");

    @Override
    public String generateShowDSL(ShowProposal showProposal) {
        Preconditions.noneNull(showProposal, "Show proposal cannot be null");
        
        // Validate the proposal first
        validateShowProposal(showProposal);
        
        StringBuilder dslBuilder = new StringBuilder();
        
        // Generate show header
        generateShowHeader(dslBuilder, showProposal);
        
        // Generate drone type declarations
        generateDroneTypeDeclarations(dslBuilder, showProposal);
        
        // Generate common variables and constants
        generateCommonVariables(dslBuilder);
        
        // Generate show body with figures
        generateShowBody(dslBuilder, showProposal);
        
        // Generate finish configuration
        generateFinishConfiguration(dslBuilder);
        
        return dslBuilder.toString();
    }

    @Override
    public void validateShowProposal(ShowProposal showProposal) {
        Preconditions.noneNull(showProposal, "Show proposal cannot be null");
        
        List<ShowProposalFigure> proposalFigures = showProposal.getFigures();
        
        if (proposalFigures == null || proposalFigures.isEmpty()) {
            throw new IllegalArgumentException("Show proposal must contain at least one figure");
        }
        
        // Sort figures by position
        List<ShowProposalFigure> sortedFigures = proposalFigures.stream()
            .sorted(Comparator.comparingInt(ShowProposalFigure::getPosition))
            .collect(Collectors.toList());
        
        // Check for consecutive duplicate figures
        for (int i = 1; i < sortedFigures.size(); i++) {
            ShowProposalFigure current = sortedFigures.get(i);
            ShowProposalFigure previous = sortedFigures.get(i - 1);
            
            if (current.getFigure().identity().equals(previous.getFigure().identity())) {
                throw new IllegalStateException(
                    String.format("Consecutive duplicate figures not allowed: %s at positions %d and %d",
                        current.getFigure().identity(), previous.getPosition(), current.getPosition()));
            }
        }
        
        // Validate all figures are active
        for (ShowProposalFigure proposalFigure : proposalFigures) {
            Figure figure = proposalFigure.getFigure();
            if (!figure.isActive()) {
                throw new IllegalArgumentException(
                    String.format("Figure %s is not active and cannot be used in show", figure.identity()));
            }
            
            // Validate drone type mappings
            Map<String, String> mappings = proposalFigure.getDroneTypeToModelMapping();
            if (mappings == null || mappings.isEmpty()) {
                throw new IllegalArgumentException(
                    String.format("Figure %s must have complete drone type mappings", figure.identity()));
            }
        }
    }

    private void generateShowHeader(StringBuilder dslBuilder, ShowProposal showProposal) {
        dslBuilder.append("DSL version ").append(DSL_VERSION).append(";\n\n");
        
        // Show metadata
        dslBuilder.append("ShowDescription \"").append(showProposal.getShowDescription().toString()).append("\";\n");
        
        if (showProposal.getShowTime() != null) {
            String formattedDateTime = showProposal.getShowTime().dateTime().format(DATE_TIME_FORMATTER);
            dslBuilder.append("ShowTime \"").append(formattedDateTime).append("\";\n");
        }
        
        if (showProposal.getDuration() != null) {
            dslBuilder.append("Duration ").append(showProposal.getDuration().minutes()).append(";\n");
        }
        
        dslBuilder.append("DroneCount ").append(showProposal.getTotalDroneCount()).append(";\n");
        
        if (showProposal.getExclusivityContract() != null) {
            dslBuilder.append("ExclusivityContract \"").append(showProposal.getExclusivityContract().toString()).append("\";\n");
        }
        
        dslBuilder.append("\n");
    }

    private void generateDroneTypeDeclarations(StringBuilder dslBuilder, ShowProposal showProposal) {
        // Collect all unique drone types from all figures
        Set<String> allDroneTypes = new HashSet<>();
        
        for (ShowProposalFigure proposalFigure : showProposal.getFigures()) {
            // Extract drone types from figure DSL
            Set<String> figureDroneTypes = extractDroneTypesFromFigure(proposalFigure.getFigure());
            allDroneTypes.addAll(figureDroneTypes);
        }
        
        // Generate drone type declarations
        for (String droneType : allDroneTypes) {
            dslBuilder.append("DroneType ").append(droneType).append(";\n");
        }
        
        dslBuilder.append("\n");
    }

    private Set<String> extractDroneTypesFromFigure(Figure figure) {
        Set<String> droneTypes = new HashSet<>();
        String dslCode = figure.dslCode().code();
        
        Matcher matcher = DRONE_TYPE_PATTERN.matcher(dslCode);
        while (matcher.find()) {
            droneTypes.add(matcher.group(1));
        }
        
        return droneTypes;
    }

    private void generateCommonVariables(StringBuilder dslBuilder) {
        // Generate common position, velocity, and distance variables
        dslBuilder.append("Position initialPos = (0, 0, 0);\n");
        dslBuilder.append("Velocity standardVelocity = 5.1;\n");
        dslBuilder.append("Velocity rotVelocity = PI/10;\n");
        dslBuilder.append("Distance standardDistance = 20;\n\n");
    }

    private void generateShowBody(StringBuilder dslBuilder, ShowProposal showProposal) {
        dslBuilder.append("Show {\n");
          // Sort figures by position
        List<ShowProposalFigure> sortedFigures = showProposal.getFigures().stream()
            .sorted(Comparator.comparingInt(ShowProposalFigure::getPosition))
            .collect(Collectors.toList());
        for (int i = 0; i < sortedFigures.size(); i++) {
            ShowProposalFigure proposalFigure = sortedFigures.get(i);
            
            // Generate figure with drone type mappings applied
            generateFigureWithMappings(dslBuilder, proposalFigure);
            
            // Add transition between figures (except after the last figure)
            if (i < sortedFigures.size() - 1) {
                generateTransition(dslBuilder);
            }
        }
        
        dslBuilder.append("}\n\n");
    }

    private void generateFigureWithMappings(StringBuilder dslBuilder, ShowProposalFigure proposalFigure) {
        Figure figure = proposalFigure.getFigure();
        Map<String, String> droneTypeMapping = proposalFigure.getDroneTypeToModelMapping();
        
        String originalDsl = figure.dslCode().code();
        String mappedDsl = applyDroneTypeMappings(originalDsl, droneTypeMapping);
        
        // Wrap the figure DSL content in a named figure block
        dslBuilder.append("    Figure \"").append(figure.code().toString()).append("\" {\n");
        
        // Insert the mapped DSL content (with proper indentation)
        String[] lines = mappedDsl.split("\n");
        for (String line : lines) {
            if (!line.trim().isEmpty() && !line.trim().startsWith("DSL version")) {
                dslBuilder.append("        ").append(line).append("\n");
            }
        }
        
        dslBuilder.append("    }\n\n");
    }

    private String applyDroneTypeMappings(String originalDsl, Map<String, String> droneTypeMapping) {
        String mappedDsl = originalDsl;
        
        // Apply drone type mappings by replacing drone type references
        for (Map.Entry<String, String> mapping : droneTypeMapping.entrySet()) {
            String droneType = mapping.getKey();
            String droneModel = mapping.getValue();
            
            // Replace drone type references in the DSL
            // This is a simplified approach - in a real implementation, you might want
            // to use a proper parser to ensure only valid references are replaced
            mappedDsl = mappedDsl.replaceAll("\\b" + droneType + "\\b", droneModel);
        }
        
        return mappedDsl;
    }

    private void generateTransition(StringBuilder dslBuilder) {
        dslBuilder.append("    Transition {\n");
        dslBuilder.append("        Duration 1;\n");
        dslBuilder.append("        AllDrones.move((0, 0, 10), 10, standardVelocity);\n");
        dslBuilder.append("    }\n\n");
    }

    private void generateFinishConfiguration(StringBuilder dslBuilder) {
        dslBuilder.append("FinishConfiguration {\n");
        dslBuilder.append("    AllDrones.lightsOff;\n");
        dslBuilder.append("    AllDrones.returnToBase(standardVelocity);\n");
        dslBuilder.append("}\n");
    }
}
