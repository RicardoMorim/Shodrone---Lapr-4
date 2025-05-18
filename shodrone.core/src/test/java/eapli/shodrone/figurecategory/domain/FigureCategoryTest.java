package eapli.shodrone.figurecategory.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Figure category test.
 */
class FigureCategoryTest {

    private CategoryCode code1;
    private CategoryName name1;
    private CategoryDescription description1;

    private CategoryCode code2;
    private CategoryName name2;
    private CategoryDescription description2;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        code1 = CategoryCode.valueOf("CAT001");
        name1 = CategoryName.valueOf("Category One");
        description1 = CategoryDescription.valueOf("Description for category one");

        code2 = CategoryCode.valueOf("CAT002");
        name2 = CategoryName.valueOf("Category Two");
        description2 = CategoryDescription.valueOf("Description for category two");
    }

    /**
     * Constructor valid parameters should create instance.
     */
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

    /**
     * Constructor null description should create instance.
     */
    @Test
    void constructor_nullDescription_shouldCreateInstance() {
        FigureCategory category = new FigureCategory(code1, name1, null);
        assertNotNull(category);
        assertEquals(code1, category.identity());
        assertEquals(name1, category.name());
        assertNull(category.description());
        assertEquals(CategoryStatus.ACTIVE, category.status());
    }

    /**
     * Constructor null code should throw exception.
     */
    @Test
    void constructor_nullCode_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new FigureCategory(null, name1, description1));
    }

    /**
     * Constructor null name should throw exception.
     */
    @Test
    void constructor_nullName_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new FigureCategory(code1, null, description1));
    }

    /**
     * Identity should return correct code.
     */
    @Test
    void identity_shouldReturnCorrectCode() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        assertEquals(code1, category.identity());
    }

    /**
     * Activate inactive category should become active and update timestamp.
     *
     * @throws InterruptedException the interrupted exception
     */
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

    /**
     * Activate already active category should throw exception.
     */
    @Test
    void activate_alreadyActiveCategory_shouldThrowException() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        assertTrue(category.status().equals(CategoryStatus.ACTIVE));
        assertThrows(IllegalStateException.class, category::activate);
    }

    /**
     * Deactivate active category should become inactive and update timestamp.
     *
     * @throws InterruptedException the interrupted exception
     */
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

    /**
     * Deactivate already inactive category should throw exception.
     */
    @Test
    void deactivate_alreadyInactiveCategory_shouldThrowException() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        category.deactivate();
        assertTrue(category.status().equals(CategoryStatus.INACTIVE));
        assertThrows(IllegalStateException.class, category::deactivate);
    }

    /**
     * Rename active category should update name.
     */
    @Test
    void rename_activeCategory_shouldUpdateName() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        CategoryName newName = CategoryName.valueOf("New Category Name");
        category.rename(newName);
        assertEquals(newName, category.name());
    }

    /**
     * Rename inactive category should throw exception.
     */
    @Test
    void rename_inactiveCategory_shouldThrowException() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        category.deactivate();
        CategoryName newName = CategoryName.valueOf("New Name");
        assertThrows(IllegalStateException.class, () -> category.rename(newName));
    }

    /**
     * Rename null new name should throw exception.
     */
    @Test
    void rename_nullNewName_shouldThrowException() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        assertThrows(IllegalArgumentException.class, () -> category.rename(null));
    }

    /**
     * Rename same name should not change name.
     */
    @Test
    void rename_sameName_shouldNotChangeName() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        category.rename(name1); // Rename with the same name
        assertEquals(name1, category.name());
    }

    /**
     * Update description active category should update description.
     */
    @Test
    void updateDescription_activeCategory_shouldUpdateDescription() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        CategoryDescription newDescription = CategoryDescription.valueOf("New updated description.");
        category.updateDescription(newDescription);
        assertEquals(newDescription, category.description());
    }

    /**
     * Update description active category to null description.
     */
    @Test
    void updateDescription_activeCategory_toNullDescription() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        category.updateDescription(null);
        assertNull(category.description());
    }

    /**
     * Update description inactive category should throw exception.
     */
    @Test
    void updateDescription_inactiveCategory_shouldThrowException() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        category.deactivate();
        CategoryDescription newDescription = CategoryDescription.valueOf("New Description");
        assertThrows(IllegalStateException.class, () -> category.updateDescription(newDescription));
    }

    /**
     * Update description same description should not change description.
     */
    @Test
    void updateDescription_sameDescription_shouldNotChangeDescription() {
        FigureCategory category = new FigureCategory(code1, name1, description1);
        category.updateDescription(description1); // Update with the same description
        assertEquals(description1, category.description());
    }

    /**
     * Equals same instance should return true.
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        assertEquals(category1, category1);
    }

    /**
     * Equals different instances same identity should return true.
     */
    @Test
    void equals_differentInstancesSameIdentity_shouldReturnTrue() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code1, name1, description1); // Same code, different instance
        // Default DomainEntities.areEqual checks identity only for Aggregate Roots
        assertEquals(category1, category2);
    }

    /**
     * Equals different identity should return false.
     */
    @Test
    void equals_differentIdentity_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code2, name2, description2);
        assertNotEquals(category1, category2);
    }

    /**
     * Equals null object should return false.
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        assertNotEquals(null, category1);
    }

    /**
     * Equals different class should return false.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        assertNotEquals("A String", category1);
    }

    /**
     * Hash code same identity should be equal.
     */
    @Test
    void hashCode_sameIdentity_shouldBeEqual() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code1, name1, description1);
        assertEquals(category1.hashCode(), category2.hashCode());
    }

    /**
     * Hash code different identity should be different in most cases.
     */
    @Test
    void hashCode_differentIdentity_shouldBeDifferentInMostCases() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code2, name2, description2);
        // Hash collisions are possible but should be rare for different identities.
        assertNotEquals(category1.hashCode(), category2.hashCode());
    }

    /**
     * Same as same instance should return true.
     */
    @Test
    void sameAs_sameInstance_shouldReturnTrue() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        assertTrue(category1.sameAs(category1));
    }

    /**
     * Same as identical values should return true.
     */
    @Test
    void sameAs_identicalValues_shouldReturnTrue() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code1, name1, description1);
        assertTrue(category1.sameAs(category2));
    }

    /**
     * Same as different code should return false.
     */
    @Test
    void sameAs_differentCode_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code2, name1, description1);
        assertFalse(category1.sameAs(category2));
    }

    /**
     * Same as different name should return false.
     */
    @Test
    void sameAs_differentName_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code1, name2, description1);
        assertFalse(category1.sameAs(category2));
    }

    /**
     * Same as different description should return false.
     */
    @Test
    void sameAs_differentDescription_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code1, name1, description2);
        assertFalse(category1.sameAs(category2));
    }

    /**
     * Same as one description null should return false.
     */
    @Test
    void sameAs_oneDescriptionNull_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code1, name1, null);
        assertFalse(category1.sameAs(category2));

        FigureCategory category3 = new FigureCategory(code1, name1, null);
        FigureCategory category4 = new FigureCategory(code1, name1, description1);
        assertFalse(category3.sameAs(category4));
    }

    /**
     * Same as both descriptions null should return true if other fields match.
     */
    @Test
    void sameAs_bothDescriptionsNull_shouldReturnTrueIfOtherFieldsMatch() {
        FigureCategory category1 = new FigureCategory(code1, name1, null);
        FigureCategory category2 = new FigureCategory(code1, name1, null);
        assertTrue(category1.sameAs(category2));
    }

    /**
     * Same as different status should return false.
     */
    @Test
    void sameAs_differentStatus_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        FigureCategory category2 = new FigureCategory(code1, name1, description1);
        category2.deactivate(); // Different status
        assertFalse(category1.sameAs(category2));
    }

    /**
     * Same as null object should return false.
     */
    @Test
    void sameAs_nullObject_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        assertFalse(category1.sameAs(null));
    }

    /**
     * Same as different class should return false.
     */
    @Test
    void sameAs_differentClass_shouldReturnFalse() {
        FigureCategory category1 = new FigureCategory(code1, name1, description1);
        assertFalse(category1.sameAs("A String"));
    }


    /**
     * Creation timestamp is effectively final.
     */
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
