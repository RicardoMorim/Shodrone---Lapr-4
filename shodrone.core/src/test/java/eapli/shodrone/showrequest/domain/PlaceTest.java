package eapli.shodrone.showrequest.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlaceTest {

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

    @Test
    void valueOf_nullPlace_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Place.valueOf(null, null, null, null));
    }

    @Test
    void valueOf_emptyPlace_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Place.valueOf("", "", "", ""));
    }

    @Test
    void valueOf_blankPlace_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Place.valueOf("   ", "  ", " ", " "));
    }


    @Test
    void equals_sameObject_returnsTrue() {
        String placeStreet = "Porto";
        String placeDescription = "A beautiful city in Portugal";
        String placeZip = "4743-123";
        String placeCountry = "Portugal";
        Place place = Place.valueOf(placeStreet, placeDescription, placeZip, placeCountry);
        assertEquals(place, place);
    }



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
