package eapli.shodrone.customer.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * The type Address.
 */
@Embeddable
@Getter
@EqualsAndHashCode
public class Address implements ValueObject {
    private static final long serialVersionUID = 1L;

    private String street;
    private String city;
    private String zipCode;
    private String country;

    /**
     * Instantiates a new Address.
     *
     * @param street  the street
     * @param city    the city
     * @param zipCode the zip code
     * @param country the country
     */
// Constructor with validation
    protected Address(String street, String city, String zipCode, String country) {
        // Add Preconditions.nonEmpty checks if needed
        this.street = street;
        this.city = city;
        this.zipCode = zipCode;
        this.country = country;
    }

    /**
     * Instantiates a new Address.
     */
    protected Address() {
        // for ORM
    }

    /**
     * Value of address.
     *
     * @param street  the street
     * @param city    the city
     * @param zipCode the zip code
     * @param country the country
     * @return the address
     */
    public static Address valueOf(String street, String city, String zipCode, String country) {
        return new Address(street, city, zipCode, country);
    }

    @Override
    public String toString() {
        return String.format("%s, %s, %s, %s", street, zipCode, city, country);
    }
}