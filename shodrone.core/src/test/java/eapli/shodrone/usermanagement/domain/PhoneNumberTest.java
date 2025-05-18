package eapli.shodrone.usermanagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Phone number test.
 */
class PhoneNumberTest {

    /**
     * Value of valid number creates instance.
     */
    @Test
    void valueOf_validNumber_createsInstance() {
        String validNumber1 = "+351912345678";
        PhoneNumber pn1 = PhoneNumber.valueOf(validNumber1);
        assertNotNull(pn1);
        assertEquals(validNumber1, pn1.number());

        String validNumber2 = "912345678";
        PhoneNumber pn2 = PhoneNumber.valueOf(validNumber2);
        assertNotNull(pn2);
        assertEquals(validNumber2, pn2.number());

        String validNumber3 = "+1-1234567890";
        PhoneNumber pn3 = PhoneNumber.valueOf(validNumber3);
        assertNotNull(pn3);
        assertEquals(validNumber3, pn3.number());
    }

    /**
     * Value of null number throws illegal argument exception.
     */
    @Test
    void valueOf_nullNumber_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> PhoneNumber.valueOf(null));
    }

    /**
     * Value of empty number throws illegal argument exception.
     */
    @Test
    void valueOf_emptyNumber_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> PhoneNumber.valueOf(""));
    }

    /**
     * Value of blank number throws illegal argument exception.
     */
    @Test
    void valueOf_blankNumber_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> PhoneNumber.valueOf("   "));
    }

    /**
     * Value of invalid format throws illegal argument exception.
     */
    @Test
    void valueOf_invalidFormat_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> PhoneNumber.valueOf("abcdef"));
        assertThrows(IllegalArgumentException.class, () -> PhoneNumber.valueOf("123 456 7890")); // Contains spaces not matching pattern
        assertThrows(IllegalArgumentException.class, () -> PhoneNumber.valueOf("+1234567890123456123132213123")); // Too long
    }

    /**
     * Number returns correct number.
     */
    @Test
    void number_returnsCorrectNumber() {
        String numberStr = "+351987654321";
        PhoneNumber pn = PhoneNumber.valueOf(numberStr);
        assertEquals(numberStr, pn.number());
    }

    /**
     * To string returns correct string.
     */
    @Test
    void toString_returnsCorrectString() {
        String numberStr = "911222333";
        PhoneNumber pn = PhoneNumber.valueOf(numberStr);
        assertEquals(numberStr, pn.toString());
    }

    /**
     * Equals same object returns true.
     */
    @Test
    void equals_sameObject_returnsTrue() {
        PhoneNumber pn1 = PhoneNumber.valueOf("+351912345678");
        assertEquals(pn1, pn1);
    }

    /**
     * Equals null object returns false.
     */
    @Test
    void equals_nullObject_returnsFalse() {
        PhoneNumber pn1 = PhoneNumber.valueOf("+351912345678");
        assertNotEquals(null, pn1);
    }

    /**
     * Equals different class returns false.
     */
    @Test
    void equals_differentClass_returnsFalse() {
        PhoneNumber pn1 = PhoneNumber.valueOf("+351912345678");
        assertNotEquals("+351912345678", pn1);
    }

    /**
     * Equals same value returns true.
     */
    @Test
    void equals_sameValue_returnsTrue() {
        PhoneNumber pn1 = PhoneNumber.valueOf("912345678");
        PhoneNumber pn2 = PhoneNumber.valueOf("912345678");
        assertEquals(pn1, pn2);
    }

    /**
     * Equals different value returns false.
     */
    @Test
    void equals_differentValue_returnsFalse() {
        PhoneNumber pn1 = PhoneNumber.valueOf("912345678");
        PhoneNumber pn2 = PhoneNumber.valueOf("912345679");
        assertNotEquals(pn1, pn2);
    }

    /**
     * Hash code consistent for equal objects.
     */
    @Test
    void hashCode_consistentForEqualObjects() {
        PhoneNumber pn1 = PhoneNumber.valueOf("+1987654321");
        PhoneNumber pn2 = PhoneNumber.valueOf("+1987654321");
        assertEquals(pn1.hashCode(), pn2.hashCode());
    }

    /**
     * Hash code different for unequal objects.
     */
    @Test
    void hashCode_differentForUnequalObjects() {
        PhoneNumber pn1 = PhoneNumber.valueOf("+1987654321");
        PhoneNumber pn2 = PhoneNumber.valueOf("+1987654320");
        assertNotEquals(pn1.hashCode(), pn2.hashCode());
    }
}
