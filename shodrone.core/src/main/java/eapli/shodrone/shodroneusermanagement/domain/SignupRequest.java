package eapli.shodrone.shodroneusermanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.authz.domain.model.Name;
import eapli.framework.infrastructure.authz.domain.model.Password;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.usermanagement.domain.PhoneNumber;
import jakarta.persistence.*;

import java.util.Calendar;

/**
 * A Signup Request. This class represents the Signup Request created right
 * after a person applies for an Cafeteria User account.
 * <p>
 * It follows a DDD approach where all of its properties are instances of value
 * objects. This approach may seem a little more complex than just having String
 * or native type attributes but provides for real semantic of the domain and
 * follows the Single Responsibility Pattern.
 */
@Entity
public class SignupRequest implements AggregateRoot<Username> {

    private static final long serialVersionUID = 1L;

    @Version
    private Long version;

    @EmbeddedId
    private Username username;

    private Password password;

    private Name name;

    private EmailAddress email;

    private PhoneNumber phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ApprovalStatus approvalStatus;

    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private Calendar createdOn;

    /**
     * Instantiates a new Signup request.
     *
     * @param username    the username
     * @param password    the password
     * @param name        the name
     * @param email       the email
     * @param phoneNumber the phone number
     * @param createdOn   the created on
     */
    /* package */ SignupRequest(final Username username,
            final Password password, final Name name,
            final EmailAddress email,
            final PhoneNumber phoneNumber,
            final Calendar createdOn) {
        Preconditions
                .noneNull(username, password, name, email, phoneNumber);

        this.username = username;
        this.password = password;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        // by default
        approvalStatus = ApprovalStatus.PENDING;
        this.createdOn = createdOn;
    }

    /**
     * Instantiates a new Signup request.
     */
    protected SignupRequest() {
        // for ORM only
    }

    /**
     * Accept.
     */
    public void accept() {
        approvalStatus = ApprovalStatus.ACCEPTED;
    }

    /**
     * Refuse.
     */
    public void refuse() {
        approvalStatus = ApprovalStatus.REFUSED;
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
        if (!(other instanceof SignupRequest)) {
            return false;
        }

        final SignupRequest that = (SignupRequest) other;
        if (this == that) {
            return true;
        }

        return username.equals(that.username) && password.equals(that.password)
                && name.equals(that.name) && email.equals(that.email)
                && phoneNumber.equals(that.phoneNumber);
    }

    /**
     * Phone number phone number.
     *
     * @return the phone number
     */
    public PhoneNumber phoneNumber() {
        return phoneNumber;
    }

    @Override
    public Username identity() {
        return username;
    }

    /**
     * Username username.
     *
     * @return the username
     */
    public Username username() {
        return username;
    }

    /**
     * Name name.
     *
     * @return the name
     */
    public Name name() {
        return name;
    }

    /**
     * Is pending boolean.
     *
     * @return the boolean
     */
    public boolean isPending() {
        return approvalStatus == ApprovalStatus.PENDING;
    }

    /**
     * Is accepted boolean.
     *
     * @return the boolean
     */
    public boolean isAccepted() {
        return approvalStatus == ApprovalStatus.ACCEPTED;
    }

    /**
     * Is refused boolean.
     *
     * @return the boolean
     */
    public boolean isRefused() {
        return approvalStatus == ApprovalStatus.REFUSED;
    }

    /**
     * Email email address.
     *
     * @return the email address
     */
    public EmailAddress email() {
        return email;
    }

    /**
     * Password password.
     *
     * @return the password
     */
    public Password password() {
        return password;
    }
}
