package eapli.shodrone.showrequest.domain.DTO;

import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.showrequest.domain.Place;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * The type Show request dto.
 */
@Getter
public class ShowRequestDTO {
    private final Long id;
    private final String customerVat;
    private final Place place;
    private final LocalDateTime showDateTime;
    private final int requestedDroneCount;
    private final int durationMinutes;
    private final String showDescription;
    private final String exclusivityRequirements;
    private final String status;
    private Set<FigureCode> selectedCatalogueFigures;

    /**
     * Instantiates a new Show request dto.
     *
     * @param id                       the id
     * @param customerVat              the customer vat
     * @param place                    the place
     * @param showDateTime             the show date time
     * @param requestedDroneCount      the requested drone count
     * @param durationMinutes          the duration minutes
     * @param showDescription          the show description
     * @param exclusivityRequirements  the exclusivity requirements
     * @param status                   the status
     * @param selectedCatalogueFigures the selected catalogue figures
     */
    public ShowRequestDTO(Long id, String customerVat, Place place, LocalDateTime showDateTime,
                          int requestedDroneCount, int durationMinutes, String showDescription,
                          String exclusivityRequirements, String status, Set<FigureCode> selectedCatalogueFigures) {
        this.id = id;
        this.customerVat = customerVat;
        this.place = place;
        this.showDateTime = showDateTime;
        this.requestedDroneCount = requestedDroneCount;
        this.durationMinutes = durationMinutes;
        this.showDescription = showDescription;
        this.exclusivityRequirements = exclusivityRequirements;
        this.status = status;
        this.selectedCatalogueFigures = selectedCatalogueFigures;

    }

    @Override
    public String toString() {
        // Updated toString to include customerVat and city
        return String.format("ID: %d, VAT: %s, City: %s, Date: %s, Desc: %s, Drones: %d, Status: %s",
                id,
                customerVat,
                (place != null && place.city() != null ? place.city() : "N/A"), // Added city from Place
                showDateTime.toLocalDate(),
                showDescription.length() > 20 ? showDescription.substring(0, 17) + "..." : showDescription,
                requestedDroneCount,
                status);
    }

    /**
     * Id long.
     *
     * @return the long
     */
    public Long id() {
        return id;
    }

    /**
     * Customer vat string.
     *
     * @return the string
     */
    public String customerVat() {
        return customerVat;
    }

    /**
     * Location place.
     *
     * @return the place
     */
    public Place location() {
        return place;
    }

    /**
     * Show date time local date time.
     *
     * @return the local date time
     */
    public LocalDateTime showDateTime() {
        return showDateTime;
    }

    /**
     * Requested drone count int.
     *
     * @return the int
     */
    public int requestedDroneCount() {
        return requestedDroneCount;
    }

    /**
     * Duration minutes int.
     *
     * @return the int
     */
    public int durationMinutes() {
        return durationMinutes;
    }

    /**
     * Show description string.
     *
     * @return the string
     */
    public String showDescription() {
        return showDescription;
    }

    /**
     * Exclusivity requirements string.
     *
     * @return the string
     */
    public String exclusivityRequirements() {
        return exclusivityRequirements;
    }

    /**
     * Status string.
     *
     * @return the string
     */
    public String status() {
        return status;
    }

    /**
     * Selected catalogue figures set.
     *
     * @return the set
     */
    public Set<FigureCode> selectedCatalogueFigures() {
        return selectedCatalogueFigures != null ? selectedCatalogueFigures : new HashSet<>();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ShowRequestDTO that)) return false;
        return requestedDroneCount == that.requestedDroneCount && durationMinutes == that.durationMinutes && Objects.equals(id, that.id) && Objects.equals(customerVat, that.customerVat) && Objects.equals(place, that.place) && Objects.equals(showDateTime, that.showDateTime) && Objects.equals(showDescription, that.showDescription) && Objects.equals(exclusivityRequirements, that.exclusivityRequirements) && Objects.equals(status, that.status) && Objects.equals(selectedCatalogueFigures, that.selectedCatalogueFigures);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, customerVat, place, showDateTime, requestedDroneCount, durationMinutes, showDescription, exclusivityRequirements, status, selectedCatalogueFigures);
    }
}