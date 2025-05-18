package eapli.shodrone.showrequest.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShowDescriptionTest {

    @Test
    void valueOf_validDescription_createsInstance() {
        String desc = "A beautiful drone show for the new year.";
        ShowDescription sd = ShowDescription.valueOf(desc);
        assertNotNull(sd);
        assertEquals(desc, sd.value());
    }




    @Test
    void equals_sameObject_returnsTrue() {
        ShowDescription sd1 = ShowDescription.valueOf("desc");
        assertEquals(sd1, sd1);
    }

    @Test
    void equals_nullObject_returnsFalse() {
        ShowDescription sd1 = ShowDescription.valueOf("desc");
        assertNotEquals(null, sd1);
    }

    @Test
    void equals_differentClass_returnsFalse() {
        ShowDescription sd1 = ShowDescription.valueOf("desc");
        assertNotEquals("desc", sd1);
    }

    @Test
    void equals_sameValues_returnsTrue() {
        ShowDescription sd1 = ShowDescription.valueOf("desc");
        ShowDescription sd2 = ShowDescription.valueOf("desc");
        assertEquals(sd1, sd2);
    }

    @Test
    void equals_differentValues_returnsFalse() {
        ShowDescription sd1 = ShowDescription.valueOf("desc1");
        ShowDescription sd2 = ShowDescription.valueOf("desc2");
        assertNotEquals(sd1, sd2);
    }



    @Test
    void nullThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> ShowDescription.valueOf(null));
    }

    @Test
    void emptyThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> ShowDescription.valueOf(""));
    }

    @Test
    void blankThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> ShowDescription.valueOf("   "));
    }

}
