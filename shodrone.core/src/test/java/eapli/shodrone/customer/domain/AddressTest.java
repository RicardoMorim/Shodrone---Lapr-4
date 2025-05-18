package eapli.shodrone.customer.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    private final String STREET = "123 Main St";
    private final String CITY = "Anytown";
    private final String ZIP_CODE = "12345";
    private final String COUNTRY = "CountryA";

    @Test
    void ensureAddressCanBeCreatedWithValidData() {
        Address address = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        assertNotNull(address);
        assertEquals(STREET, address.getStreet());
        assertEquals(CITY, address.getCity());
        assertEquals(ZIP_CODE, address.getZipCode());
        assertEquals(COUNTRY, address.getCountry());
    }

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

    @Test
    void ensureSameAddressInstancesAreEqual() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        assertEquals(address1, address1);
    }

    @Test
    void ensureDifferentAddressInstancesWithSameDataAreEqual() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        Address address2 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        assertEquals(address1, address2);
        assertEquals(address1.hashCode(), address2.hashCode());
    }

    @Test
    void ensureAddressInstancesWithDifferentStreetAreNotEqual() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        Address address2 = Address.valueOf("Other Street", CITY, ZIP_CODE, COUNTRY);
        assertNotEquals(address1, address2);
        assertNotEquals(address1.hashCode(), address2.hashCode());
    }

    @Test
    void ensureAddressInstancesWithDifferentCityAreNotEqual() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        Address address2 = Address.valueOf(STREET, "Other City", ZIP_CODE, COUNTRY);
        assertNotEquals(address1, address2);
        assertNotEquals(address1.hashCode(), address2.hashCode());
    }

    @Test
    void ensureAddressInstancesWithDifferentZipCodeAreNotEqual() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        Address address2 = Address.valueOf(STREET, CITY, "54321", COUNTRY);
        assertNotEquals(address1, address2);
        assertNotEquals(address1.hashCode(), address2.hashCode());
    }

    @Test
    void ensureAddressInstancesWithDifferentCountryAreNotEqual() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        Address address2 = Address.valueOf(STREET, CITY, ZIP_CODE, "Other Country");
        assertNotEquals(address1, address2);
        assertNotEquals(address1.hashCode(), address2.hashCode());
    }

    @Test
    void ensureAddressIsNotEqualToNull() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        assertNotEquals(null, address1);
    }

    @Test
    void ensureAddressIsNotEqualToDifferentType() {
        Address address1 = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        assertNotEquals(address1, new Object());
    }

    @Test
    void ensureToStringReturnsCorrectFormat() {
        Address address = Address.valueOf(STREET, CITY, ZIP_CODE, COUNTRY);
        String expectedString = String.format("%s, %s, %s, %s", STREET, ZIP_CODE, CITY, COUNTRY);
        assertEquals(expectedString, address.toString());
    }

    @Test
    void ensureToStringHandlesNullValuesGracefully() {
        Address address = Address.valueOf(null, null, null, null);
        String expectedString = "null, null, null, null";
        assertEquals(expectedString, address.toString());
    }
}