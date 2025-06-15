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

    /**
     * Gets drone count.
     *
     * @return the drone count
     */
// Getters and Setters
    public Integer getDroneCount() {
        return droneCount;
    }

    /**
     * Sets drone count.
     *
     * @param droneCount the drone count
     */
    public void setDroneCount(Integer droneCount) {
        this.droneCount = droneCount;
    }

    /**
     * Gets show date time.
     *
     * @return the show date time
     */
    public LocalDateTime getShowDateTime() {
        return showDateTime;
    }

    /**
     * Sets show date time.
     *
     * @param showDateTime the show date time
     */
    public void setShowDateTime(LocalDateTime showDateTime) {
        this.showDateTime = showDateTime;
    }

    /**
     * Gets duration minutes.
     *
     * @return the duration minutes
     */
    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    /**
     * Sets duration minutes.
     *
     * @param durationMinutes the duration minutes
     */
    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    /**
     * Gets show description.
     *
     * @return the show description
     */
    public String getShowDescription() {
        return showDescription;
    }

    /**
     * Sets show description.
     *
     * @param showDescription the show description
     */
    public void setShowDescription(String showDescription) {
        this.showDescription = showDescription;
    }

    /**
     * Gets exclusivity requirements.
     *
     * @return the exclusivity requirements
     */
    public String getExclusivityRequirements() {
        return exclusivityRequirements;
    }

    /**
     * Sets exclusivity requirements.
     *
     * @param exclusivityRequirements the exclusivity requirements
     */
    public void setExclusivityRequirements(String exclusivityRequirements) {
        this.exclusivityRequirements = exclusivityRequirements;
    }

    /**
     * Gets place.
     *
     * @return the place
     */
    public Place getPlace() {
        return place;
    }

    /**
     * Sets place.
     *
     * @param place the place
     */
    public void setPlace(Place place) {
        this.place = place;
    }

    @Override
    public String toString() {
        return String.format("ShowProposalCreationDTO{droneCount=%d, showDateTime=%s, duration=%d min, description='%s'}",
                droneCount, showDateTime, durationMinutes, showDescription);
    }
}