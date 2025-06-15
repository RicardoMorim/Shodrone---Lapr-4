package eapli.shodrone.customer.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Customer test.
 */
class CustomerTest {

    private VATNumber vatNumber;
    private Address address;
    private RepresentativeName repName;
    private RepresentativeEmail repEmail;
    private Position repPosition;
    private CustomerName name;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        vatNumber = VATNumber.valueOf("PT123456789");
        address = Address.valueOf("Main Street 1", "Porto", "4000-001", "Portugal");
        name = CustomerName.valueOf("Test Customer");
        repName = RepresentativeName.valueOf("John", "Doe");
        repEmail = RepresentativeEmail.valueOf("john.doe@example.com");
        repPosition = Position.valueOf("Manager");
    }

    /**
     * Ensure customer created with valid data.
     */
    @Test
    void ensureCustomerCreatedWithValidData() {
        Customer customer = new Customer(vatNumber, address, name);
        assertNotNull(customer);
        assertEquals(vatNumber, customer.identity());
        assertEquals(vatNumber, customer.getVatNumber());
        assertEquals(address, customer.getAddress());
        assertEquals(CustomerStatus.CREATED, customer.getStatus());
        assertTrue(customer.getRepresentatives().isEmpty());
        assertNull(customer.getVersion()); // Version is null initially
    }

    /**
     * Ensure customer creation fails with null vat number.
     */
    @Test
    void ensureCustomerCreationFailsWithNullVATNumber() {
        assertThrows(IllegalArgumentException.class, () -> new Customer(null, address, name));
    }

    /**
     * Ensure customer creation fails with null address.
     */
    @Test
    void ensureCustomerCreationFailsWithNullAddress() {
        assertThrows(IllegalArgumentException.class, () -> new Customer(vatNumber, null, name));
    }

    /**
     * Identity returns vat number.
     */
    @Test
    void identityReturnsVATNumber() {
        Customer customer = new Customer(vatNumber, address, name);
        assertEquals(vatNumber, customer.identity());
    }

    /**
     * Same as returns true for same instance.
     */
    @Test
    void sameAsReturnsTrueForSameInstance() {
        Customer customer = new Customer(vatNumber, address, name);
        assertTrue(customer.sameAs(customer));
    }

    /**
     * Same as returns true for different instances with same identity.
     */
    @Test
    void sameAsReturnsTrueForDifferentInstancesWithSameIdentity() {
        Customer customer1 = new Customer(vatNumber, address, name);
        // Simulate another instance that would have the same ID if persisted and reloaded
        Customer customer2 = new Customer(vatNumber, Address.valueOf("Other Street", "Other City", "Zip", "Country"), name);
        assertTrue(customer1.sameAs(customer2)); // Based on identity() comparison
    }

    /**
     * Same as returns false for different identity.
     */
    @Test
    void sameAsReturnsFalseForDifferentIdentity() {
        Customer customer1 = new Customer(vatNumber, address, name);
        VATNumber otherVAT = VATNumber.valueOf("ES987654321");
        Customer customer2 = new Customer(otherVAT, address, name);
        assertFalse(customer1.sameAs(customer2));
    }

    /**
     * Same as returns false for null.
     */
    @Test
    void sameAsReturnsFalseForNull() {
        Customer customer = new Customer(vatNumber, address, name);
        assertFalse(customer.sameAs(null));
    }

    /**
     * Same as returns false for different type.
     */
    @Test
    void sameAsReturnsFalseForDifferentType() {
        Customer customer = new Customer(vatNumber, address, name);
        assertFalse(customer.sameAs(new Object()));
    }

    /**
     * Add representative with name email position successfully.
     */
    @Test
    void addRepresentativeWithNameEmailPositionSuccessfully() {
        Customer customer = new Customer(vatNumber, address, name);
        CustomerRepresentative rep = customer.addRepresentative(repName, repEmail, repPosition);

        assertNotNull(rep);
        assertEquals(1, customer.getRepresentatives().size());
        assertTrue(customer.getRepresentatives().contains(rep));
        assertEquals(customer, rep.getCustomer());
        assertEquals(repName, rep.getName());
        assertEquals(repEmail, rep.email());
        assertEquals(repPosition, rep.getPosition());
    }

    /**
     * Add representative with name email position fails with null name.
     */
    @Test
    void addRepresentativeWithNameEmailPositionFailsWithNullName() {
        Customer customer = new Customer(vatNumber, address, name);
        assertThrows(IllegalArgumentException.class, () -> customer.addRepresentative(null, repEmail, repPosition));
    }

    /**
     * Add representative with name email position fails with null email.
     */
    @Test
    void addRepresentativeWithNameEmailPositionFailsWithNullEmail() {
        Customer customer = new Customer(vatNumber, address, name);
        assertThrows(IllegalArgumentException.class, () -> customer.addRepresentative(repName, null, repPosition));
    }

    /**
     * Add representative with name email position fails with null position.
     */
    @Test
    void addRepresentativeWithNameEmailPositionFailsWithNullPosition() {
        Customer customer = new Customer(vatNumber, address, name);
        assertThrows(IllegalArgumentException.class, () -> customer.addRepresentative(repName, repEmail, null));
    }

    /**
     * Add representative with name email position fails for duplicate email.
     */
    @Test
    void addRepresentativeWithNameEmailPositionFailsForDuplicateEmail() {
        Customer customer = new Customer(vatNumber, address, name);
        customer.addRepresentative(repName, repEmail, repPosition);
        RepresentativeName otherName = RepresentativeName.valueOf("Jane", "Smith");
        Position otherPosition = Position.valueOf("Analyst");
        assertThrows(IllegalArgumentException.class, () -> customer.addRepresentative(otherName, repEmail, otherPosition));
    }

    /**
     * Add representative object successfully.
     */
    @Test
    void addRepresentativeObjectSuccessfully() {
        Customer customer = new Customer(vatNumber, address, name);
        CustomerRepresentative representative = new CustomerRepresentative(customer, repName, repEmail, repPosition);

        assertTrue(customer.addRepresentative(representative));
        assertEquals(1, customer.getRepresentatives().size());
        assertTrue(customer.getRepresentatives().contains(representative));
    }

    /**
     * Add representative object fails with null representative.
     */
    @Test
    void addRepresentativeObjectFailsWithNullRepresentative() {
        Customer customer = new Customer(vatNumber, address, name);
        assertThrows(IllegalArgumentException.class, () -> customer.addRepresentative((CustomerRepresentative) null));
    }

    /**
     * Add representative object fails if representative belongs to different customer.
     */
    @Test
    void addRepresentativeObjectFailsIfRepresentativeBelongsToDifferentCustomer() {
        Customer customer1 = new Customer(vatNumber, address, name);
        VATNumber otherVat = VATNumber.valueOf("DE111222333");
        Address otherAddress = Address.valueOf("Berlin Str 1", "Berlin", "10115", "Germany");
        Customer customer2 = new Customer(otherVat, otherAddress, name);

        CustomerRepresentative representativeForCustomer2 = new CustomerRepresentative(customer2, repName, repEmail, repPosition);

        // The check is `!this.equals(representative.getCustomer())`
        // Since customer1 and customer2 are different, this should throw.
        assertThrows(IllegalArgumentException.class, () -> customer1.addRepresentative(representativeForCustomer2));
    }


    /**
     * Add representative object adds same representative instance returns false.
     */
    @Test
    void addRepresentativeObjectAddsSameRepresentativeInstanceReturnsFalse() {
        Customer customer = new Customer(vatNumber, address, name);
        CustomerRepresentative rep = customer.addRepresentative(repName, repEmail, repPosition);
        // Adding the exact same instance again, Set.add() returns false
        assertFalse(customer.addRepresentative(rep));
        assertEquals(1, customer.getRepresentatives().size());
    }


    /**
     * Remove representative successfully.
     */
    @Test
    void removeRepresentativeSuccessfully() {
        Customer customer = new Customer(vatNumber, address, name);
        CustomerRepresentative rep = customer.addRepresentative(repName, repEmail, repPosition);
        assertEquals(1, customer.getRepresentatives().size());


        boolean removed = customer.removeRepresentative(rep);
        assertTrue(removed);
        assertTrue(customer.getRepresentatives().isEmpty());
    }

    /**
     * Remove representative non existing.
     */
    @Test
    void removeRepresentativeNonExisting() {
        Customer customer = new Customer(vatNumber, address, name);
        CustomerRepresentative repAdded = customer.addRepresentative(repName, repEmail, repPosition);

        RepresentativeName otherName = RepresentativeName.valueOf("Other", "Person");
        RepresentativeEmail otherEmail = RepresentativeEmail.valueOf("other@example.com");
        Position otherPos = Position.valueOf("Intern");
        CustomerRepresentative repNotAdded = new CustomerRepresentative(customer, otherName, otherEmail, otherPos);

        // As per analysis of `removeRepresentative` condition, this will proceed to `this.representatives.remove`
        boolean removed = customer.removeRepresentative(repNotAdded);
        assertFalse(removed); // `Set.remove` returns false if element not present
        assertEquals(1, customer.getRepresentatives().size());
    }

    /**
     * Remove representative null.
     */
    @Test
    void removeRepresentativeNull() {
        Customer customer = new Customer(vatNumber, address, name);
        customer.addRepresentative(repName, repEmail, repPosition);
        // The condition `if (representative == null || !representative.sameAs(this))`
        // if representative is null, it returns false.
        boolean removed = customer.removeRepresentative(null);
        assertFalse(removed);
        assertEquals(1, customer.getRepresentatives().size());
    }

    /**
     * Change status successfully.
     */
    @Test
    void changeStatusSuccessfully() {
        Customer customer = new Customer(vatNumber, address, name);
        customer.changeStatus(CustomerStatus.REGULAR);
        assertEquals(CustomerStatus.REGULAR, customer.getStatus());

        customer.changeStatus(CustomerStatus.VIP);
        assertEquals(CustomerStatus.VIP, customer.getStatus());
    }

    /**
     * Change status to null fails.
     */
    @Test
    void changeStatusToNullFails() {
        Customer customer = new Customer(vatNumber, address, name);
        assertThrows(IllegalArgumentException.class, () -> customer.changeStatus(null));
    }

    /**
     * Gets representatives returns modifiable set and does not affect internal set.
     */
    @Test
    void getRepresentativesReturnsModifiableSetAndDoesNotAffectInternalSet() {
        Customer customer = new Customer(vatNumber, address, name);
        customer.addRepresentative(repName, repEmail, repPosition);

        Set<CustomerRepresentative> reps = customer.customerRepresentatives();
        assertEquals(1, reps.size(), "The returned set should initially have one representative.");
        assertEquals(1, customer.getRepresentatives().size(), "The internal set should have one representative before copy modification.");

        // Test if the returned set (reps) is modifiable
        try {
            // Add a new representative to the 'reps' set (the copy)
            reps.add(new CustomerRepresentative(customer, RepresentativeName.valueOf("Temp", "User"), RepresentativeEmail.valueOf("temp@example.com"), Position.valueOf("Temp")));

            // Assert that the 'reps' set (the copy) was modified
            assertEquals(2, reps.size(), "The returned (copied) set should now have two representatives.");

            // Assert that the internal set in the 'customer' object was NOT modified
            assertEquals(1, customer.getRepresentatives().size(), "The internal set should NOT have been modified externally and should still have one representative.");

        } catch (UnsupportedOperationException e) {
            // This block would execute if customerRepresentatives() returned an unmodifiable set.
            // Your current implementation returns a modifiable copy, so this catch block should not be reached.
            fail("Expected getRepresentatives to return a modifiable set (a copy), but got UnsupportedOperationException. This indicates customerRepresentatives() might have changed to return an unmodifiable set.", e);
        }
    }


    /**
     * Equals and hash code are consistent.
     */
    @Test
    void equalsAndHashCodeAreConsistent() {
        Customer customer1 = new Customer(vatNumber, address, name);
        // For DomainEntities.areEqual, if identity() is non-null, it's used.
        // vatNumber serves as identity.
        Customer customer2 = new Customer(vatNumber, Address.valueOf("Some other", "address", "000", "Country"), name); // Same VAT, different address
        Customer customer3 = new Customer(VATNumber.valueOf("XX999999999"), address, name); // Different VAT

        assertEquals(customer1, customer2, "Customers with same VAT should be equal by DomainEntities.areEqual via identity.");
        assertEquals(customer1.hashCode(), customer2.hashCode(), "Customers with same VAT should have same hashCode.");

        assertNotEquals(customer1, customer3, "Customers with different VAT should not be equal.");
        // Hashcodes might collide, but for different identities, they are not required to be different,
        // though good practice if hashcode is derived from identity. DomainEntities.hashCode(this) uses identity().
        assertNotEquals(customer1.hashCode(), customer3.hashCode());


        assertEquals(customer1, customer1);
        assertNotEquals(null, customer1);
        assertNotEquals(customer1, new Object());
    }
}