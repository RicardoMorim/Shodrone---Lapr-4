package eapli.shodrone.showrequest.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Exclusivity requirements test.
 */
class ExclusivityRequirementsTest {

    /**
     * Value of valid requirements creates instance.
     */
    @Test
    void valueOf_validRequirements_createsInstance() {
        String req = "Only our drones can fly in a 5km radius for 24 hours.";
        ExclusivityRequirements er = ExclusivityRequirements.valueOf(req);
        assertNotNull(er);
        assertEquals(req, er.value());
    }

    /**
     * Value of empty requirements creates instance.
     */
    @Test
    void valueOf_emptyRequirements_createsInstance() {
        ExclusivityRequirements er = ExclusivityRequirements.valueOf("");
        assertNotNull(er);
        assertEquals("", er.value());
    }

    /**
     * Value of null requirements creates instance.
     */
    @Test
    void valueOf_nullRequirements_createsInstance() {
        ExclusivityRequirements er = ExclusivityRequirements.valueOf(null);
        assertNotNull(er);
        assertNull(er.value());
    }

    /**
     * To string returns correct string.
     */
    @Test
    void toString_returnsCorrectString() {
        String req = "Test requirements";
        ExclusivityRequirements er = ExclusivityRequirements.valueOf(req);
        assertEquals(req, er.toString());

        ExclusivityRequirements erNull = ExclusivityRequirements.valueOf(null);
        assertEquals("", erNull.toString());

        ExclusivityRequirements erEmpty = ExclusivityRequirements.valueOf("");
        assertEquals("", erEmpty.toString());
    }

    /**
     * Value returns correct value.
     */
    @Test
    void value_returnsCorrectValue() {
        String req = "Another test";
        ExclusivityRequirements er = ExclusivityRequirements.valueOf(req);
        assertEquals(req, er.value());

        ExclusivityRequirements erNull = ExclusivityRequirements.valueOf(null);
        assertNull(erNull.value());
    }

    /**
     * Has requirements returns correct boolean.
     */
    @Test
    void hasRequirements_returnsCorrectBoolean() {
        ExclusivityRequirements erWithReq = ExclusivityRequirements.valueOf("Has requirements");
        assertTrue(erWithReq.hasRequirements());

        ExclusivityRequirements erEmpty = ExclusivityRequirements.valueOf("");
        assertFalse(erEmpty.hasRequirements());

        ExclusivityRequirements erNull = ExclusivityRequirements.valueOf(null);
        assertFalse(erNull.hasRequirements());

        ExclusivityRequirements erWhitespace = ExclusivityRequirements.valueOf("   ");
        assertFalse(erWhitespace.hasRequirements());
    }

    /**
     * Equals same object returns true.
     */
    @Test
    void equals_sameObject_returnsTrue() {
        ExclusivityRequirements er1 = ExclusivityRequirements.valueOf("req");
        assertEquals(er1, er1);
    }

    /**
     * Equals null object returns false.
     */
    @Test
    void equals_nullObject_returnsFalse() {
        ExclusivityRequirements er1 = ExclusivityRequirements.valueOf("req");
        assertNotEquals(null, er1);
    }

    /**
     * Equals different class returns false.
     */
    @Test
    void equals_differentClass_returnsFalse() {
        ExclusivityRequirements er1 = ExclusivityRequirements.valueOf("req");
        assertNotEquals("req", er1);
    }

    /**
     * Equals same values returns true.
     */
    @Test
    void equals_sameValues_returnsTrue() {
        ExclusivityRequirements er1 = ExclusivityRequirements.valueOf("req");
        ExclusivityRequirements er2 = ExclusivityRequirements.valueOf("req");
        assertEquals(er1, er2);
    }

    /**
     * Equals different values returns false.
     */
    @Test
    void equals_differentValues_returnsFalse() {
        ExclusivityRequirements er1 = ExclusivityRequirements.valueOf("req1");
        ExclusivityRequirements er2 = ExclusivityRequirements.valueOf("req2");
        assertNotEquals(er1, er2);
    }

    /**
     * Equals one null value other not null returns false.
     */
    @Test
    void equals_oneNullValueOtherNotNull_returnsFalse() {
        ExclusivityRequirements er1 = ExclusivityRequirements.valueOf(null);
        ExclusivityRequirements er2 = ExclusivityRequirements.valueOf("req2");
        assertNotEquals(er1, er2);
    }

    /**
     * Equals both null values returns true.
     */
    @Test
    void equals_bothNullValues_returnsTrue() {
        ExclusivityRequirements er1 = ExclusivityRequirements.valueOf(null);
        ExclusivityRequirements er2 = ExclusivityRequirements.valueOf(null);
        assertEquals(er1, er2);
    }


    /**
     * Hash code consistent for equal objects.
     */
    @Test
    void hashCode_consistentForEqualObjects() {
        ExclusivityRequirements er1 = ExclusivityRequirements.valueOf("req");
        ExclusivityRequirements er2 = ExclusivityRequirements.valueOf("req");
        assertEquals(er1.hashCode(), er2.hashCode());

        ExclusivityRequirements erNull1 = ExclusivityRequirements.valueOf(null);
        ExclusivityRequirements erNull2 = ExclusivityRequirements.valueOf(null);
        assertEquals(erNull1.hashCode(), erNull2.hashCode());
    }
}
