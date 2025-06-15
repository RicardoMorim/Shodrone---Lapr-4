package eapli.shodrone.showproposal.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for CreatedBy value object (US310)
 */
class CreatedByTest {

    /**
     * Value of valid username should create instance.
     */
    @Test
    void valueOf_validUsername_shouldCreateInstance() {
        String username = "john.doe@company.com";
        CreatedBy createdBy = CreatedBy.valueOf(username);

        assertNotNull(createdBy);
        assertEquals(username, createdBy.value());
    }

    /**
     * Value of null username should throw illegal argument exception.
     */
    @Test
    void valueOf_nullUsername_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                CreatedBy.valueOf(null));
    }

    /**
     * Value of empty username should throw illegal argument exception.
     */
    @Test
    void valueOf_emptyUsername_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                CreatedBy.valueOf(""));
    }

    /**
     * Value of blank username should throw illegal argument exception.
     */
    @Test
    void valueOf_blankUsername_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                CreatedBy.valueOf("   "));
        assertThrows(IllegalArgumentException.class, () ->
                CreatedBy.valueOf("\t"));
        assertThrows(IllegalArgumentException.class, () ->
                CreatedBy.valueOf("\n"));
    }

    /**
     * Value of username with whitespace should trim and create instance.
     */
    @Test
    void valueOf_usernameWithWhitespace_shouldTrimAndCreateInstance() {
        String usernameWithWhitespace = "  john.doe@company.com  ";
        String expectedTrimmed = "john.doe@company.com";
        CreatedBy createdBy = CreatedBy.valueOf(usernameWithWhitespace);

        assertEquals(expectedTrimmed, createdBy.value());
    }

    /**
     * Value should return correct username.
     */
    @Test
    void value_shouldReturnCorrectUsername() {
        String username = "admin@system.com";
        CreatedBy createdBy = CreatedBy.valueOf(username);
        assertEquals(username, createdBy.value());
    }

    /**
     * Equals same value should return true.
     */
    @Test
    void equals_sameValue_shouldReturnTrue() {
        CreatedBy createdBy1 = CreatedBy.valueOf("user@test.com");
        CreatedBy createdBy2 = CreatedBy.valueOf("user@test.com");
        assertEquals(createdBy1, createdBy2);
    }

    /**
     * Equals different value should return false.
     */
    @Test
    void equals_differentValue_shouldReturnFalse() {
        CreatedBy createdBy1 = CreatedBy.valueOf("user1@test.com");
        CreatedBy createdBy2 = CreatedBy.valueOf("user2@test.com");
        assertNotEquals(createdBy1, createdBy2);
    }

    /**
     * Equals same instance should return true.
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        CreatedBy createdBy = CreatedBy.valueOf("user@test.com");
        assertEquals(createdBy, createdBy);
    }

    /**
     * Equals null object should return false.
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        CreatedBy createdBy = CreatedBy.valueOf("user@test.com");
        assertNotEquals(createdBy, null);
    }

    /**
     * Equals different class should return false.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        CreatedBy createdBy = CreatedBy.valueOf("user@test.com");
        assertNotEquals(createdBy, "user@test.com");
    }

    /**
     * Hash code same value should be equal.
     */
    @Test
    void hashCode_sameValue_shouldBeEqual() {
        CreatedBy createdBy1 = CreatedBy.valueOf("user@test.com");
        CreatedBy createdBy2 = CreatedBy.valueOf("user@test.com");
        assertEquals(createdBy1.hashCode(), createdBy2.hashCode());
    }

    /**
     * Hash code different value should be different.
     */
    @Test
    void hashCode_differentValue_shouldBeDifferent() {
        CreatedBy createdBy1 = CreatedBy.valueOf("user1@test.com");
        CreatedBy createdBy2 = CreatedBy.valueOf("user2@test.com");
        assertNotEquals(createdBy1.hashCode(), createdBy2.hashCode());
    }

    /**
     * To string should return username.
     */
    @Test
    void toString_shouldReturnUsername() {
        String username = "test.user@company.com";
        CreatedBy createdBy = CreatedBy.valueOf(username);
        assertEquals(username, createdBy.toString());
    }

    /**
     * Compare to lesser value should return negative.
     */
    @Test
    void compareTo_lesserValue_shouldReturnNegative() {
        CreatedBy createdBy1 = CreatedBy.valueOf("a@test.com");
        CreatedBy createdBy2 = CreatedBy.valueOf("b@test.com");
        assertTrue(createdBy1.compareTo(createdBy2) < 0);
    }

    /**
     * Compare to greater value should return positive.
     */
    @Test
    void compareTo_greaterValue_shouldReturnPositive() {
        CreatedBy createdBy1 = CreatedBy.valueOf("b@test.com");
        CreatedBy createdBy2 = CreatedBy.valueOf("a@test.com");
        assertTrue(createdBy1.compareTo(createdBy2) > 0);
    }

    /**
     * Compare to equal value should return zero.
     */
    @Test
    void compareTo_equalValue_shouldReturnZero() {
        CreatedBy createdBy1 = CreatedBy.valueOf("user@test.com");
        CreatedBy createdBy2 = CreatedBy.valueOf("user@test.com");
        assertEquals(0, createdBy1.compareTo(createdBy2));
    }

    /**
     * Value of system user should create instance.
     */
    @Test
    void valueOf_systemUser_shouldCreateInstance() {
        CreatedBy systemUser = CreatedBy.valueOf("SYSTEM");
        assertEquals("SYSTEM", systemUser.value());
    }

    /**
     * Value of email format should create instance.
     */
    @Test
    void valueOf_emailFormat_shouldCreateInstance() {
        String email = "john.doe@company.com";
        CreatedBy createdBy = CreatedBy.valueOf(email);
        assertEquals(email, createdBy.value());
    }

    /**
     * Value of simple username should create instance.
     */
    @Test
    void valueOf_simpleUsername_shouldCreateInstance() {
        String username = "admin";
        CreatedBy createdBy = CreatedBy.valueOf(username);
        assertEquals(username, createdBy.value());
    }
}