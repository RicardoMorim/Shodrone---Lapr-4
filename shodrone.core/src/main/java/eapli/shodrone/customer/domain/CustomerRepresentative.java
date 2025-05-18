package eapli.shodrone.customer.domain;

import eapli.framework.domain.model.DomainEntities;
import eapli.framework.domain.model.DomainEntity;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import lombok.Getter;

import java.util.Objects;

@Entity
@Getter
public class CustomerRepresentative implements DomainEntity<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Version
    private Long version;

    @Embedded
    private RepresentativeName name;

    @Embedded
    private RepresentativeEmail email;

    @Embedded
    private Position position;

    @ManyToOne(optional = false) // A representative must belong to a customer
    private Customer customer;


    protected CustomerRepresentative() {
        // for ORM
    }

    public CustomerRepresentative(final Customer customer, final RepresentativeName name, final RepresentativeEmail email, final Position position) {
        Preconditions.noneNull(customer, name, email, position);

        this.customer = customer;
        this.name = name;
        this.email = email;
        this.position = position;
    }

    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof CustomerRepresentative)) {
            return false;
        }

        final CustomerRepresentative that = (CustomerRepresentative) other;
        if (this == that) {
            return true;
        }

        return this.customer.equals(that.customer) && this.email.equals(that.email);
    }

    public void removeCustomer(){
        this.customer = null;
    }

    public RepresentativeEmail email(){
        return this.email;
    }

    @Override
    public Long identity() {
        return this.id;
    }

    @Override
    public boolean equals(final Object o) {
        return DomainEntities.areEqual(this, o);
    }

    @Override
    public int hashCode() {
        // If ID is available, use its hash code (consistent with persisted entities)
        if (id != null) {
            return id.hashCode();
        }
        return Objects.hash(customer, email);
    }
}