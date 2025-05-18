package eapli.shodrone.customer.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VATNumberTest {

    @Test
    void ensureVATNumberCanBeCreatedWithValidNumber() {
        String validVat = "PT123456789";
        VATNumber vatNumber = VATNumber.valueOf(validVat);
        assertNotNull(vatNumber);
        assertEquals(validVat, vatNumber.toString());
    }

    @Test
    void ensureVATNumberCreationFailsForEmptyString() {
        assertThrows(IllegalArgumentException.class, () -> VATNumber.valueOf(""));
    }

    @Test
    void ensureVATNumberCreationFailsForNullString() {
        assertThrows(IllegalArgumentException.class, () -> VATNumber.valueOf(null));
    }

    @Test
    void ensureSameVATNumberInstancesAreEqual() {
        VATNumber vatNumber1 = VATNumber.valueOf("PT123456789");
        assertEquals(vatNumber1, vatNumber1);
    }

    @Test
    void ensureDifferentVATNumberInstancesWithSameDataAreEqual() {
        VATNumber vatNumber1 = VATNumber.valueOf("PT123456789");
        VATNumber vatNumber2 = VATNumber.valueOf("PT123456789");
        assertEquals(vatNumber1, vatNumber2);
        assertEquals(vatNumber1.hashCode(), vatNumber2.hashCode());
    }

    @Test
    void ensureVATNumberInstancesWithDifferentDataAreNotEqual() {
        VATNumber vatNumber1 = VATNumber.valueOf("PT123456789");
        VATNumber vatNumber2 = VATNumber.valueOf("ES987654321");
        assertNotEquals(vatNumber1, vatNumber2);
        assertNotEquals(vatNumber1.hashCode(), vatNumber2.hashCode());
    }

    @Test
    void ensureVATNumberIsNotEqualToNull() {
        VATNumber vatNumber1 = VATNumber.valueOf("PT123456789");
        assertNotEquals(null, vatNumber1);
    }

    @Test
    void ensureVATNumberIsNotEqualToDifferentType() {
        VATNumber vatNumber1 = VATNumber.valueOf("PT123456789");
        assertNotEquals(vatNumber1, new Object());
    }

    @Test
    void ensureCompareToWorksCorrectly() {
        VATNumber vatNumber1 = VATNumber.valueOf("PT100");
        VATNumber vatNumber2 = VATNumber.valueOf("PT200");
        VATNumber vatNumber3 = VATNumber.valueOf("PT100");

        assertTrue(vatNumber1.compareTo(vatNumber2) < 0);
        assertTrue(vatNumber2.compareTo(vatNumber1) > 0);
        assertEquals(0, vatNumber1.compareTo(vatNumber3));
    }

    @Test
    void ensureToStringReturnsNumber() {
        String validVat = "PT123456789";
        VATNumber vatNumber = VATNumber.valueOf(validVat);
        assertEquals(validVat, vatNumber.toString());
    }
}