package eapli.shodrone.showrequest.domain.DTO;

import eapli.shodrone.figure.domain.FigureCode;
import lombok.Getter;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Set;

@Getter
public class ShowRequestUpdateDTO {
    private Optional<LocalDateTime> newShowDateTime = Optional.empty();
    private Optional<Integer> newRequestedDroneCount = Optional.empty();
    private Optional<Integer> newDurationMinutes = Optional.empty();
    private Optional<String> newShowDescription = Optional.empty();
    private Optional<String> newExclusivityRequirements = Optional.empty();
    private Optional<String> newStreet = Optional.empty();
    private Optional<String> newCity = Optional.empty();
    private Optional<String> newZipCode = Optional.empty();
    private Optional<String> newCountry = Optional.empty();
    private Optional<Set<FigureCode>> newSelectedCatalogueFigures = Optional.empty();


    public void newShowDateTime(LocalDateTime newShowDateTime) {
        this.newShowDateTime = Optional.ofNullable(newShowDateTime);
    }

    public void newRequestedDroneCount(Integer newRequestedDroneCount) {
        this.newRequestedDroneCount = Optional.ofNullable(newRequestedDroneCount);
    }

    public void newDurationMinutes(Integer newDurationMinutes) {
        this.newDurationMinutes = Optional.ofNullable(newDurationMinutes);
    }

    public void newShowDescription(String newShowDescription) {
        this.newShowDescription = Optional.ofNullable(newShowDescription);
    }

    public void newExclusivityRequirements(String newExclusivityRequirements) {
        this.newExclusivityRequirements = Optional.ofNullable(newExclusivityRequirements);
    }

    public void newStreet(String newStreet) {
        this.newStreet = Optional.ofNullable(newStreet);
    }

    public void newCity(String newCity) {
        this.newCity = Optional.ofNullable(newCity);
    }

    public void newZipCode(String newZipCode) {
        this.newZipCode = Optional.ofNullable(newZipCode);
    }

    public void newCountry(String newCountry) {
        this.newCountry = Optional.ofNullable(newCountry);
    }

    public boolean isPlaceBeingUpdated() {
        return newStreet.isPresent() || newCity.isPresent() || newZipCode.isPresent() || newCountry.isPresent();
    }


    public void newSelectedCatalogueFigures(Set<FigureCode> newSelectedCatalogueFigures) {
        this.newSelectedCatalogueFigures = Optional.ofNullable(newSelectedCatalogueFigures);
    }
}