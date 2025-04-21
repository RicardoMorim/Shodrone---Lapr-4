package usermanagement.domain.model;

import java.io.Serializable;
import java.util.Calendar;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

import org.apache.commons.lang3.builder.EqualsBuilder;

import eapli.framework.domain.model.DomainEntities;
import eapli.framework.domain.model.DomainEntity;


@Entity
public class UserCard implements DomainEntity<Long>, Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue // (strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private final Calendar createdOn;

    public UserCard() {
        createdOn = Calendar.getInstance();
    }

    @Override
    public Long identity() {
        return id;
    }

    @Override
    public boolean sameAs(final Object other) {
        if (!(other instanceof UserCard)) {
            return false;
        }
        final UserCard that = (UserCard) other;
        return new EqualsBuilder().append(id, that.id).append(createdOn, that.createdOn).isEquals();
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
