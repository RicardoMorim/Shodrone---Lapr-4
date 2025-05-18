package eapli.shodrone.showrequest.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.strings.util.StringPredicates;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

/**
 * Represents the location (address) for a requested show.
 */
@Embeddable
@EqualsAndHashCode
public class Place implements ValueObject {
    private static final long serialVersionUID = 1L;

    private String street;
    private String city;
    private String zipCode;
    private String country;

    /**
     * Instantiates a new Place.
     */
    protected Place() {
        // for JPA
    }

    private Place(final String street, final String city, final String zipCode, final String country) {
        Preconditions.ensure(!StringPredicates.isNullOrEmpty(street), "Street cannot be empty");
        Preconditions.ensure(!StringPredicates.isNullOrEmpty(city), "City cannot be empty");
        Preconditions.ensure(!StringPredicates.isNullOrEmpty(zipCode), "Zip code cannot be empty");
        // Add zip code format validation if required, e.g., using regex
        Preconditions.ensure(!StringPredicates.isNullOrEmpty(country), "Country cannot be empty");

        this.street = street;
        this.city = city;
        this.zipCode = zipCode;
        this.country = country;
    }

    /**
     * Value of place.
     *
     * @param street  the street
     * @param city    the city
     * @param zipCode the zip code
     * @param country the country
     * @return the place
     */
    public static Place valueOf(final String street, final String city, final String zipCode, final String country) {
        if (StringPredicates.isNullOrWhiteSpace(street) || StringPredicates.isNullOrWhiteSpace(city) ||
            StringPredicates.isNullOrWhiteSpace(zipCode) || StringPredicates.isNullOrWhiteSpace(country)) {
            throw new IllegalArgumentException("All fields must be non-empty");
        }
        return new Place(street, city, zipCode, country);
    }

    @Override
    public String toString() {
        return String.format("%s, %s, %s, %s", street, zipCode, city, country);
    }

    /**
     * Street string.
     *
     * @return the string
     */
// Getters might be useful
    public String street() { return street; }

    /**
     * City string.
     *
     * @return the string
     */
    public String city() { return city; }

    /**
     * Zip code string.
     *
     * @return the string
     */
    public String zipCode() { return zipCode; }

    /**
     * Country string.
     *
     * @return the string
     */
    public String country() { return country; }



    @Override
    public Place clone() {
        return new Place(this.street, this.city, this.zipCode, this.country);
    }
}