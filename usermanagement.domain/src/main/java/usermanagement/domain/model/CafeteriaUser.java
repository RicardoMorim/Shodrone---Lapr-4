package usermanagement.domain.model;

import java.io.Serializable;

import jakarta.persistence.CascadeType;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Version;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.validations.Preconditions;


@Entity
public class CafeteriaUser implements AggregateRoot<MecanographicNumber>, Serializable {
    private static final long serialVersionUID = 1L;

    @Version
    private Long version;

    @EmbeddedId
    private MecanographicNumber mecanographicNumber;

    @OneToOne(optional = false)
    private SystemUser systemUser;

    @OneToOne(cascade = CascadeType.ALL, optional = false)
    private UserCard userCard;

    /**
     *
     * @param user

     * @param mecanographicNumber
     */
    public CafeteriaUser(final SystemUser user,
            final MecanographicNumber mecanographicNumber) {
        Preconditions.noneNull(mecanographicNumber, user);

        systemUser = user;
        this.mecanographicNumber = mecanographicNumber;
        userCard = new UserCard();
    }

    protected CafeteriaUser() {
        // for ORM only
    }

    public SystemUser user() {
        return systemUser;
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
        if (!(other instanceof CafeteriaUser)) {
            return false;
        }

        final CafeteriaUser that = (CafeteriaUser) other;
        if (this == that) {
            return true;
        }
        return mecanographicNumber.equals(that.mecanographicNumber) && systemUser.sameAs(that.systemUser);
    }

    public MecanographicNumber mecanographicNumber() {
        return identity();
    }

    @Override
    public MecanographicNumber identity() {
        return mecanographicNumber;
    }

    public UserCard card() {
        return userCard;
    }
}
