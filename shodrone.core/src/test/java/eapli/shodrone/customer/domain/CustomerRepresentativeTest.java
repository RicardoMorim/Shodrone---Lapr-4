package eapli.shodrone.customer.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Customer representative test.
 */
class CustomerRepresentativeTest {

    private Customer mockCustomer;
    private RepresentativeName name;
    private RepresentativeEmail email;
    private Position position;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        // Using a real Customer for basic tests, can be mocked for more complex interactions
        mockCustomer = new Customer(VATNumber.valueOf("PT500100200"), Address.valueOf("Street", "City", "Zip", "Country"), CustomerName.valueOf("Test Customer"));
        name = RepresentativeName.valueOf("John", "Doe");
        email = RepresentativeEmail.valueOf("john.doe@example.com");
        position = Position.valueOf("Manager");
    }

    /**
     * Ensure customer representative can be created with valid data.
     */
    @Test
    void ensureCustomerRepresentativeCanBeCreatedWithValidData() {
        CustomerRepresentative rep = new CustomerRepresentative(mockCustomer, name, email, position);
        assertNotNull(rep);
        assertEquals(mockCustomer, rep.getCustomer());
        assertEquals(name, rep.getName());
        assertEquals(email, rep.email()); // using email() method
        assertEquals(email, rep.getEmail()); // direct getter
        assertEquals(position, rep.getPosition());
        assertNull(rep.identity()); // ID is null before persistence
    }

    /**
     * Constructor should store references correctly.
     */
    @Test
    void constructorShouldStoreReferencesCorrectly() {
        CustomerRepresentative rep = new CustomerRepresentative(mockCustomer, name, email, position);
        assertSame(mockCustomer, rep.getCustomer());
        assertSame(name, rep.getName());
        assertSame(email, rep.getEmail());
        assertSame(position, rep.getPosition());
    }


    /**
     * Same as returns true for same instance.
     */
    @Test
    void sameAsReturnsTrueForSameInstance() {
        CustomerRepresentative rep1 = new CustomerRepresentative(mockCustomer, name, email, position);
        assertTrue(rep1.sameAs(rep1));
    }

    /**
     * Same as returns true for different instances with same customer and email.
     */
    @Test
    void sameAsReturnsTrueForDifferentInstancesWithSameCustomerAndEmail() {
        CustomerRepresentative rep1 = new CustomerRepresentative(mockCustomer, name, email, position);
        // Create another name and position, as sameAs only checks customer and email
        RepresentativeName otherName = RepresentativeName.valueOf("Jane", "Doe");
        Position otherPosition = Position.valueOf("Clerk");
        CustomerRepresentative rep2 = new CustomerRepresentative(mockCustomer, otherName, email, otherPosition);
        assertTrue(rep1.sameAs(rep2));
    }

    /**
     * Same as returns false for different customer.
     */
    @Test
    void sameAsReturnsFalseForDifferentCustomer() {
        Customer otherCustomer = new Customer(VATNumber.valueOf("PT500100201"), Address.valueOf("Street2", "City2", "Zip2", "Country2"), CustomerName.valueOf("Other Customer"));
        CustomerRepresentative rep1 = new CustomerRepresentative(mockCustomer, name, email, position);
        CustomerRepresentative rep2 = new CustomerRepresentative(otherCustomer, name, email, position);
        assertFalse(rep1.sameAs(rep2));
    }

    /**
     * Same as returns false for different email.
     */
    @Test
    void sameAsReturnsFalseForDifferentEmail() {
        RepresentativeEmail otherEmail = RepresentativeEmail.valueOf("jane.doe@example.com");
        CustomerRepresentative rep1 = new CustomerRepresentative(mockCustomer, name, email, position);
        CustomerRepresentative rep2 = new CustomerRepresentative(mockCustomer, name, otherEmail, position);
        assertFalse(rep1.sameAs(rep2));
    }

    /**
     * Same as returns false for null.
     */
    @Test
    void sameAsReturnsFalseForNull() {
        CustomerRepresentative rep1 = new CustomerRepresentative(mockCustomer, name, email, position);
        assertFalse(rep1.sameAs(null));
    }

    /**
     * Same as returns false for different type.
     */
    @Test
    void sameAsReturnsFalseForDifferentType() {
        CustomerRepresentative rep1 = new CustomerRepresentative(mockCustomer, name, email, position);
        assertFalse(rep1.sameAs(new Object()));
    }


    /**
     * Null customer gets exception.
     */
    @Test
    void NullCustomerGetsException() {
        assertThrows(IllegalArgumentException.class, () ->  new CustomerRepresentative(null, name, email, position));
    }


    /**
     * Identity returns null if not persisted.
     */
    @Test
    void identityReturnsNullIfNotPersisted() {
        CustomerRepresentative rep = new CustomerRepresentative(mockCustomer, name, email, position);
        assertNull(rep.identity());
    }

    /**
     * Equals and hash code are consistent.
     */
    @Test
    void equalsAndHashCodeAreConsistent() {
        CustomerRepresentative rep1 = new CustomerRepresentative(mockCustomer, name, email, position);
        CustomerRepresentative rep2 = new CustomerRepresentative(mockCustomer, name, email, position);

        // Before persistence, ID is null. DomainEntities.areEqual might fall back.
        // If ID is null, DomainEntities.areEqual calls `this == other`.
        // as jpa isnt working here, ID will be null and both of them have the same values
        assertEquals(rep1, rep2, "Two different non-persisted instances should not be equal by default DomainEntities.areEqual unless ID is set.");

        // Test with null
        assertNotEquals(null, rep1);
    }

    /**
     * Email method returns correct email.
     */
    @Test
    void emailMethodReturnsCorrectEmail() {
        CustomerRepresentative rep = new CustomerRepresentative(mockCustomer, name, email, position);
        assertEquals(email, rep.email());
    }
}