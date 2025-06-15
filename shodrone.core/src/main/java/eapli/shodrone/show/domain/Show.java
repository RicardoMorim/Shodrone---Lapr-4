package eapli.shodrone.show.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showrequest.domain.*;
import jakarta.persistence.*;
import lombok.Getter;

import java.util.Objects;

/**
 * The type Show.
 */
@Getter
@Entity
public class Show implements AggregateRoot<Long> {

    private static final long serialVersionUID = 1L;

    @Version
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "showProposal_id", nullable = false)
    private ShowProposal originatingProposal;

    @Embedded
    private Place place;

    @Embedded
    @AttributeOverride(name = "dateTime", column = @Column(name = "show_datetime"))
    private Time showTime;

    @Embedded
    @AttributeOverride(name = "count", column = @Column(name = "drone_count"))
    private RequestedDroneCount droneCount;

    @Embedded
    @AttributeOverride(name = "minutes", column = @Column(name = "show_duration_minutes"))
    private Duration duration; // Reusing Duration VO

    @Embedded
    @AttributeOverride(name = "figureDescription", column = @Column(name = "show_description"))
    private ShowDescription showDescription; // Reusing ShowDescription VO

    @Embedded
    private ExclusivityRequirements exclusivityContract;

    @Column(name = "total_drone_count")
    private int totalDroneCount;

    /**
     * Instantiates a new Show.
     */
    protected Show() {
        // for ORM
    }


    /**
     * Instantiates a new Show.
     *
     * @param originatingProposal the originating proposal
     */
    public Show(ShowProposal originatingProposal) {
        Preconditions.noneNull(originatingProposal);        this.originatingProposal = originatingProposal;

        // Initialize proposal fields from the request
        this.showTime = this.originatingProposal.getShowTime();
        this.droneCount = RequestedDroneCount.valueOf(this.originatingProposal.getTotalDroneCount());
        this.duration = this.originatingProposal.getDuration();
        this.showDescription = this.originatingProposal.getShowDescription();
        this.exclusivityContract = this.originatingProposal.getExclusivityContract();
        this.place = this.originatingProposal.getShowPlace();
        
        // Set the total drone count from the proposal
        this.totalDroneCount = this.originatingProposal.getTotalDroneCount();
    }

    @Override
    public Long identity() {
        return this.id;
    }


    /**
     * Location string.
     *
     * @return the string
     */
    public String location() {
        return this.place != null ? this.place.toString() : "";
    }

    /**
     * Gets the total number of drones in this show.
     *
     * @return the total drone count
     */
    public int getTotalDroneCount() {
        return this.totalDroneCount;
    }

    /**
     * Show date java . time . local date.
     *
     * @return the java . time . local date
     */
    public java.time.LocalDate showDate() {
        return this.showTime != null ? this.showTime.dateTime().toLocalDate() : null;
    }

    /**
     * Show time java . time . local time.
     *
     * @return the java . time . local time
     */
    public java.time.LocalTime showTime() {
        return this.showTime != null ? this.showTime.dateTime().toLocalTime() : null;
    }

    /**
     * Duration string.
     *
     * @return the string
     */
    public String duration() {
        return this.duration != null ? this.duration.toString() : "";
    }
    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof Show)) {
            return false;
        }
        final Show that = (Show) other;
        if (this == that) {
            return true;
        }
        return identity().equals(that.identity()) &&
                originatingProposal.equals(that.originatingProposal) &&
                showTime.equals(that.showTime) &&
                droneCount.equals(that.droneCount) &&
                duration.equals(that.duration) &&
                showDescription.equals(that.showDescription) &&
                exclusivityContract.equals(that.exclusivityContract);
    }
    @Override
    public boolean equals(final Object o) {
        return DomainEntities.areEqual(this, o);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}
