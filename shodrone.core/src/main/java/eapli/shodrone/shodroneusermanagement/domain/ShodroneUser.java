package eapli.shodrone.shodroneusermanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.usermanagement.domain.PhoneNumber;
import jakarta.persistence.*;

/**
 * A Shodrone User.
 * <p>
 * This class represents shodrone users. It follows a DDD approach where User
 * is the root entity of the shodrone User Aggregate and all of its properties
 * are instances of value objects. A shodrone User references a
 * {@link SystemUser SystemUser}
 * <p>
 * This approach may seem a little more complex than just having String or
 * native type attributes but provides for real semantic of the domain and
 * follows the Single Responsibility Pattern
 */
@Entity
public class ShodroneUser implements AggregateRoot<Username> {

    private static final long serialVersionUID = 1L;

    @Version
    private Long version;

    @Id
    private Username username;

    /**
     * cascade = CascadeType.NONE as the systemUser is part of another aggregate
     */
    @MapsId
    @OneToOne(optional = false)
    private SystemUser systemUser;


    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "number", column = @Column(name = "phone_number_value"))
    })
    private PhoneNumber phoneNumber; // The "number" field within PhoneNumber will now map to "phone_number_value" column


    /**
     * Instantiates a new Shodrone user.
     *
     * @param user        the user
     * @param phoneNumber the phone number
     */
    public ShodroneUser(final SystemUser user, final PhoneNumber phoneNumber) {
        Preconditions.noneNull(user, phoneNumber);

        this.systemUser = user;
        this.username = user.username();
        this.phoneNumber = phoneNumber;
    }

    /**
     * Instantiates a new Shodrone user.
     */
    protected ShodroneUser() {
        // for ORM only
    }

    /**
     * Phone number phone number.
     *
     * @return the phone number
     */
    public PhoneNumber phoneNumber() { // Getter for phoneNumber
        return this.phoneNumber;
    }

    /**
     * User system user.
     *
     * @return the system user
     */
    public SystemUser user() {
        return this.systemUser;
    }

    @Override
    public boolean equals(final Object o) {
        return DomainEntities.areEqual(this, o);
    }

    @Override
    public int hashCode() {
        return DomainEntities.hashCode(this);
    }

    @Override
    public boolean sameAs(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShodroneUser)) {
            return false;
        }
        final ShodroneUser that = (ShodroneUser) other;

        return this.username.equals(that.username)
                && this.phoneNumber.equals(that.phoneNumber);
    }


    /**
     * Domain entities are naturally ordered by their identity.
     *
     * @param other
     */
    @Override
    public int compareTo(Username other) {
        return AggregateRoot.super.compareTo(other);
    }

    /**
     * Returns the primary <b>business</b> id of the entity.
     *
     * <p>
     * This method is marked as a getter for Jackson serialization
     *
     * @return the primary <b>business</b> id of the entity
     */
    @Override
    public Username identity() {
        return this.username;
    }
    /**
     * Checks if the object has a certain business identity.
     *
     * @param id the identity to compare
     * @return {@code true} if the object has that identity
     */
    @Override
    public boolean hasIdentity(Username id) {
        return AggregateRoot.super.hasIdentity(id);
    }
}
