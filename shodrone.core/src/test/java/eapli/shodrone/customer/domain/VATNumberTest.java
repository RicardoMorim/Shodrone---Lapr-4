package eapli.shodrone.customer.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Vat number test.
 */
class VATNumberTest {

    /**
     * Ensure vat number can be created with valid number.
     */
    @Test
    void ensureVATNumberCanBeCreatedWithValidNumber() {
        String validVat = "PT123456789";
        VATNumber vatNumber = VATNumber.valueOf(validVat);
        assertNotNull(vatNumber);
        assertEquals(validVat, vatNumber.toString());
    }

    /**
     * Ensure vat number creation fails for empty string.
     */
    @Test
    void ensureVATNumberCreationFailsForEmptyString() {
        assertThrows(IllegalArgumentException.class, () -> VATNumber.valueOf(""));
    }

    /**
     * Ensure vat number creation fails for null string.
     */
    @Test
    void ensureVATNumberCreationFailsForNullString() {
        assertThrows(IllegalArgumentException.class, () -> VATNumber.valueOf(null));
    }

    /**
     * Ensure same vat number instances are equal.
     */
    @Test
    void ensureSameVATNumberInstancesAreEqual() {
        VATNumber vatNumber1 = VATNumber.valueOf("PT123456789");
        assertEquals(vatNumber1, vatNumber1);
    }

    /**
     * Ensure different vat number instances with same data are equal.
     */
    @Test
    void ensureDifferentVATNumberInstancesWithSameDataAreEqual() {
        VATNumber vatNumber1 = VATNumber.valueOf("PT123456789");
        VATNumber vatNumber2 = VATNumber.valueOf("PT123456789");
        assertEquals(vatNumber1, vatNumber2);
        assertEquals(vatNumber1.hashCode(), vatNumber2.hashCode());
    }

    /**
     * Ensure vat number instances with different data are not equal.
     */
    @Test
    void ensureVATNumberInstancesWithDifferentDataAreNotEqual() {
        VATNumber vatNumber1 = VATNumber.valueOf("PT123456789");
        VATNumber vatNumber2 = VATNumber.valueOf("ES987654321");
        assertNotEquals(vatNumber1, vatNumber2);
        assertNotEquals(vatNumber1.hashCode(), vatNumber2.hashCode());
    }

    /**
     * Ensure vat number is not equal to null.
     */
    @Test
    void ensureVATNumberIsNotEqualToNull() {
        VATNumber vatNumber1 = VATNumber.valueOf("PT123456789");
        assertNotEquals(null, vatNumber1);
    }

    /**
     * Ensure vat number is not equal to different type.
     */
    @Test
    void ensureVATNumberIsNotEqualToDifferentType() {
        VATNumber vatNumber1 = VATNumber.valueOf("PT123456789");
        assertNotEquals(vatNumber1, new Object());
    }

    /**
     * Ensure compare to works correctly.
     */
    @Test
    void ensureCompareToWorksCorrectly() {
        VATNumber vatNumber1 = VATNumber.valueOf("PT100");
        VATNumber vatNumber2 = VATNumber.valueOf("PT200");
        VATNumber vatNumber3 = VATNumber.valueOf("PT100");

        assertTrue(vatNumber1.compareTo(vatNumber2) < 0);
        assertTrue(vatNumber2.compareTo(vatNumber1) > 0);
        assertEquals(0, vatNumber1.compareTo(vatNumber3));
    }

    /**
     * Ensure to string returns number.
     */
    @Test
    void ensureToStringReturnsNumber() {
        String validVat = "PT123456789";
        VATNumber vatNumber = VATNumber.valueOf(validVat);
        assertEquals(validVat, vatNumber.toString());
    }
}