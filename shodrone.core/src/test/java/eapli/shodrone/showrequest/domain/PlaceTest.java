package eapli.shodrone.showrequest.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Place test.
 */
class PlaceTest {

    /**
     * Value of valid place creates instance.
     */
    @Test
    void valueOf_validPlace_createsInstance() {
        String placeStreet = "Porto";
        String placeDescription = "A beautiful city in Portugal";
        String placeZip = "4743-123";
        String placeCountry = "Portugal";
        Place place = Place.valueOf(placeStreet, placeDescription, placeZip, placeCountry);
        assertNotNull(place);
        assertEquals(placeStreet, place.street());
    }

    /**
     * Value of null place throws illegal argument exception.
     */
    @Test
    void valueOf_nullPlace_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Place.valueOf(null, null, null, null));
    }

    /**
     * Value of empty place throws illegal argument exception.
     */
    @Test
    void valueOf_emptyPlace_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Place.valueOf("", "", "", ""));
    }

    /**
     * Value of blank place throws illegal argument exception.
     */
    @Test
    void valueOf_blankPlace_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Place.valueOf("   ", "  ", " ", " "));
    }


    /**
     * Equals same object returns true.
     */
    @Test
    void equals_sameObject_returnsTrue() {
        String placeStreet = "Porto";
        String placeDescription = "A beautiful city in Portugal";
        String placeZip = "4743-123";
        String placeCountry = "Portugal";
        Place place = Place.valueOf(placeStreet, placeDescription, placeZip, placeCountry);
        assertEquals(place, place);
    }


    /**
     * Equals same name returns true.
     */
    @Test
    void equals_sameName_returnsTrue() {
        String placeStreet = "Porto";
        String placeDescription = "A beautiful city in Portugal";
        String placeZip = "4743-123";
        String placeCountry = "Portugal";
        Place place = Place.valueOf(placeStreet, placeDescription, placeZip, placeCountry);
        Place place2 = Place.valueOf(placeStreet, placeDescription, placeZip, placeCountry);
        assertEquals(place, place2);
    }

    /**
     * Equals different name returns false.
     */
    @Test
    void equals_differentName_returnsFalse() {
        String placeStreet = "Porto";
        String placeDescription = "A beautiful city in Portugal";
        String placeZip = "4743-123";
        String placeCountry = "Portugal";
        Place place = Place.valueOf(placeStreet, placeDescription, placeZip, placeCountry);
        Place place2 = Place.valueOf("Lisboa", placeDescription, placeZip, placeCountry);
        assertNotEquals(place, place2);
    }

    /**
     * Hash code consistent for equal objects.
     */
    @Test
    void hashCode_consistentForEqualObjects() {
        String placeStreet = "Porto";
        String placeDescription = "A beautiful city in Portugal";
        String placeZip = "4743-123";
        String placeCountry = "Portugal";
        Place place = Place.valueOf(placeStreet, placeDescription, placeZip, placeCountry);
        Place place2 = Place.valueOf(placeStreet, placeDescription, placeZip, placeCountry);
        assertEquals(place.hashCode(), place2.hashCode());
    }

    /**
     * To string returns correct string.
     */
    @Test
    void toString_returnsCorrectString() {
        String placeStreet = "Porto";
        String placeDescription = "A beautiful city in Portugal";
        String placeZip = "4743-123";
        String placeCountry = "Portugal";
        Place place = Place.valueOf(placeStreet, placeDescription, placeZip, placeCountry);
        assertEquals("Porto, 4743-123, A beautiful city in Portugal, Portugal", place.toString());
    }
}
