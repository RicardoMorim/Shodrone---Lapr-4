package eapli.shodrone.showproposal.domain.dto;

import eapli.shodrone.showrequest.domain.Place;
import eapli.shodrone.showrequest.domain.Time;
import eapli.shodrone.showrequest.domain.Duration;
import eapli.shodrone.showrequest.domain.ShowDescription;

import java.util.HashMap;
import java.util.Map;

/**
 * Data Transfer Object for ShowProposal.
 * Used to transfer proposal data between layers without exposing domain entities.
 */
public class ShowProposalDTO {

    /**
     * The proposal ID.
     */
    public Long id;

    /**
     * The associated show request ID.
     */
    public Long showRequestId;

    /**
     * The customer name.
     */
    public String customerName;

    /**
     * The customer VAT number.
     */
    public String customerVat;

    /**
     * The total number of drones.
     */
    public Integer totalDroneCount;

    /**
     * The proposal status.
     */
    public String status;

    /**
     * The creation date.
     */
    public String creationDate;

    /**
     * The user who created the proposal.
     */
    public String createdBy;

    /**
     * The show place.
     */
    public Place showPlace;

    /**
     * The show time.
     */
    public Time showTime;

    /**
     * The show duration.
     */
    public Duration duration;

    /**
     * The show description.
     */
    public ShowDescription showDescription;
    /**
     * The exclusivity contract details.
     */
    public String exclusivityContract;

    /**
     * The Position.
     */
    public String position;

    /**
     * The video file name (if video is attached).
     */
    public String videoFileName;

    /**
     * The video file path (if video is attached).
     */
    public String videoFilePath;

    /**
     * Whether the proposal has a video attached.
     */
    public boolean hasVideo;

    /**
     * Map of drone model names to their quantities
     */
    public Map<String, Integer> droneModelQuantities;

    /**
     * Instantiates a new Show proposal dto.
     */
    public ShowProposalDTO() {
        // Default constructor for framework usage
    }

    /**
     * Instantiates a new Show proposal dto.
     *
     * @param id                   the id
     * @param showRequestId        the show request id
     * @param customerName         the customer name
     * @param customerVat          the customer vat
     * @param totalDroneCount      the total drone count
     * @param status               the status
     * @param creationDate         the creation date
     * @param createdBy            the created by
     * @param showPlace            the show place
     * @param showTime             the show time
     * @param duration             the duration
     * @param showDescription      the show description
     * @param exclusivityContract  the exclusivity contract
     * @param videoFileName        the video file name
     * @param videoFilePath        the video file path
     * @param hasVideo             whether proposal has video
     * @param droneModelQuantities map of drone models and their quantities
     * @param position             the position
     */
    public ShowProposalDTO(Long id, Long showRequestId, String customerName, String customerVat,
                           Integer totalDroneCount, String status, String creationDate, String createdBy,
                           Place showPlace, Time showTime, Duration duration, ShowDescription showDescription,
                           String exclusivityContract, String videoFileName, String videoFilePath, 
                           boolean hasVideo, Map<String, Integer> droneModelQuantities, String position) {
        this.id = id;
        this.showRequestId = showRequestId;
        this.customerName = customerName;
        this.customerVat = customerVat;
        this.totalDroneCount = totalDroneCount;
        this.status = status;
        this.creationDate = creationDate;
        this.createdBy = createdBy;
        this.showPlace = showPlace;
        this.showTime = showTime;
        this.duration = duration;
        this.showDescription = showDescription;
        this.exclusivityContract = exclusivityContract;
        this.videoFileName = videoFileName;
        this.videoFilePath = videoFilePath;
        this.hasVideo = hasVideo;
        this.droneModelQuantities = droneModelQuantities != null ? droneModelQuantities : new HashMap<>();
        this.position = position;
    }
    @Override
    public String toString() {
        String videoInfo = hasVideo ? String.format(", video='%s'", videoFileName) : ", no video";
        String droneInfo = (droneModelQuantities != null && !droneModelQuantities.isEmpty()) ?
                String.format(", drones=%s", droneModelQuantities.toString()) : ", no drones specified";
        return String.format("ShowProposalDTO{id=%d, customerVat='%s', status='%s', droneCount=%d%s%s}",
                id, customerVat, status, totalDroneCount, videoInfo, droneInfo);
    }
}