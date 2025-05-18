package eapli.shodrone.showrequest.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.figure.domain.FigureCode;
import jakarta.persistence.*;
import lombok.Getter;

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
    @Column(nullable = false, updatable = false) // Not updatable after creation
    private LocalDateTime createdAt;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "SHOWREQUEST_FIGURES", joinColumns = @JoinColumn(name = "showrequest_id"))
    @Column(name = "figure_code")
    private Set<FigureCode> selectedCatalogueFigures = new HashSet<>();

    /**
     * Instantiates a new Show request.
     */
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
     * @param selectedFigures         the selected figures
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

    /**
     * Instantiates a new Show request.
     *
     * @param customer                the customer
     * @param place                   the place
     * @param time                    the time
     * @param requestedDroneCount     the requested drone count
     * @param duration                the duration
     * @param showDescription         the show description
     * @param exclusivityRequirements the exclusivity requirements
     */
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

    /**
     * Add catalogue figure boolean.
     *
     * @param figureCode the figure code
     * @return the boolean
     */
    public boolean addCatalogueFigure(FigureCode figureCode) {
        Preconditions.nonNull(figureCode);
        if (this.status != RequestStatus.PENDING) {
            // Or allow modification if in DRAFT proposal state, depending on exact workflow
            throw new IllegalStateException("Cannot add figures to a show request that is not in PENDING status.");
        }
        return this.selectedCatalogueFigures.add(figureCode);
    }

    /**
     * Remove catalogue figure boolean.
     *
     * @param figureCode the figure code
     * @return the boolean
     */
    public boolean removeCatalogueFigure(FigureCode figureCode) {
        Preconditions.nonNull(figureCode);
        if (this.status != RequestStatus.PENDING) {
            throw new IllegalStateException("Cannot remove figures from a show request that is not in PENDING status.");
        }
        return this.selectedCatalogueFigures.remove(figureCode);
    }

    /**
     * Gets selected catalogue figures.
     *
     * @return the selected catalogue figures
     */
    public Set<FigureCode> getSelectedCatalogueFigures() {
        return Collections.unmodifiableSet(this.selectedCatalogueFigures);
    }

    /**
     * Clear selected catalogue figures.
     */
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

    /**
     * Update place.
     *
     * @param newPlace the new place
     */
// Update methods for editable fields
    public void updatePlace(Place newPlace) {
        Preconditions.nonNull(newPlace);
        this.place = newPlace;
    }

    /**
     * Update time.
     *
     * @param newTime the new time
     */
    public void updateTime(Time newTime) {
        Preconditions.nonNull(newTime);
        this.time = newTime;
    }

    /**
     * Update requested drone count.
     *
     * @param newCount the new count
     */
    public void updateRequestedDroneCount(RequestedDroneCount newCount) {
        Preconditions.nonNull(newCount);
        this.requestedDroneCount = newCount;
    }

    /**
     * Update duration.
     *
     * @param newDuration the new duration
     */
    public void updateDuration(Duration newDuration) {
        Preconditions.nonNull(newDuration);
        this.duration = newDuration;
    }

    /**
     * Update description.
     *
     * @param newDescription the new description
     */
    public void updateDescription(ShowDescription newDescription) {
        Preconditions.nonNull(newDescription);
        this.description = newDescription;
    }

    /**
     * Update exclusivity requirements.
     *
     * @param newExclusivity the new exclusivity
     */
    public void updateExclusivityRequirements(ExclusivityRequirements newExclusivity) {
        Preconditions.nonNull(newExclusivity);
        this.exclusivityRequirements = newExclusivity;
    }

    /**
     * Is editable boolean.
     *
     * @return the boolean
     */
// Method to check if the request is editable (basic check, controller will do more)
    // This is a simplified check. The controller will use ShowProposalRepository.
    public boolean isEditable() {
        return this.status == RequestStatus.PENDING;
    }

    /**
     * Update city.
     *
     * @param newCity the new city
     */
    public void updateCity(String newCity) {
        Preconditions.nonNull(newCity);
        this.place = Place.valueOf(this.place.street(), newCity, this.place.zipCode(), this.place.country());
    }

    /**
     * Update street.
     *
     * @param newStreet the new street
     */
    public void updateStreet(String newStreet) {
        Preconditions.nonNull(newStreet);
        this.place = Place.valueOf(newStreet, this.place.city(), this.place.zipCode(), this.place.country());
    }

    /**
     * Update zip code.
     *
     * @param newZipCode the new zip code
     */
    public void updateZipCode(String newZipCode) {
        Preconditions.nonNull(newZipCode);
        this.place = Place.valueOf(this.place.street(), this.place.city(), newZipCode, this.place.country());
    }

    /**
     * Update country.
     *
     * @param newCountry the new country
     */
    public void updateCountry(String newCountry) {
        Preconditions.nonNull(newCountry);
        this.place = Place.valueOf(this.place.street(), this.place.city(), this.place.zipCode(), newCountry);
    }

}