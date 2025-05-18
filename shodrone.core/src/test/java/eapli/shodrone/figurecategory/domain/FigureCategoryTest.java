package eapli.shodrone.figurecategory.domain;

import eapli.framework.time.util.CurrentTimeCalendars;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.*;

class FigureCategoryTest {

    private CategoryCode code1;
    private CategoryName name1;
    private CategoryDescription description1;

    private CategoryCode code2;
    private CategoryName name2;
    private CategoryDescription description2;

    @BeforeEach
    void setUp() {
        code1 = CategoryCode.valueOf("CAT001");
        name1 = CategoryName.valueOf("Category One");
        description1 = CategoryDescription.valueOf("Description for category one");

        code2 = CategoryCode.valueOf("CAT002");
        name2 = CategoryName.valueOf("Category Two");
        description2 = CategoryDescription.valueOf("Description for category two");
    }

    @Test
    void constructor_validParameters_shouldCreateInstance() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        assertNotNull(category);
        assertEquals(code1, category.identity());
        assertEquals(name1, category.name());
        assertEquals(description1, category.description());
        assertEquals(CategoryStatus.ACTIVE, category.status());
        assertNotNull(category.creationDate());
        assertNotNull(category.statusAlterationDate());
        // Creation and status alteration date should be very close for a new object
    }

    @Test
    void constructor_nullDescription_shouldCreateInstance() {
        FigureCategory category = new FigureCategory(code1, name1, null);
        assertNotNull(category);
        assertEquals(code1, category.identity());
        assertEquals(name1, category.name());
        assertNull(category.description());
        assertEquals(CategoryStatus.ACTIVE, category.status());
    }

    @Test
    void constructor_nullCode_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new FigureCategory(null, name1, description1));
    }

    @Test
    void constructor_nullName_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new FigureCategory(code1, null, description1));
    }

    @Test
    void identity_shouldReturnCorrectCode() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        assertEquals(code1, category.identity());
    }

    @Test
    void activate_inactiveCategory_shouldBecomeActiveAndUpdateTimestamp() throws InterruptedException {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        category.deactivate(); // Make it inactive first
        StatusAlterationTimestamp oldTimestamp = category.statusAlterationDate();

        // Ensure time progresses for timestamp check
        Thread.sleep(10);

        category.activate();
        assertEquals(CategoryStatus.ACTIVE, category.status());
        assertNotEquals(oldTimestamp, category.statusAlterationDate());
        assertTrue(category.statusAlterationDate().asCalendar().after(oldTimestamp.asCalendar()));
    }

    @Test
    void activate_alreadyActiveCategory_shouldThrowException() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        assertTrue(category.status().equals(CategoryStatus.ACTIVE));
        assertThrows(IllegalStateException.class, category::activate);
    }

    @Test
    void deactivate_activeCategory_shouldBecomeInactiveAndUpdateTimestamp() throws InterruptedException {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        assertEquals(CategoryStatus.ACTIVE, category.status());
        StatusAlterationTimestamp oldTimestamp = category.statusAlterationDate();

        // Ensure time progresses for timestamp check
        Thread.sleep(10);

        category.deactivate();
        assertEquals(CategoryStatus.INACTIVE, category.status());
        assertNotEquals(oldTimestamp, category.statusAlterationDate());
        assertTrue(category.statusAlterationDate().asCalendar().after(oldTimestamp.asCalendar()));
    }

    @Test
    void deactivate_alreadyInactiveCategory_shouldThrowException() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        category.deactivate();
        assertTrue(category.status().equals(CategoryStatus.INACTIVE));
        assertThrows(IllegalStateException.class, category::deactivate);
    }

    @Test
    void rename_activeCategory_shouldUpdateName() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        CategoryName newName = CategoryName.valueOf("New Category Name");
        category.rename(newName);
        assertEquals(newName, category.name());
    }

    @Test
    void rename_inactiveCategory_shouldThrowException() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        category.deactivate();
        CategoryName newName = CategoryName.valueOf("New Name");
        assertThrows(IllegalStateException.class, () -> category.rename(newName));
    }

    @Test
    void rename_nullNewName_shouldThrowException() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        assertThrows(IllegalArgumentException.class, () -> category.rename(null));
    }

    @Test
    void rename_sameName_shouldNotChangeName() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        category.rename(name1); // Rename with the same name
        assertEquals(name1, category.name());
    }

    @Test
    void updateDescription_activeCategory_shouldUpdateDescription() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        CategoryDescription newDescription = CategoryDescription.valueOf("New updated description.");
        category.updateDescription(newDescription);
        assertEquals(newDescription, category.description());
    }

    @Test
    void updateDescription_activeCategory_toNullDescription() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        category.updateDescription(null);
        assertNull(category.description());
    }

    @Test
    void updateDescription_inactiveCategory_shouldThrowException() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        category.deactivate();
        CategoryDescription newDescription = CategoryDescription.valueOf("New Description");
        assertThrows(IllegalStateException.class, () -> category.updateDescription(newDescription));
    }

    @Test
    void updateDescription_sameDescription_shouldNotChangeDescription() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        category.updateDescription(description1); // Update with the same description
        assertEquals(description1, category.description());
    }

    @Test
    void equals_sameInstance_shouldReturnTrue() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        assertEquals(category1, category1);
    }

    @Test
    void equals_differentInstancesSameIdentity_shouldReturnTrue() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code1, name1, description1); // Same code, different instance
        // Default DomainEntities.areEqual checks identity only for Aggregate Roots
        assertEquals(category1, category2);
    }

    @Test
    void equals_differentIdentity_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code2, name2, description2);
        assertNotEquals(category1, category2);
    }

    @Test
    void equals_nullObject_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        assertNotEquals(null, category1);
    }

    @Test
    void equals_differentClass_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        assertNotEquals("A String", category1);
    }

    @Test
    void hashCode_sameIdentity_shouldBeEqual() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code1, name1, description1);
        assertEquals(category1.hashCode(), category2.hashCode());
    }

    @Test
    void hashCode_differentIdentity_shouldBeDifferentInMostCases() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code2, name2, description2);
        // Hash collisions are possible but should be rare for different identities.
        assertNotEquals(category1.hashCode(), category2.hashCode());
    }

    @Test
    void sameAs_sameInstance_shouldReturnTrue() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        assertTrue(category1.sameAs(category1));
    }

    @Test
    void sameAs_identicalValues_shouldReturnTrue() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code1, name1, description1);
        assertTrue(category1.sameAs(category2));
    }

    @Test
    void sameAs_differentCode_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code2, name1, description1);
        assertFalse(category1.sameAs(category2));
    }

    @Test
    void sameAs_differentName_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code1, name2, description1);
        assertFalse(category1.sameAs(category2));
    }

    @Test
    void sameAs_differentDescription_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code1, name1, description2);
        assertFalse(category1.sameAs(category2));
    }

    @Test
    void sameAs_oneDescriptionNull_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code1, name1, null);
        assertFalse(category1.sameAs(category2));

        FigureCategory category3 = new FigureCategory(code1, name1, null);
        FigureCategory category4 = new FigureCategory(code1, name1, description1);
        assertFalse(category3.sameAs(category4));
    }

    @Test
    void sameAs_bothDescriptionsNull_shouldReturnTrueIfOtherFieldsMatch() {
        FigureCategory category1 = new FigureCategory(code1, name1, null);
        FigureCategory category2 = new FigureCategory(code1, name1, null);
        assertTrue(category1.sameAs(category2));
    }

    @Test
    void sameAs_differentStatus_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code1, name1, description1);
        category2.deactivate(); // Different status
        assertFalse(category1.sameAs(category2));
    }

    @Test
    void sameAs_nullObject_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        assertFalse(category1.sameAs(null));
    }

    @Test
    void sameAs_differentClass_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        assertFalse(category1.sameAs("A String"));
    }


    @Test
    void creationTimestamp_isEffectivelyFinal() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        CreationTimestamp initialCreationDate = category.creationDate();

        category.rename(CategoryName.valueOf("New Name"));
        category.updateDescription(CategoryDescription.valueOf("New Desc"));
        category.deactivate();
        category.activate();

        assertEquals(initialCreationDate, category.creationDate(), "Creation timestamp should not change after modifications.");
        assertEquals(initialCreationDate.asCalendar(), category.creationDate().asCalendar(), "Creation timestamp value should not change.");
    }

}
