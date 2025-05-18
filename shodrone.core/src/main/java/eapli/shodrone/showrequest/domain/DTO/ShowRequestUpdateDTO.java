package eapli.shodrone.showrequest.domain.DTO;

import eapli.shodrone.figure.domain.FigureCode;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Set;

/**
 * The type Show request update dto.
 */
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


    /**
     * New show date time.
     *
     * @param newShowDateTime the new show date time
     */
    public void newShowDateTime(LocalDateTime newShowDateTime) {
        this.newShowDateTime = Optional.ofNullable(newShowDateTime);
    }

    /**
     * New requested drone count.
     *
     * @param newRequestedDroneCount the new requested drone count
     */
    public void newRequestedDroneCount(Integer newRequestedDroneCount) {
        this.newRequestedDroneCount = Optional.ofNullable(newRequestedDroneCount);
    }

    /**
     * New duration minutes.
     *
     * @param newDurationMinutes the new duration minutes
     */
    public void newDurationMinutes(Integer newDurationMinutes) {
        this.newDurationMinutes = Optional.ofNullable(newDurationMinutes);
    }

    /**
     * New show description.
     *
     * @param newShowDescription the new show description
     */
    public void newShowDescription(String newShowDescription) {
        this.newShowDescription = Optional.ofNullable(newShowDescription);
    }

    /**
     * New exclusivity requirements.
     *
     * @param newExclusivityRequirements the new exclusivity requirements
     */
    public void newExclusivityRequirements(String newExclusivityRequirements) {
        this.newExclusivityRequirements = Optional.ofNullable(newExclusivityRequirements);
    }

    /**
     * New street.
     *
     * @param newStreet the new street
     */
    public void newStreet(String newStreet) {
        this.newStreet = Optional.ofNullable(newStreet);
    }

    /**
     * New city.
     *
     * @param newCity the new city
     */
    public void newCity(String newCity) {
        this.newCity = Optional.ofNullable(newCity);
    }

    /**
     * New zip code.
     *
     * @param newZipCode the new zip code
     */
    public void newZipCode(String newZipCode) {
        this.newZipCode = Optional.ofNullable(newZipCode);
    }

    /**
     * New country.
     *
     * @param newCountry the new country
     */
    public void newCountry(String newCountry) {
        this.newCountry = Optional.ofNullable(newCountry);
    }

    /**
     * Is place being updated boolean.
     *
     * @return the boolean
     */
    public boolean isPlaceBeingUpdated() {
        return newStreet.isPresent() || newCity.isPresent() || newZipCode.isPresent() || newCountry.isPresent();
    }


    /**
     * New selected catalogue figures.
     *
     * @param newSelectedCatalogueFigures the new selected catalogue figures
     */
    public void newSelectedCatalogueFigures(Set<FigureCode> newSelectedCatalogueFigures) {
        this.newSelectedCatalogueFigures = Optional.ofNullable(newSelectedCatalogueFigures);
    }
}