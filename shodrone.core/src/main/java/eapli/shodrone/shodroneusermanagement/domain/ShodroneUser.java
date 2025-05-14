package eapli.shodrone.shodroneusermanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.usermanagement.domain.PhoneNumber;
import jakarta.persistence.*;

/**
 * A Cafeteria User.
 * <p>
 * This class represents cafeteria users. It follows a DDD approach where User
 * is the root entity of the Cafeteria User Aggregate and all of its properties
 * are instances of value objects. A Cafeteria User references a
 * {@link SystemUser SystemUser}
 * <p>
 * This approach may seem a little more complex than just having String or
 * native type attributes but provides for real semantic of the domain and
 * follows the Single Responsibility Pattern
 *
 */
@Entity
public class ShodroneUser implements AggregateRoot<MecanographicNumber> {

    private static final long serialVersionUID = 1L;

    @Version
    private Long version;

    @EmbeddedId
    private MecanographicNumber mecanographicNumber; // This will use a column named "number" by default from MecanographicNumber.number

    /**
     * cascade = CascadeType.NONE as the systemUser is part of another aggregate
     */
    @OneToOne(optional = false)
    private SystemUser systemUser;


    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "number", column = @Column(name = "phone_number_value"))
    })
    private PhoneNumber phoneNumber; // The "number" field within PhoneNumber will now map to "phone_number_value" column


    /**
     * @param user
     * @param mecanographicNumber
     */
    public ShodroneUser(final SystemUser user, final MecanographicNumber mecanographicNumber, final PhoneNumber phoneNumber) {
        Preconditions.noneNull(mecanographicNumber, user);

        this.systemUser = user;
        this.mecanographicNumber = mecanographicNumber;
        this.phoneNumber = phoneNumber;
    }

    protected ShodroneUser() {
        // for ORM only
    }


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
        return DomainEntities.areEqual(this, other);
    }

    public MecanographicNumber mecanographicNumber() {
        return identity();
    }

    @Override
    public MecanographicNumber identity() {
        return this.mecanographicNumber;
    }
}
