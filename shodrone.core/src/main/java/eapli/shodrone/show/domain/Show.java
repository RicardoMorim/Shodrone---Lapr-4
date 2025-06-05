package eapli.shodrone.show.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.showProposal.domain.ExclusivityContract;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showrequest.domain.*;
import jakarta.persistence.*;
import lombok.Getter;

import java.util.Objects;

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
    private Duration duration;

    @Embedded
    @AttributeOverride(name = "figureDescription", column = @Column(name = "show_description"))
    private ShowDescription showDescription; // Reusing ShowDescription VO

    @Embedded
    private ExclusivityContract exclusivityContract;

    /**
     * Instantiates a new Show.
     */
    protected Show() {
        // for ORM
    }

    /**
     * Instantiates a new Show.
     *
     * @param originatingProposal         the originating proposal
     * @param exclusivityContract the initial exclusivity contract
     */
    public Show(ShowProposal originatingProposal, ExclusivityContract exclusivityContract) {
        Preconditions.noneNull(this.originatingProposal, exclusivityContract);

        this.originatingProposal = this.originatingProposal;

        // Initialize show fields from the proposal
        this.place = this.originatingProposal.getPlace();
        this.showTime = this.originatingProposal.getShowTime();
        this.droneCount = this.originatingProposal.getDroneCount();
        this.duration = this.originatingProposal.getDuration();
        this.showDescription = this.originatingProposal.getShowDescription();
        this.exclusivityContract = ExclusivityContract.valueOf(this.originatingProposal.getExclusivityContract().value());
    }

    @Override
    public Long identity() {
        return this.id;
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
                place.equals(that.place) &&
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
