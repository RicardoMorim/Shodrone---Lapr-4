package eapli.shodrone.showproposal.domain.dto;

import eapli.shodrone.showrequest.domain.Place;

import java.time.LocalDateTime;

/**
 * Data Transfer Object for creating show proposals with custom values.
 * Allows modification of any field from the original show request.
 */
public class ShowProposalCreationDTO {

    private Integer droneCount;
    private LocalDateTime showDateTime;
    private Integer durationMinutes;
    private String showDescription;
    private String exclusivityRequirements;
    private Place place;

    /**
     * Default constructor.
     */
    public ShowProposalCreationDTO() {
        // Default constructor
    }

    // Getters and Setters
    public Integer getDroneCount() {
        return droneCount;
    }

    public void setDroneCount(Integer droneCount) {
        this.droneCount = droneCount;
    }

    public LocalDateTime getShowDateTime() {
        return showDateTime;
    }

    public void setShowDateTime(LocalDateTime showDateTime) {
        this.showDateTime = showDateTime;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getShowDescription() {
        return showDescription;
    }

    public void setShowDescription(String showDescription) {
        this.showDescription = showDescription;
    }

    public String getExclusivityRequirements() {
        return exclusivityRequirements;
    }

    public void setExclusivityRequirements(String exclusivityRequirements) {
        this.exclusivityRequirements = exclusivityRequirements;
    }

    public Place getPlace() {
        return place;
    }

    public void setPlace(Place place) {
        this.place = place;
    }

    @Override
    public String toString() {
        return String.format("ShowProposalCreationDTO{droneCount=%d, showDateTime=%s, duration=%d min, description='%s'}",
                droneCount, showDateTime, durationMinutes, showDescription);
    }
}