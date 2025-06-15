package eapli.shodrone.customer.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import lombok.Getter;

import java.util.HashSet;
import java.util.Set;

/**
 * The type Customer.
 */
@Entity
@Getter
public class Customer implements AggregateRoot<VATNumber> {

    @Version
    private Long version;

    @EmbeddedId
    @AttributeOverride(name = "number", column = @Column(name = "vat_number"))
    private VATNumber vatNumber;

    @Embedded
    private Address address;

    @Embedded
    private CustomerName name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CustomerStatus status;

    // CascadeType.ALL and orphanRemoval=true means representatives are managed lifecycle-wise with the customer
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<CustomerRepresentative> representatives = new HashSet<>();

    /**
     * Instantiates a new Customer.
     */
    protected Customer() {
        // for ORM
    }

    /**
     * Instantiates a new Customer.
     *
     * @param vatNumber the vat number
     * @param address   the address
     * @param name      the name
     */
    public Customer(final VATNumber vatNumber, final Address address, final CustomerName name) {
        Preconditions.nonNull(vatNumber, "VAT Number cannot be null");
        Preconditions.nonNull(address, "Address cannot be null");
        this.vatNumber = vatNumber;
        this.address = address;
        this.status = CustomerStatus.CREATED; // Default status
        this.name = name;
    }

    @Override
    public boolean sameAs(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Customer)) {
            return false;
        }
        final Customer that = (Customer) other;

        return this.identity().equals(that.identity());
    }

    /**
     * Customer representatives set.
     *
     * @return the set
     */
    public Set<CustomerRepresentative> customerRepresentatives(){
        return new HashSet<>(representatives);
    }

    @Override
    public VATNumber identity() {
        return this.vatNumber;
    }

    /**
     * Add representative customer representative.
     *
     * @param name     the name
     * @param email    the email
     * @param position the position
     * @return the customer representative
     */
    public CustomerRepresentative addRepresentative(final RepresentativeName name, final RepresentativeEmail email, final Position position) {
        // Add any validation/business rules here if needed
        Preconditions.nonNull(name);
        Preconditions.nonNull(email);
        Preconditions.nonNull(position);

        // Check for duplicates within this customer if necessary
        boolean emailExists = this.representatives.stream().anyMatch(rep -> rep.email().equals(email));
        if (emailExists) {
            throw new IllegalArgumentException("A representative with this email already exists for this customer.");
        }

        final CustomerRepresentative newRep = new CustomerRepresentative(this, name, email, position);
        this.representatives.add(newRep);
        return newRep;
    }

    /**
     * Add representative boolean.
     *
     * @param representative the representative
     * @return the boolean
     */
    public boolean addRepresentative(final CustomerRepresentative representative) {
        Preconditions.nonNull(representative, "Representative cannot be null.");
        // Ensure the representative is meant for this customer
        if (!this.equals(representative.getCustomer())) {
            throw new IllegalArgumentException("Representative must belong to this customer.");
        }
        boolean emailExists = this.representatives.stream()
                .anyMatch(rep -> rep.email().equals(representative.email()) && !rep.equals(representative));
        if (emailExists) {
            throw new IllegalArgumentException("A representative with this email already exists for this customer.");
        }
        return this.representatives.add(representative);
    }


    /**
     * Remove representative boolean.
     *
     * @param representative the representative
     * @return the boolean
     */
    public boolean removeRepresentative(final CustomerRepresentative representative) {
        if (representative == null || !this.equals(representative.getCustomer())) {
            return false;
        }

        boolean wasRemoved = this.representatives.remove(representative);

        if (wasRemoved) {
            representative.removeCustomer();
        }
        return wasRemoved;
    }

    /**
     * Change status.
     *
     * @param newStatus the new status
     */
    public void changeStatus(CustomerStatus newStatus) {
        Preconditions.nonNull(newStatus);
        // Add business logic/validation for status changes if needed
        this.status = newStatus;
    }

    @Override
    public boolean equals(final Object o) {
        return DomainEntities.areEqual(this, o);
    }

    @Override
    public int hashCode() {
        return DomainEntities.hashCode(this);
    }
}