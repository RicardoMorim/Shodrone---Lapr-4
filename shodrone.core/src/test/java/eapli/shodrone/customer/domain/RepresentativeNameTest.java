package eapli.shodrone.customer.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Representative name test.
 */
class RepresentativeNameTest {

    private final String FIRST_NAME = "John";
    private final String LAST_NAME = "Doe";

    /**
     * Ensure representative name can be created with valid names.
     */
    @Test
    void ensureRepresentativeNameCanBeCreatedWithValidNames() {
        RepresentativeName name = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        assertNotNull(name);
        assertEquals(FIRST_NAME, name.firstName());
        assertEquals(LAST_NAME, name.lastName());
    }

    /**
     * Ensure representative name creation fails for empty first name.
     */
    @Test
    void ensureRepresentativeNameCreationFailsForEmptyFirstName() {
        assertThrows(IllegalArgumentException.class, () -> RepresentativeName.valueOf("", LAST_NAME));
    }

    /**
     * Ensure representative name creation fails for null first name.
     */
    @Test
    void ensureRepresentativeNameCreationFailsForNullFirstName() {
        assertThrows(IllegalArgumentException.class, () -> RepresentativeName.valueOf(null, LAST_NAME));
    }

    /**
     * Ensure representative name creation fails for empty last name.
     */
    @Test
    void ensureRepresentativeNameCreationFailsForEmptyLastName() {
        assertThrows(IllegalArgumentException.class, () -> RepresentativeName.valueOf(FIRST_NAME, ""));
    }

    /**
     * Ensure representative name creation fails for null last name.
     */
    @Test
    void ensureRepresentativeNameCreationFailsForNullLastName() {
        assertThrows(IllegalArgumentException.class, () -> RepresentativeName.valueOf(FIRST_NAME, null));
    }

    /**
     * Ensure same representative name instances are equal.
     */
    @Test
    void ensureSameRepresentativeNameInstancesAreEqual() {
        RepresentativeName name1 = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        assertEquals(name1, name1);
    }

    /**
     * Ensure different representative name instances with same data are equal.
     */
    @Test
    void ensureDifferentRepresentativeNameInstancesWithSameDataAreEqual() {
        RepresentativeName name1 = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        RepresentativeName name2 = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        assertEquals(name1, name2);
        assertEquals(name1.hashCode(), name2.hashCode());
    }

    /**
     * Ensure representative name instances with different first name are not equal.
     */
    @Test
    void ensureRepresentativeNameInstancesWithDifferentFirstNameAreNotEqual() {
        RepresentativeName name1 = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        RepresentativeName name2 = RepresentativeName.valueOf("Jane", LAST_NAME);
        assertNotEquals(name1, name2);
        assertNotEquals(name1.hashCode(), name2.hashCode());
    }

    /**
     * Ensure representative name instances with different last name are not equal.
     */
    @Test
    void ensureRepresentativeNameInstancesWithDifferentLastNameAreNotEqual() {
        RepresentativeName name1 = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        RepresentativeName name2 = RepresentativeName.valueOf(FIRST_NAME, "Smith");
        assertNotEquals(name1, name2);
        assertNotEquals(name1.hashCode(), name2.hashCode());
    }

    /**
     * Ensure representative name is not equal to null.
     */
    @Test
    void ensureRepresentativeNameIsNotEqualToNull() {
        RepresentativeName name1 = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        assertNotEquals(null, name1);
    }

    /**
     * Ensure representative name is not equal to different type.
     */
    @Test
    void ensureRepresentativeNameIsNotEqualToDifferentType() {
        RepresentativeName name1 = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        assertNotEquals(name1, new Object());
    }

    /**
     * Ensure to string returns full name.
     */
    @Test
    void ensureToStringReturnsFullName() {
        RepresentativeName name = RepresentativeName.valueOf(FIRST_NAME, LAST_NAME);
        assertEquals(FIRST_NAME + " " + LAST_NAME, name.toString());
    }
}