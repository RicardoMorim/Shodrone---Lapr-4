package eapli.shodrone.showrequest.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Show description test.
 */
class ShowDescriptionTest {

    /**
     * Value of valid description creates instance.
     */
    @Test
    void valueOf_validDescription_createsInstance() {
        String desc = "A beautiful drone show for the new year.";
        ShowDescription sd = ShowDescription.valueOf(desc);
        assertNotNull(sd);
        assertEquals(desc, sd.value());
    }


    /**
     * Equals same object returns true.
     */
    @Test
    void equals_sameObject_returnsTrue() {
        ShowDescription sd1 = ShowDescription.valueOf("desc");
        assertEquals(sd1, sd1);
    }

    /**
     * Equals null object returns false.
     */
    @Test
    void equals_nullObject_returnsFalse() {
        ShowDescription sd1 = ShowDescription.valueOf("desc");
        assertNotEquals(null, sd1);
    }

    /**
     * Equals different class returns false.
     */
    @Test
    void equals_differentClass_returnsFalse() {
        ShowDescription sd1 = ShowDescription.valueOf("desc");
        assertNotEquals("desc", sd1);
    }

    /**
     * Equals same values returns true.
     */
    @Test
    void equals_sameValues_returnsTrue() {
        ShowDescription sd1 = ShowDescription.valueOf("desc");
        ShowDescription sd2 = ShowDescription.valueOf("desc");
        assertEquals(sd1, sd2);
    }

    /**
     * Equals different values returns false.
     */
    @Test
    void equals_differentValues_returnsFalse() {
        ShowDescription sd1 = ShowDescription.valueOf("desc1");
        ShowDescription sd2 = ShowDescription.valueOf("desc2");
        assertNotEquals(sd1, sd2);
    }


    /**
     * Null throws illegal argument exception.
     */
    @Test
    void nullThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> ShowDescription.valueOf(null));
    }

    /**
     * Empty throws illegal argument exception.
     */
    @Test
    void emptyThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> ShowDescription.valueOf(""));
    }

    /**
     * Blank throws illegal argument exception.
     */
    @Test
    void blankThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> ShowDescription.valueOf("   "));
    }

}
