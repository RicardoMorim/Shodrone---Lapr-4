package eapli.shodrone.customer.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void ensurePositionCanBeCreatedWithValidTitle() {
        String validTitle = "Manager";
        Position position = Position.valueOf(validTitle);
        assertNotNull(position);
        assertEquals(validTitle, position.toString());
    }

    @Test
    void ensurePositionCreationFailsForEmptyTitle() {
        assertThrows(IllegalArgumentException.class, () -> Position.valueOf(""));
    }

    @Test
    void ensurePositionCreationFailsForNullTitle() {
        assertThrows(IllegalArgumentException.class, () -> Position.valueOf(null));
    }

    @Test
    void ensureSamePositionInstancesAreEqual() {
        Position position1 = Position.valueOf("Manager");
        assertEquals(position1, position1);
    }

    @Test
    void ensureDifferentPositionInstancesWithSameDataAreEqual() {
        Position position1 = Position.valueOf("Manager");
        Position position2 = Position.valueOf("Manager");
        assertEquals(position1, position2);
        assertEquals(position1.hashCode(), position2.hashCode());
    }

    @Test
    void ensurePositionInstancesWithDifferentDataAreNotEqual() {
        Position position1 = Position.valueOf("Manager");
        Position position2 = Position.valueOf("Developer");
        assertNotEquals(position1, position2);
        assertNotEquals(position1.hashCode(), position2.hashCode());
    }

    @Test
    void ensurePositionIsNotEqualToNull() {
        Position position1 = Position.valueOf("Manager");
        assertNotEquals(null, position1);
    }

    @Test
    void ensurePositionIsNotEqualToDifferentType() {
        Position position1 = Position.valueOf("Manager");
        assertNotEquals(position1, new Object());
    }

    @Test
    void ensureToStringReturnsPositionTitle() {
        String validTitle = "Sales Representative";
        Position position = Position.valueOf(validTitle);
        assertEquals(validTitle, position.toString());
    }
}