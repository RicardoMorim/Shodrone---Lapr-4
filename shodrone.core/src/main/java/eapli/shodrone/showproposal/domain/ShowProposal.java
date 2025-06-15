package eapli.shodrone.showproposal.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.showproposal.services.ProposalDocumentGenerator;
import eapli.shodrone.showproposaltemplate.domain.ProposalTemplate;
import eapli.shodrone.showrequest.domain.*;
import jakarta.persistence.*;
import lombok.Getter;

import java.util.*;

/**
 * The type Show proposal.
 */
@Getter
@Entity
public class ShowProposal implements AggregateRoot<Long> {

    private static final long serialVersionUID = 1L;

    @Version
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "showrequest_id", nullable = false)
    private ShowRequest showRequest;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProposalStatus status;

    @Embedded
    @AttributeOverride(name = "username", column = @Column(name = "created_by"))
    private CreatedBy createdBy;

    @Embedded
    @AttributeOverride(name = "creationDateTime", column = @Column(name = "creation_date"))
    private CreationDate creationDate;

    @Embedded
    @AttributeOverride(name = "street", column = @Column(name = "proposal_place_street"))
    @AttributeOverride(name = "city", column = @Column(name = "proposal_place_city"))
    @AttributeOverride(name = "zipCode", column = @Column(name = "proposal_place_zipcode"))
    @AttributeOverride(name = "country", column = @Column(name = "proposal_place_country"))
    private Place showPlace;

    @Embedded
    @AttributeOverride(name = "showDateTime", column = @Column(name = "proposal_show_datetime"))
    private Time showTime;

    @Embedded
    @AttributeOverride(name = "minutes", column = @Column(name = "proposal_duration_minutes"))
    private Duration duration;

    @Embedded
    @AttributeOverride(name = "description", column = @Column(name = "proposal_show_description"))
    private ShowDescription showDescription;

    @Embedded
    private VATNumber customerVat;

    @Embedded
    private ExclusivityRequirements exclusivityContract;

    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "fileName", column = @Column(name = "video_filename")),
        @AttributeOverride(name = "filePath", column = @Column(name = "video_file_path")),
        @AttributeOverride(name = "fileFormat", column = @Column(name = "video_file_format")),
        @AttributeOverride(name = "fileSize", column = @Column(name = "video_file_size")),
        @AttributeOverride(name = "uploadTimestamp", column = @Column(name = "video_upload_timestamp")),
        @AttributeOverride(name = "videoContent", column = @Column(name = "video_content")),
        @AttributeOverride(name = "mimeType", column = @Column(name = "video_mime_type"))
    })
    private VideoFile videoFile;

    @OneToMany(mappedBy = "showProposal", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ShowProposalFigure> figures = new ArrayList<>();

    @OneToMany(mappedBy = "showProposal", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ShowProposalDrone> proposalDrones = new ArrayList<>();

    @Column(name = "total_drone_count")
    private int totalDroneCount;

    /**
     * Instantiates a new Show proposal.
     */
    protected ShowProposal() {
        // for ORM
    }

    /**
     * NEW CONSTRUCTOR for US310 - Updated to remove TotalDroneCount parameter
     * Instantiates a new Show proposal.
     *
     * @param showRequest the show request
     * @param createdBy   the user who created the proposal
     */
    public ShowProposal(ShowRequest showRequest, CreatedBy createdBy) {
        Preconditions.noneNull(showRequest, "ShowRequest cannot be null");
        Preconditions.noneNull(createdBy, "CreatedBy cannot be null");

        this.showRequest = showRequest;       
        this.createdBy = createdBy;
        this.creationDate = CreationDate.now();
        this.status = ProposalStatus.PENDING;
        this.customerVat = showRequest.getCustomer().identity();
        this.totalDroneCount = 0; // Initialize to zero

        // Place - create new instance
        Place originalPlace = showRequest.getPlace();
        this.showPlace = Place.valueOf(
                originalPlace.street(),
                originalPlace.city(),
                originalPlace.zipCode(),
                originalPlace.country()
        );

        // Time - create new instance
        Time originalTime = showRequest.getTime();
        this.showTime = Time.valueOf(originalTime.dateTime());

        // Duration - create new instance
        Duration originalDuration = showRequest.getDuration();
        this.duration = Duration.valueOf(originalDuration.minutes());

        this.videoFile = null;

        // ShowDescription - create new instance
        ShowDescription originalDescription = showRequest.getDescription();
        this.showDescription = ShowDescription.valueOf(originalDescription.value());
    }

    /**
     * Secondary constructor - Updated to remove TotalDroneCount parameter
     * Instantiates a new Show proposal.
     *
     * @param showRequest     the show request
     * @param createdby       the createdby
     * @param place           the place
     * @param time            the time
     * @param duration        the duration
     * @param showDescription the show description
     * @param contract        the contract
     */
    public ShowProposal(ShowRequest showRequest, CreatedBy createdby, Place place, Time time, Duration duration, ShowDescription showDescription, ExclusivityRequirements contract) {
        Preconditions.noneNull(showRequest, "ShowRequest cannot be null");
        Preconditions.noneNull(createdby, "CreatedBy cannot be null");
        Preconditions.noneNull(place, "Place cannot be null");
          this.customerVat = showRequest.getCustomer().identity();
        this.showRequest = showRequest;
        this.createdBy = createdby;
        this.creationDate = CreationDate.now();
        this.status = ProposalStatus.PENDING;
        this.showPlace = place;
        this.showTime = time;
        this.duration = duration;
        this.showDescription = showDescription;
        this.exclusivityContract = contract;
        this.videoFile = null;
        this.totalDroneCount = 0; // Initialize to zero
    }

    /**
     * Gets the total number of drones in this proposal.
     * Uses the cached value stored in the database for efficiency.
     *
     * @return the total drone count
     */
    public int getTotalDroneCount() {
        return this.totalDroneCount;
    }

    /**
     * Recalculates and updates the total drone count from all drone models.
     * Call this method whenever drone quantities change.
     */
    private void recalculateTotalDroneCount() {
        this.totalDroneCount = proposalDrones.stream()
                .mapToInt(ShowProposalDrone::getQuantity)
                .sum();
    }

    /**
     * Generates the PDF download URL for this proposal.
     * Replaces {id} placeholder with the actual proposal ID.
     *
     * @return the PDF download URL
     */
    public String getPdfDownloadUrl() {
        return String.format("http://localhost:8080/api/proposals/%s/pdf", this.id);
    }

    /**
     * Add figure.
     *
     * @param proposalFigure the proposal figure
     */
    public void addFigure(ShowProposalFigure proposalFigure) {
        Preconditions.nonNull(proposalFigure, "Figure cannot be null");

        // Rule: Only active figures
        if (!proposalFigure.getFigure().isActive()) {
            throw new IllegalArgumentException("Only active figures can be added.");
        }

        // Rule: No consecutive duplicates
        Optional<ShowProposalFigure> last = getLastFigure();
        if (last.isPresent() && last.get().getFigure().identity().equals(proposalFigure.getFigure().identity())) {
            throw new IllegalArgumentException("Cannot add the same figure consecutively.");
        }

        proposalFigure.setShowProposal(this);

        figures.add(proposalFigure);
    }

    /**
     * Gets last figure.
     *
     * @return the last figure
     */
    public Optional<ShowProposalFigure> getLastFigure() {
        if (figures.isEmpty()) return Optional.empty();
        return Optional.of(figures.get(figures.size() - 1));
    }

    /**
     * Gets figures.
     *
     * @return the figures
     */
    public List<ShowProposalFigure> getFigures() {
        return Collections.unmodifiableList(figures);
    }

    @Override
    public Long identity() {
        return this.id;
    }

    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof ShowProposal)) {
            return false;
        }
        final ShowProposal that = (ShowProposal) other;
        if (this == that) {
            return true;
        }
        return identity().equals(that.identity()) &&
                showRequest.equals(that.showRequest) &&
                status == that.status &&
                getTotalDroneCount() == that.getTotalDroneCount() && // Updated to use method
                createdBy.equals(that.createdBy);
    }

    @Override
    public boolean equals(final Object o) {
        return DomainEntities.areEqual(this, o);
    }

    @Override
    public int hashCode() {
        return DomainEntities.hashCode(this);
    }

    /**
     * Send to client.
     */
    public void sendToClient() {
        if (this.status != ProposalStatus.PENDING) {
            throw new IllegalStateException("Proposal can only be sent if it's in PENDING status.");
        }
        this.status = ProposalStatus.SENT;
    }

    /**
     * Adds a video file to this proposal.
     * If a video already exists, it will be replaced.
     *
     * @param videoFile the video file to add
     * @throws IllegalArgumentException if videoFile is null
     */
    public void addVideo(VideoFile videoFile) {
        Preconditions.noneNull(videoFile, "Video file cannot be null");
        this.videoFile = videoFile;
    }

    /**
     * Removes the video file from this proposal.
     */
    public void removeVideo() {
        this.videoFile = null;
    }

    /**
     * Checks if this proposal has a video file.
     *
     * @return true if a video file is present, false otherwise
     */
    public boolean hasVideo() {
        return this.videoFile != null;
    }

    /**
     * Gets the video file associated with this proposal.
     *
     * @return an Optional containing the video file, or empty if no video is present
     */
    public Optional<VideoFile> getVideoFile() {
        return Optional.ofNullable(this.videoFile);
    }

    /**
     * Mark show created.
     */
    public void markShowCreated() {
        if (this.status != ProposalStatus.ACCEPTED) {
            throw new IllegalStateException("Proposal can only be marked as created if it's in ACCEPTED status.");
        }
        this.status = ProposalStatus.SHOW_CREATED;
    }

    /**
     * Mark as sent.
     */
    public void markAsSent() {
        if (this.status != ProposalStatus.PENDING) {
            throw new IllegalStateException("Proposal can only be marked as sent if its pending.");
        }
        this.status = ProposalStatus.SENT;
    }

    /**
     * Mark show accepted.
     */
    public void markShowAccepted() {
        if (this.status != ProposalStatus.SENT) {
            throw new IllegalStateException("Proposal can only be accepted if it's in SENT status.");
        }
        this.status = ProposalStatus.ACCEPTED;
    }

    /**
     * Mark show rejected.
     */
    public void markShowRejected() {
        if (this.status != ProposalStatus.SENT) {
            throw new IllegalStateException("Proposal can only be rejected if it's in SENT status.");
        }
        this.status = ProposalStatus.REJECTED;
    }

    /**
     * Adds or updates the quantity of a specific drone model in the proposal.
     * If newTotalQuantity is 0, the drone model is removed.
     *
     * @param droneModel       the drone model to add/update
     * @param newTotalQuantity the new total desired quantity for this model (0 to remove)
     * @throws IllegalStateException if the proposal is not in PENDING status
     */
    public void addDroneModel(DroneModel droneModel, int newTotalQuantity) {
        Preconditions.noneNull(droneModel);
        Preconditions.ensure(newTotalQuantity >= 0, "Quantity cannot be negative.");
        if (this.status != ProposalStatus.PENDING) {
            throw new IllegalStateException("Drones can only be managed for PENDING proposals.");
        }

        Optional<ShowProposalDrone> existingEntry = proposalDrones.stream()
                .filter(spd -> spd.getDroneModel().equals(droneModel))
                .findFirst();        if (newTotalQuantity == 0) {
            existingEntry.ifPresent(proposalDrones::remove);
        } else {
            if (existingEntry.isPresent()) {
                existingEntry.get().updateQuantity(newTotalQuantity);
            } else {
                proposalDrones.add(new ShowProposalDrone(this, droneModel, newTotalQuantity));
            }
        }
        
        // Update the total count
        recalculateTotalDroneCount();
    }

    /**
     * Removes a specified quantity of a drone model from the proposal.
     * If the quantity to remove is greater than or equal to the current quantity, the model is removed entirely.
     *
     * @param droneModelName   the name of the drone model
     * @param quantityToRemove the quantity to remove
     * @throws IllegalArgumentException if the drone model is not found in the proposal
     * @throws IllegalStateException    if the proposal is not in PENDING status
     */
    public void removeDroneQuantity(String droneModelName, int quantityToRemove) {
        Preconditions.nonEmpty(droneModelName, "Drone model name cannot be empty.");
        Preconditions.ensure(quantityToRemove > 0, "Quantity to remove must be positive.");
        if (this.status != ProposalStatus.PENDING) {
            throw new IllegalStateException("Drones can only be managed for PENDING proposals.");
        }

        Optional<ShowProposalDrone> existingEntry = proposalDrones.stream()
                .filter(spd -> spd.getDroneModel().identity().equals(droneModelName))
                .findFirst();

        if (existingEntry.isEmpty()) {
            throw new IllegalArgumentException("Drone model '" + droneModelName + "' not found in this proposal.");
        }        ShowProposalDrone entry = existingEntry.get();
        if (quantityToRemove >= entry.getQuantity()) {
            proposalDrones.remove(entry);
        } else {
            entry.updateQuantity(entry.getQuantity() - quantityToRemove);
        }
        
        // Update the total count
        recalculateTotalDroneCount();
    }

    /**
     * Removes a drone model entirely from the proposal.
     *
     * @param droneModelName the name of the drone model to remove
     * @throws IllegalStateException if the proposal is not in PENDING status
     */
    public void removeDroneModel(String droneModelName) {
        Preconditions.nonEmpty(droneModelName, "Drone model name cannot be empty.");
        if (this.status != ProposalStatus.PENDING) {
            throw new IllegalStateException("Drones can only be managed for PENDING proposals.");
        }        proposalDrones.removeIf(spd -> spd.getDroneModel().identity().equals(droneModelName));
        
        // Update the total count
        recalculateTotalDroneCount();
    }

    /**
     * Gets the quantity of a specific drone model in the proposal.
     *
     * @param droneModel the drone model
     * @return the quantity, or 0 if the model is not in the proposal
     */
    public int getDroneQuantityForModel(DroneModel droneModel) {
        Preconditions.noneNull(droneModel);
        return proposalDrones.stream()
                .filter(spd -> spd.getDroneModel().equals(droneModel))
                .mapToInt(ShowProposalDrone::getQuantity)
                .findFirst()
                .orElse(0);
    }

    /**
     * Gets a map of drone model names to their quantities in this proposal.
     *
     * @return an unmodifiable map of drone model names to quantities
     */
    public Map<String, Integer> getDroneModelQuantitiesMap() {
        Map<String, Integer> modelQuantities = new HashMap<>();
        for (ShowProposalDrone spd : this.proposalDrones) {
            modelQuantities.put(spd.getDroneModel().identity(), spd.getQuantity());
        }
        return Collections.unmodifiableMap(modelQuantities);
    }

    /**
     * Gets all drone models in this proposal
     *
     * @return the proposal drones
     */
    public List<ShowProposalDrone> getProposalDrones() {
        return Collections.unmodifiableList(new ArrayList<>(proposalDrones));
    }

    /**
     * Generates a proposal document using the provided template and document generator.
     * This method delegates to the document generator service to create a formatted document
     * with all proposal data resolved in the template placeholders.
     *
     * @param template          the validated template to use for document generation
     * @param documentGenerator the service responsible for generating the document
     * @return the generated document as a DTO
     * @throws IllegalArgumentException if template or generator is null, or template is invalid
     */
    public GeneratedProposalDocument generateDocument(ProposalTemplate template, ProposalDocumentGenerator documentGenerator) {
        Preconditions.noneNull(template, documentGenerator, "Template and DocumentGenerator cannot be null");
        return documentGenerator.generateAndSaveDocument(this, template);
    }
}