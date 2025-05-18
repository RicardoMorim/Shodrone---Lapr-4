package eapli.shodrone.customer.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.general.domain.model.EmailAddress;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

/**
 * The type Representative email.
 */
@Embeddable
@EqualsAndHashCode
public class RepresentativeEmail implements ValueObject {
    private static final long serialVersionUID = 1L;

    private EmailAddress email;

    /**
     * Instantiates a new Representative email.
     *
     * @param email the email
     */
    protected RepresentativeEmail(final EmailAddress email) {
        this.email = email;
    }

    /**
     * Instantiates a new Representative email.
     */
    protected RepresentativeEmail() {
        // for ORM
    }

    /**
     * Value of representative email.
     *
     * @param emailAddress the email address
     * @return the representative email
     */
    public static RepresentativeEmail valueOf(final String emailAddress) {
        return new RepresentativeEmail(EmailAddress.valueOf(emailAddress));
    }

    /**
     * Value of representative email.
     *
     * @param emailAddress the email address
     * @return the representative email
     */
    public static RepresentativeEmail valueOf(final EmailAddress emailAddress) {
        return new RepresentativeEmail(emailAddress);
    }

    /**
     * Email address email address.
     *
     * @return the email address
     */
    public EmailAddress emailAddress() {
        return this.email;
    }

    @Override
    public String toString() {
        return this.email.toString();
    }
}