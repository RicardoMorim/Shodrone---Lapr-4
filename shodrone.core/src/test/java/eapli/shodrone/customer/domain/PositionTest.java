package eapli.shodrone.customer.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Position test.
 */
class PositionTest {

    /**
     * Ensure position can be created with valid title.
     */
    @Test
    void ensurePositionCanBeCreatedWithValidTitle() {
        String validTitle = "Manager";
        Position position = Position.valueOf(validTitle);
        assertNotNull(position);
        assertEquals(validTitle, position.toString());
    }

    /**
     * Ensure position creation fails for empty title.
     */
    @Test
    void ensurePositionCreationFailsForEmptyTitle() {
        assertThrows(IllegalArgumentException.class, () -> Position.valueOf(""));
    }

    /**
     * Ensure position creation fails for null title.
     */
    @Test
    void ensurePositionCreationFailsForNullTitle() {
        assertThrows(IllegalArgumentException.class, () -> Position.valueOf(null));
    }

    /**
     * Ensure same position instances are equal.
     */
    @Test
    void ensureSamePositionInstancesAreEqual() {
        Position position1 = Position.valueOf("Manager");
        assertEquals(position1, position1);
    }

    /**
     * Ensure different position instances with same data are equal.
     */
    @Test
    void ensureDifferentPositionInstancesWithSameDataAreEqual() {
        Position position1 = Position.valueOf("Manager");
        Position position2 = Position.valueOf("Manager");
        assertEquals(position1, position2);
        assertEquals(position1.hashCode(), position2.hashCode());
    }

    /**
     * Ensure position instances with different data are not equal.
     */
    @Test
    void ensurePositionInstancesWithDifferentDataAreNotEqual() {
        Position position1 = Position.valueOf("Manager");
        Position position2 = Position.valueOf("Developer");
        assertNotEquals(position1, position2);
        assertNotEquals(position1.hashCode(), position2.hashCode());
    }

    /**
     * Ensure position is not equal to null.
     */
    @Test
    void ensurePositionIsNotEqualToNull() {
        Position position1 = Position.valueOf("Manager");
        assertNotEquals(null, position1);
    }

    /**
     * Ensure position is not equal to different type.
     */
    @Test
    void ensurePositionIsNotEqualToDifferentType() {
        Position position1 = Position.valueOf("Manager");
        assertNotEquals(position1, new Object());
    }

    /**
     * Ensure to string returns position title.
     */
    @Test
    void ensureToStringReturnsPositionTitle() {
        String validTitle = "Sales Representative";
        Position position = Position.valueOf(validTitle);
        assertEquals(validTitle, position.toString());
    }
}