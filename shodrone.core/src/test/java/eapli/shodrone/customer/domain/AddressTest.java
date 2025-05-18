package eapli.shodrone.customer.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Address test.
 */
class AddressTest {

    private final String STREET = "123 Main St";
    private final String CITY = "Anytown";
    private final String ZIP_CODE = "12345";
    private final String COUNTRY = "CountryA";

    /**
     * Ensure address can be created with valid data.
     */
    @Test
    void ensureAddressCanBeCreatedWithValidData() {
        Address address = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        assertNotNull(address);
        assertEquals(STREET, address.getStreet());
        assertEquals(CITY, address.getCity());
        assertEquals(ZIP_CODE, address.getZipCode());
        assertEquals(COUNTRY, address.getCountry());
    }

    /**
     * Ensure address allows empty fields if no preconditions.
     */
    @Test
    void ensureAddressAllowsEmptyFieldsIfNoPreconditions() {
        // Current Address constructor does not have Preconditions.nonEmpty
        Address address = Address.valueOf("", "", "", "");
        assertNotNull(address);
        assertEquals("", address.getStreet());
        assertEquals("", address.getCity());
        assertEquals("", address.getZipCode());
        assertEquals("", address.getCountry());
    }

    /**
     * Ensure address allows null fields if no preconditions.
     */
    @Test
    void ensureAddressAllowsNullFieldsIfNoPreconditions() {
        // Current Address constructor does not have Preconditions.nonNull
        Address address = Address.valueOf(null, null, null, null);
        assertNotNull(address);
        assertNull(address.getStreet());
        assertNull(address.getCity());
        assertNull(address.getZipCode());
        assertNull(address.getCountry());
    }

    /**
     * Ensure same address instances are equal.
     */
    @Test
    void ensureSameAddressInstancesAreEqual() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        assertEquals(address1, address1);
    }

    /**
     * Ensure different address instances with same data are equal.
     */
    @Test
    void ensureDifferentAddressInstancesWithSameDataAreEqual() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        Address address2 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        assertEquals(address1, address2);
        assertEquals(address1.hashCode(), address2.hashCode());
    }

    /**
     * Ensure address instances with different street are not equal.
     */
    @Test
    void ensureAddressInstancesWithDifferentStreetAreNotEqual() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        Address address2 = Address.valueOf("Other Street", CITY, ZIP_CODE, COUNTRY);
        assertNotEquals(address1, address2);
        assertNotEquals(address1.hashCode(), address2.hashCode());
    }

    /**
     * Ensure address instances with different city are not equal.
     */
    @Test
    void ensureAddressInstancesWithDifferentCityAreNotEqual() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        Address address2 = Address.valueOf(STREET, "Other City", ZIP_CODE, COUNTRY);
        assertNotEquals(address1, address2);
        assertNotEquals(address1.hashCode(), address2.hashCode());
    }

    /**
     * Ensure address instances with different zip code are not equal.
     */
    @Test
    void ensureAddressInstancesWithDifferentZipCodeAreNotEqual() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        Address address2 = Address.valueOf(STREET, CITY, "54321", COUNTRY);
        assertNotEquals(address1, address2);
        assertNotEquals(address1.hashCode(), address2.hashCode());
    }

    /**
     * Ensure address instances with different country are not equal.
     */
    @Test
    void ensureAddressInstancesWithDifferentCountryAreNotEqual() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        Address address2 = Address.valueOf(STREET, CITY, ZIP_CODE, "Other Country");
        assertNotEquals(address1, address2);
        assertNotEquals(address1.hashCode(), address2.hashCode());
    }

    /**
     * Ensure address is not equal to null.
     */
    @Test
    void ensureAddressIsNotEqualToNull() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        assertNotEquals(null, address1);
    }

    /**
     * Ensure address is not equal to different type.
     */
    @Test
    void ensureAddressIsNotEqualToDifferentType() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        assertNotEquals(address1, new Object());
    }

    /**
     * Ensure to string returns correct format.
     */
    @Test
    void ensureToStringReturnsCorrectFormat() {
        Address address = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        String expectedString = String.format("%s, %s, %s, %s", STREET, ZIP_CODE, CITY, COUNTRY);
        assertEquals(expectedString, address.toString());
    }

    /**
     * Ensure to string handles null values gracefully.
     */
    @Test
    void ensureToStringHandlesNullValuesGracefully() {
        Address address = Address.valueOf(null, null, null, null);
        String expectedString = "null, null, null, null";
        assertEquals(expectedString, address.toString());
    }
}