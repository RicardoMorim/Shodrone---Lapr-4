package eapli.shodrone.showProposal.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.showrequest.domain.*;
import jakarta.persistence.*;
import lombok.Getter;

import java.util.Objects;

/**
 * The type Show proposal.
 */
@Getter
@Entity
public class ShowProposal implements AggregateRoot<Long> {

    private static final long serialVersionUID = 1L;

    @Version
    private Long version;

    @Embedded
    private Place place;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "showrequest_id", nullable = false)
    private ShowRequest originatingRequest;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProposalStatus status;

    @Embedded
    @AttributeOverride(name = "dateTime", column = @Column(name = "proposal_show_datetime"))
    private Time showTime; // Reusing Time VO from ShowRequest for now

    @Embedded
    @AttributeOverride(name = "count", column = @Column(name = "proposal_drone_count"))
    private RequestedDroneCount droneCount; // Reusing RequestedDroneCount VO

    @Embedded
    @AttributeOverride(name = "minutes", column = @Column(name = "proposal_duration_minutes"))
    private Duration duration; // Reusing Duration VO

    @Embedded
    @AttributeOverride(name = "figureDescription", column = @Column(name = "proposal_show_description"))
    private ShowDescription showDescription; // Reusing ShowDescription VO

    @Embedded
    private ExclusivityContract exclusivityContract;

    /**
     * Instantiates a new Show proposal.
     */
    protected ShowProposal() {
        // for ORM
    }

    /**
     * Instantiates a new Show proposal.
     *
     * @param originatingRequest         the originating request
     * @param initialExclusivityContract the initial exclusivity contract
     */
    public ShowProposal(ShowRequest originatingRequest, ExclusivityContract initialExclusivityContract) {
        Preconditions.noneNull(originatingRequest, initialExclusivityContract);

        this.originatingRequest = originatingRequest;
        this.status = ProposalStatus.DRAFT; // Default status for a new proposal

        // Initialize proposal fields from the request
        this.place = originatingRequest.getPlace();
        this.showTime = originatingRequest.getTime();
        this.droneCount = originatingRequest.getRequestedDroneCount();
        this.duration = originatingRequest.getDuration();
        this.showDescription = originatingRequest.getDescription();
        this.exclusivityContract = ExclusivityContract.valueOf(originatingRequest.getExclusivityRequirements().value());
    }

    public VATNumber getCustomerVat() {
        return this.originatingRequest.getCustomer().identity();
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
                originatingRequest.equals(that.originatingRequest) && // Compare by originating request's identity
                status == that.status &&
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
        return Objects.hash(id); // Simplified hashCode, consider more fields if needed for sets/maps
    }

    /**
     * Send to client.
     */
// Methods to change proposal status, update details, etc. can be added later
    public void sendToClient() {
        if (this.status != ProposalStatus.DRAFT) {
            throw new IllegalStateException("Proposal can only be sent if it's in DRAFT status.");
        }
        this.status = ProposalStatus.SENT;
    }
}