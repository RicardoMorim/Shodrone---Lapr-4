package eapli.shodrone.showrequest.domain.DTO;

import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.showrequest.domain.Place;
import lombok.Getter;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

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

    public Long id() {
        return id;
    }

    public String customerVat() {
        return customerVat;
    }

    public Place location() {
        return place;
    }

    public LocalDateTime showDateTime() {
        return showDateTime;
    }

    public int requestedDroneCount() {
        return requestedDroneCount;
    }

    public int durationMinutes() {
        return durationMinutes;
    }

    public String showDescription() {
        return showDescription;
    }

    public String exclusivityRequirements() {
        return exclusivityRequirements;
    }

    public String status() {
        return status;
    }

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