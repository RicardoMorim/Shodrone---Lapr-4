package eapli.shodrone.showproposal.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.showrequest.domain.*;
import jakarta.persistence.*;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;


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
    @AttributeOverride(name = "count", column = @Column(name = "total_drone_count"))
    private TotalDroneCount totalDroneCount;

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
    private VideoFile videoFile;


    @OneToMany(mappedBy = "showProposal", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ShowProposalFigure> figures = new ArrayList<>();


    /**
     * Instantiates a new Show proposal.
     */
    protected ShowProposal() {
        // for ORM
    }

    /**
     * NEW CONSTRUCTOR for US310
     * Instantiates a new Show proposal.
     *
     * @param showRequest     the show request
     * @param totalDroneCount the total drone count
     * @param createdBy       the user who created the proposal
     */
    public ShowProposal(ShowRequest showRequest, TotalDroneCount totalDroneCount, CreatedBy createdBy) {
        Preconditions.noneNull(showRequest, "ShowRequest cannot be null");
        Preconditions.noneNull(totalDroneCount, "TotalDroneCount cannot be null");
        Preconditions.noneNull(createdBy, "CreatedBy cannot be null");

        this.showRequest = showRequest;
        this.totalDroneCount = totalDroneCount;
        this.createdBy = createdBy;
        this.creationDate = CreationDate.now();
        this.status = ProposalStatus.PENDING;
        this.customerVat = showRequest.getCustomer().identity();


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

        // ShowDescription - create new instance
        ShowDescription originalDescription = showRequest.getDescription();
        this.showDescription = ShowDescription.valueOf(originalDescription.value());
    }

    /**
     * Instantiates a new Show proposal.
     *
     * @param showRequest     the show request
     * @param totalDroneCount the total drone count
     * @param createdby       the createdby
     * @param place           the place
     * @param time            the time
     * @param duration        the duration
     * @param showDescription the show description
     * @param contract        the contract
     */
    public ShowProposal(ShowRequest showRequest, TotalDroneCount totalDroneCount, CreatedBy createdby, Place place, Time time, Duration duration, ShowDescription showDescription, ExclusivityRequirements contract){
        Preconditions.noneNull(showRequest, "ShowRequest cannot be null");
        Preconditions.noneNull(totalDroneCount, "TotalDroneCount cannot be null");
        Preconditions.noneNull(createdby, "CreatedBy cannot be null");
        Preconditions.isPositive(totalDroneCount.value(), "Drone count must be positive");
        Preconditions.noneNull(place, "Place cannot be null");
        this.customerVat = showRequest.getCustomer().identity();
        this.showRequest = showRequest;
        this.totalDroneCount = totalDroneCount;
        this.createdBy = createdby;
        this.creationDate = CreationDate.now();
        this.status = ProposalStatus.PENDING;
        this.showPlace = place;
        this.creationDate =  CreationDate.now();
        this.showTime = time;
        this.duration = duration;
        this.showDescription = showDescription;
        this.exclusivityContract = contract;
    }

    /**
     * Add figure.
     *
     * @param proposalFigure the proposal figure
     */
// For US312: Add figures to the proposal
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

        /* Rule: Mapping must be complete (implement this check in ShowProposalFigure)
        if (!proposalFigure.isMappingComplete()) {
            throw new IllegalArgumentException("Mapping is incomplete.");
        } */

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
                totalDroneCount.equals(that.totalDroneCount) &&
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
            throw new IllegalStateException("Proposal can only be marked as created if it's in CREATED status.");
        }
        this.status = ProposalStatus.SHOW_CREATED;
    }

    /**
     * Mark as sent.
     */
    public void markAsSent(){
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
}