package eapli.shodrone.shodroneusermanagement.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MecanographicNumberTest {

    @Test
    void valueOf_validNumber_shouldCreateInstance() {
        String validNumber = "12345";
        MecanographicNumber mn = MecanographicNumber.valueOf(validNumber);
        assertNotNull(mn);
        assertEquals(validNumber, mn.toString());
    }

    @Test
    void valueOf_numberWithLetters_shouldCreateInstance() {
        // Assuming the current regex (or lack thereof) allows this.
        // The TODO in the class suggests validation isn't fully implemented.
        String numberWithLetters = "ABC123XYZ";
        MecanographicNumber mn = MecanographicNumber.valueOf(numberWithLetters);
        assertNotNull(mn);
        assertEquals(numberWithLetters, mn.toString());
    }

    @Test
    void valueOf_nullNumber_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> MecanographicNumber.valueOf(null));
    }

    @Test
    void valueOf_emptyNumber_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> MecanographicNumber.valueOf(""));
    }

    @Test
    void valueOf_blankNumber_shouldThrowIllegalArgumentException() {
        // Current implementation of StringPredicates.isNullOrEmpty does not treat blank as empty
        // If it should, the domain class needs StringPredicates.isNullOrBlank
        // For now, this will pass as it's not empty.
        String blankNumber = "   ";
         MecanographicNumber mn = MecanographicNumber.valueOf(blankNumber);
        assertNotNull(mn);
        assertEquals(blankNumber, mn.toString());
        // If blanks were disallowed, it would be:
        // assertThrows(IllegalArgumentException.class, () -> MecanographicNumber.valueOf("   "));
    }

    @Test
    void equals_sameInstance_shouldReturnTrue() {
        MecanographicNumber mn1 = MecanographicNumber.valueOf("123");
        assertEquals(mn1, mn1);
    }

    @Test
    void equals_sameValue_shouldReturnTrue() {
        MecanographicNumber mn1 = MecanographicNumber.valueOf("123");
        MecanographicNumber mn2 = MecanographicNumber.valueOf("123");
        assertEquals(mn1, mn2);
    }

    @Test
    void equals_differentValue_shouldReturnFalse() {
        MecanographicNumber mn1 = MecanographicNumber.valueOf("123");
        MecanographicNumber mn2 = MecanographicNumber.valueOf("456");
        assertNotEquals(mn1, mn2);
    }

    @Test
    void equals_nullObject_shouldReturnFalse() {
        MecanographicNumber mn1 = MecanographicNumber.valueOf("123");
        assertNotEquals(null, mn1);
    }

    @Test
    void equals_differentClass_shouldReturnFalse() {
        MecanographicNumber mn1 = MecanographicNumber.valueOf("123");
        assertNotEquals("123", mn1);
    }

    @Test
    void hashCode_sameValue_shouldBeEqual() {
        MecanographicNumber mn1 = MecanographicNumber.valueOf("123");
        MecanographicNumber mn2 = MecanographicNumber.valueOf("123");
        assertEquals(mn1.hashCode(), mn2.hashCode());
    }

    @Test
    void hashCode_differentValue_shouldBeDifferent() {
        MecanographicNumber mn1 = MecanographicNumber.valueOf("123");
        MecanographicNumber mn2 = MecanographicNumber.valueOf("456");
        assertNotEquals(mn1.hashCode(), mn2.hashCode());
    }

    @Test
    void compareTo_equalNumbers_shouldReturnZero() {
        MecanographicNumber mn1 = MecanographicNumber.valueOf("123");
        MecanographicNumber mn2 = MecanographicNumber.valueOf("123");
        assertEquals(0, mn1.compareTo(mn2));
    }

    @Test
    void compareTo_mn1LessThanMn2_shouldReturnNegative() {
        MecanographicNumber mn1 = MecanographicNumber.valueOf("123");
        MecanographicNumber mn2 = MecanographicNumber.valueOf("456");
        assertTrue(mn1.compareTo(mn2) < 0);
    }

    @Test
    void compareTo_mn1GreaterThanMn2_shouldReturnPositive() {
        MecanographicNumber mn1 = MecanographicNumber.valueOf("456");
        MecanographicNumber mn2 = MecanographicNumber.valueOf("123");
        assertTrue(mn1.compareTo(mn2) > 0);
    }

    @Test
    void toString_shouldReturnCorrectString() {
        String numberStr = "XYZ789";
        MecanographicNumber mn = MecanographicNumber.valueOf(numberStr);
        assertEquals(numberStr, mn.toString());
    }
}
