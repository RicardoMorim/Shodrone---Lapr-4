package eapli.shodrone.customer.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RepresentativeNameTest {

    private final String FIRST_NAME = "John";
    private final String LAST_NAME = "Doe";

    @Test
    void ensureRepresentativeNameCanBeCreatedWithValidNames() {
        RepresentativeName name = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        assertNotNull(name);
        assertEquals(FIRST_NAME, name.firstName());
        assertEquals(LAST_NAME, name.lastName());
    }

    @Test
    void ensureRepresentativeNameCreationFailsForEmptyFirstName() {
        assertThrows(IllegalArgumentException.class, () -> RepresentativeName.valueOf("", LAST_NAME));
    }

    @Test
    void ensureRepresentativeNameCreationFailsForNullFirstName() {
        assertThrows(IllegalArgumentException.class, () -> RepresentativeName.valueOf(null, LAST_NAME));
    }

    @Test
    void ensureRepresentativeNameCreationFailsForEmptyLastName() {
        assertThrows(IllegalArgumentException.class, () -> RepresentativeName.valueOf(FIRST_NAME, ""));
    }

    @Test
    void ensureRepresentativeNameCreationFailsForNullLastName() {
        assertThrows(IllegalArgumentException.class, () -> RepresentativeName.valueOf(FIRST_NAME, null));
    }

    @Test
    void ensureSameRepresentativeNameInstancesAreEqual() {
        RepresentativeName name1 = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        assertEquals(name1, name1);
    }

    @Test
    void ensureDifferentRepresentativeNameInstancesWithSameDataAreEqual() {
        RepresentativeName name1 = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        RepresentativeName name2 = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        assertEquals(name1, name2);
        assertEquals(name1.hashCode(), name2.hashCode());
    }

    @Test
    void ensureRepresentativeNameInstancesWithDifferentFirstNameAreNotEqual() {
        RepresentativeName name1 = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        RepresentativeName name2 = RepresentativeName.valueOf("Jane", LAST_NAME);
        assertNotEquals(name1, name2);
        assertNotEquals(name1.hashCode(), name2.hashCode());
    }

    @Test
    void ensureRepresentativeNameInstancesWithDifferentLastNameAreNotEqual() {
        RepresentativeName name1 = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        RepresentativeName name2 = RepresentativeName.valueOf(FIRST_NAME, "Smith");
        assertNotEquals(name1, name2);
        assertNotEquals(name1.hashCode(), name2.hashCode());
    }

    @Test
    void ensureRepresentativeNameIsNotEqualToNull() {
        RepresentativeName name1 = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        assertNotEquals(null, name1);
    }

    @Test
    void ensureRepresentativeNameIsNotEqualToDifferentType() {
        RepresentativeName name1 = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        assertNotEquals(name1, new Object());
    }

    @Test
    void ensureToStringReturnsFullName() {
        RepresentativeName name = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        assertEquals(FIRST_NAME + " " + LAST_NAME, name.toString());
    }
}