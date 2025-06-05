package eapli.shodrone.showproposal.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for CreatedBy value object (US310)
 */
class CreatedByTest {

    @Test
    void valueOf_validUsername_shouldCreateInstance() {
        String username = "john.doe@company.com";
        CreatedBy createdBy = CreatedBy.valueOf(username);

        assertNotNull(createdBy);
        assertEquals(username, createdBy.value());
    }

    @Test
    void valueOf_nullUsername_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                CreatedBy.valueOf(null));
    }

    @Test
    void valueOf_emptyUsername_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                CreatedBy.valueOf(""));
    }

    @Test
    void valueOf_blankUsername_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                CreatedBy.valueOf("   "));
        assertThrows(IllegalArgumentException.class, () ->
                CreatedBy.valueOf("\t"));
        assertThrows(IllegalArgumentException.class, () ->
                CreatedBy.valueOf("\n"));
    }

    @Test
    void valueOf_usernameWithWhitespace_shouldTrimAndCreateInstance() {
        String usernameWithWhitespace = "  john.doe@company.com  ";
        String expectedTrimmed = "john.doe@company.com";
        CreatedBy createdBy = CreatedBy.valueOf(usernameWithWhitespace);

        assertEquals(expectedTrimmed, createdBy.value());
    }

    @Test
    void value_shouldReturnCorrectUsername() {
        String username = "admin@system.com";
        CreatedBy createdBy = CreatedBy.valueOf(username);
        assertEquals(username, createdBy.value());
    }

    @Test
    void equals_sameValue_shouldReturnTrue() {
        CreatedBy createdBy1 = CreatedBy.valueOf("user@test.com");
        CreatedBy createdBy2 = CreatedBy.valueOf("user@test.com");
        assertEquals(createdBy1, createdBy2);
    }

    @Test
    void equals_differentValue_shouldReturnFalse() {
        CreatedBy createdBy1 = CreatedBy.valueOf("user1@test.com");
        CreatedBy createdBy2 = CreatedBy.valueOf("user2@test.com");
        assertNotEquals(createdBy1, createdBy2);
    }

    @Test
    void equals_sameInstance_shouldReturnTrue() {
        CreatedBy createdBy = CreatedBy.valueOf("user@test.com");
        assertEquals(createdBy, createdBy);
    }

    @Test
    void equals_nullObject_shouldReturnFalse() {
        CreatedBy createdBy = CreatedBy.valueOf("user@test.com");
        assertNotEquals(createdBy, null);
    }

    @Test
    void equals_differentClass_shouldReturnFalse() {
        CreatedBy createdBy = CreatedBy.valueOf("user@test.com");
        assertNotEquals(createdBy, "user@test.com");
    }

    @Test
    void hashCode_sameValue_shouldBeEqual() {
        CreatedBy createdBy1 = CreatedBy.valueOf("user@test.com");
        CreatedBy createdBy2 = CreatedBy.valueOf("user@test.com");
        assertEquals(createdBy1.hashCode(), createdBy2.hashCode());
    }

    @Test
    void hashCode_differentValue_shouldBeDifferent() {
        CreatedBy createdBy1 = CreatedBy.valueOf("user1@test.com");
        CreatedBy createdBy2 = CreatedBy.valueOf("user2@test.com");
        assertNotEquals(createdBy1.hashCode(), createdBy2.hashCode());
    }

    @Test
    void toString_shouldReturnUsername() {
        String username = "test.user@company.com";
        CreatedBy createdBy = CreatedBy.valueOf(username);
        assertEquals(username, createdBy.toString());
    }

    @Test
    void compareTo_lesserValue_shouldReturnNegative() {
        CreatedBy createdBy1 = CreatedBy.valueOf("a@test.com");
        CreatedBy createdBy2 = CreatedBy.valueOf("b@test.com");
        assertTrue(createdBy1.compareTo(createdBy2) < 0);
    }

    @Test
    void compareTo_greaterValue_shouldReturnPositive() {
        CreatedBy createdBy1 = CreatedBy.valueOf("b@test.com");
        CreatedBy createdBy2 = CreatedBy.valueOf("a@test.com");
        assertTrue(createdBy1.compareTo(createdBy2) > 0);
    }

    @Test
    void compareTo_equalValue_shouldReturnZero() {
        CreatedBy createdBy1 = CreatedBy.valueOf("user@test.com");
        CreatedBy createdBy2 = CreatedBy.valueOf("user@test.com");
        assertEquals(0, createdBy1.compareTo(createdBy2));
    }

    @Test
    void valueOf_systemUser_shouldCreateInstance() {
        CreatedBy systemUser = CreatedBy.valueOf("SYSTEM");
        assertEquals("SYSTEM", systemUser.value());
    }

    @Test
    void valueOf_emailFormat_shouldCreateInstance() {
        String email = "john.doe@company.com";
        CreatedBy createdBy = CreatedBy.valueOf(email);
        assertEquals(email, createdBy.value());
    }

    @Test
    void valueOf_simpleUsername_shouldCreateInstance() {
        String username = "admin";
        CreatedBy createdBy = CreatedBy.valueOf(username);
        assertEquals(username, createdBy.value());
    }
}