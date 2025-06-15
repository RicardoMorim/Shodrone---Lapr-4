package eapli.shodrone.showproposal.domain.dto;

import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.ShowProposalFigure;
import eapli.shodrone.showproposal.domain.VideoFile;

import java.util.ArrayList;
import java.util.List;

/**
 * Mapper for converting ShowProposal domain entities to DTOs.
 * Follows the Adapter pattern to decouple domain model from presentation layer.
 */
public class ShowProposalDTOMapper {

    /**
     * Converts a ShowProposal domain entity to a DTO.
     *
     * @param proposal the proposal domain entity
     * @return the proposal DTO, or null if input is null
     */
    public ShowProposalDTO toDTO(ShowProposal proposal) {
        if (proposal == null) {
            return null;
        }

        // Extract customer information
        String customerName = extractCustomerName(proposal);
        String customerVat = proposal.getCustomerVat().toString();        // Extract exclusivity contract details
        String exclusivityDetails = proposal.getExclusivityContract() != null
                ? proposal.getExclusivityContract().toString()
                : "";        // Extract video information
        String videoFileName = null;
        String videoFilePath = null;
        boolean hasVideo = false;

        if (proposal.getVideoFile().isPresent()) {
            hasVideo = true;
            VideoFile video = proposal.getVideoFile().get();
            videoFileName = video.getFileName();
            videoFilePath = video.getFilePath();
        }

        ShowProposalFigure lastFigure = proposal.getLastFigure().orElse(null);
        int position = lastFigure != null ? lastFigure.getPosition() : 0;
        return new ShowProposalDTO(
                proposal.getId(),
                proposal.getShowRequest().identity(),
                customerName,
                customerVat,
                proposal.getTotalDroneCount(),
                proposal.getStatus().toString(),
                proposal.getCreationDate().toString(),
                proposal.getCreatedBy().value(),
                proposal.getShowPlace(),
                proposal.getShowTime(),
                proposal.getDuration(),
                proposal.getShowDescription(),
                exclusivityDetails,
                videoFileName,
                videoFilePath,
                hasVideo,
                proposal.getDroneModelQuantitiesMap(),
                String.valueOf(position)
        );
    }

    /**
     * Converts an iterable of ShowProposal entities to a list of DTOs.
     *
     * @param proposals the proposals iterable
     * @return list of proposal DTOs
     */
    public List<ShowProposalDTO> toDTOList(Iterable<ShowProposal> proposals) {
        List<ShowProposalDTO> dtoList = new ArrayList<>();

        if (proposals != null) {
            for (ShowProposal proposal : proposals) {
                ShowProposalDTO dto = toDTO(proposal);
                dtoList.add(dto);
            }
        }

        return dtoList;
    }

    /**
     * Extracts customer name from the proposal.
     * Helper method to handle potential null values gracefully.
     *
     * @param proposal the proposal
     * @return the customer name or a default value
     */
    private String extractCustomerName(ShowProposal proposal) {
        try {
            // Note: Customer entity structure may vary - adjust based on actual implementation
            return proposal.getShowRequest().getCustomer().toString();
        } catch (Exception e) {
            return "Unknown Customer";
        }
    }
}