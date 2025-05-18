package eapli.shodrone.showrequest.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.customer.domain.Customer; // Import Customer
import eapli.shodrone.figure.domain.FigureCode;
import jakarta.persistence.*;
import lombok.Getter; // Using Lombok Getter for brevity
import org.eclipse.persistence.annotations.PrimaryKey;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Represents a request for a drone show made by a customer.
 * This is the Aggregate Root for the Show Request Management context.
 */
@Entity
@Getter
public class ShowRequest implements AggregateRoot<Long> {

    private static final long serialVersionUID = 1L;

    @Version
    private Long version;


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "show_request_id") // Explicit column name for the generated ID
    private Long id; // Simple Long ID for JPA auto-generation


    @ManyToOne(fetch = FetchType.LAZY, optional = false) // Many requests can belong to one customer
    @JoinColumn(name = "VAT_NUMBER") // Name of the foreign key column
    private Customer customer;

    @Embedded
    private Place place;

    @Embedded
    private Time time;

    @Embedded
    private RequestedDroneCount requestedDroneCount;

    @Embedded
    private Duration duration;

    @Embedded
    private ShowDescription description;

    @Embedded
    private ExclusivityRequirements exclusivityRequirements;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestStatus status;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false, updatable = false) // Should not be updated after creation
    private LocalDateTime createdAt;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "SHOWREQUEST_FIGURES", joinColumns = @JoinColumn(name = "showrequest_id"))
    @Column(name = "figure_code")
    private Set<FigureCode> selectedCatalogueFigures = new HashSet<>();

    // Constructor for JPA
    protected ShowRequest() {
    }

    /**
     * Creates a new ShowRequest.
     *
     * @param customer                The customer making the request.
     * @param place                   The requested location.
     * @param time                    The requested time.
     * @param requestedDroneCount     The number of drones requested.
     * @param duration                The requested duration.
     * @param description             The figureDescription of the show.
     * @param exclusivityRequirements Any exclusivity requirements.
     */
    public ShowRequest(
            final Customer customer,
            final Place place,
            final Time time,
            final RequestedDroneCount requestedDroneCount,
            final Duration duration,
            final ShowDescription description,
            final ExclusivityRequirements exclusivityRequirements, Set<FigureCode> selectedFigures) {

        Preconditions.nonNull(customer, "Customer cannot be null");
        Preconditions.nonNull(place, "Place cannot be null");
        Preconditions.nonNull(time, "Time cannot be null");
        Preconditions.nonNull(requestedDroneCount, "Requested drone count cannot be null");
        Preconditions.nonNull(duration, "Duration cannot be null");
        Preconditions.nonNull(description, "FigureDescription cannot be null");
        Preconditions.nonNull(exclusivityRequirements, "Exclusivity requirements cannot be null (can be empty)");

        this.customer = customer;
        this.place = place;
        this.time = time;
        this.requestedDroneCount = requestedDroneCount;
        this.duration = duration;
        this.description = description;
        this.exclusivityRequirements = exclusivityRequirements;

        this.status = RequestStatus.PENDING;
        this.createdAt = LocalDateTime.now();
        this.selectedCatalogueFigures = selectedFigures != null ? selectedFigures : new HashSet<>();
    }

    public ShowRequest(final Customer customer, final Place place, final Time time,
                       final RequestedDroneCount requestedDroneCount, final Duration duration,
                       final ShowDescription showDescription, final ExclusivityRequirements exclusivityRequirements) {
        this(customer, place, time, requestedDroneCount, duration, showDescription, exclusivityRequirements, new HashSet<>());
    }

    @Override
    public boolean sameAs(final Object other) {
        if (!(other instanceof ShowRequest that)) {
            return false;
        }
        if (this == that) {
            return true;
        }
        if (this.id != null && that.id != null) { // If both have been persisted
            return this.id.equals(that.id);
        }


        if (this.id == null && that.id == null) {
            return this.customer.equals(that.customer) &&
                    this.time.equals(that.time) &&
                    this.place.equals(that.place) &&
                    this.createdAt.equals(that.createdAt) &&
                    this.description.equals(that.description) &&
                    this.exclusivityRequirements.equals(that.exclusivityRequirements);
        }

        return false; // one of them has id the other doesnt, so they are different
    }


    @Override
    public Long identity() {
        return this.id != null ? this.id : null;
    }


    /**
     * Marks the request as cancelled.
     * Can only be cancelled if in PENDING state.
     *
     * @throws IllegalStateException if the request is not in PENDING state.
     */
    public void cancel() {
        if (this.status != RequestStatus.PENDING) {
            throw new IllegalStateException("Cannot cancel a show request that is not PENDING. Current status: " + this.status);
        }
        this.status = RequestStatus.CANCELLED;
    }

    /**
     * Marks the request as having a proposal created.
     * Typically called when a ShowProposal is successfully generated from this request.
     *
     * @throws IllegalStateException if the request is not in PENDING state.
     */
    public void markAsProposalCreated() {
        if (this.status != RequestStatus.PENDING) {
            throw new IllegalStateException("Cannot mark proposal created for a request not in PENDING state. Current status: " + this.status);
        }
        this.status = RequestStatus.PROPOSAL_CREATED;
    }

    public boolean addCatalogueFigure(FigureCode figureCode) {
        Preconditions.nonNull(figureCode);
        if (this.status != RequestStatus.PENDING) {
            // Or allow modification if in DRAFT proposal state, depending on exact workflow
            throw new IllegalStateException("Cannot add figures to a show request that is not in PENDING status.");
        }
        return this.selectedCatalogueFigures.add(figureCode);
    }

    public boolean removeCatalogueFigure(FigureCode figureCode) {
        Preconditions.nonNull(figureCode);
        if (this.status != RequestStatus.PENDING) {
            throw new IllegalStateException("Cannot remove figures from a show request that is not in PENDING status.");
        }
        return this.selectedCatalogueFigures.remove(figureCode);
    }

    public Set<FigureCode> getSelectedCatalogueFigures() {
        return Collections.unmodifiableSet(this.selectedCatalogueFigures);
    }

    public void clearSelectedCatalogueFigures() {
        if (this.status != RequestStatus.PENDING) {
            throw new IllegalStateException("Cannot clear figures from a show request that is not in PENDING status.");
        }
        this.selectedCatalogueFigures.clear();
    }

    /**
     * Marks the request as rejected.
     * Typically called when it's determined the request cannot be fulfilled.
     *
     * @throws IllegalStateException if the request is not in PENDING state.
     */
    public void reject() {
        if (this.status != RequestStatus.PENDING) {
            throw new IllegalStateException("Cannot reject a request not in PENDING state. Current status: " + this.status);
        }
        this.status = RequestStatus.REJECTED;
    }

    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }

        if (!(o instanceof ShowRequest that)) {
            return false;
        }

        return this.sameAs(o);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, customer, place, time, requestedDroneCount, duration, description, exclusivityRequirements, status);
    }

    // Update methods for editable fields
    public void updatePlace(Place newPlace) {
        Preconditions.nonNull(newPlace);
        this.place = newPlace;
    }

    public void updateTime(Time newTime) {
        Preconditions.nonNull(newTime);
        this.time = newTime;
    }

    public void updateRequestedDroneCount(RequestedDroneCount newCount) {
        Preconditions.nonNull(newCount);
        this.requestedDroneCount = newCount;
    }

    public void updateDuration(Duration newDuration) {
        Preconditions.nonNull(newDuration);
        this.duration = newDuration;
    }

    public void updateDescription(ShowDescription newDescription) {
        Preconditions.nonNull(newDescription);
        this.description = newDescription;
    }

    public void updateExclusivityRequirements(ExclusivityRequirements newExclusivity) {
        Preconditions.nonNull(newExclusivity);
        this.exclusivityRequirements = newExclusivity;
    }

    // Method to check if the request is editable (basic check, controller will do more)
    // This is a simplified check. The controller will use ShowProposalRepository.
    public boolean isEditable() {
        return this.status == RequestStatus.PENDING;
    }

    public void updateCity(String newCity) {
        Preconditions.nonNull(newCity);
        this.place = Place.valueOf(this.place.street(), newCity, this.place.zipCode(), this.place.country());
    }

    public void updateStreet(String newStreet) {
        Preconditions.nonNull(newStreet);
        this.place = Place.valueOf(newStreet, this.place.city(), this.place.zipCode(), this.place.country());
    }

    public void updateZipCode(String newZipCode) {
        Preconditions.nonNull(newZipCode);
        this.place = Place.valueOf(this.place.street(), this.place.city(), newZipCode, this.place.country());
    }

    public void updateCountry(String newCountry) {
        Preconditions.nonNull(newCountry);
        this.place = Place.valueOf(this.place.street(), this.place.city(), this.place.zipCode(), newCountry);
    }

}