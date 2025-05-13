package eapli.shodrone.customer.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.general.domain.model.EmailAddress; // Reusing framework's EmailAddress
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

@Embeddable
@EqualsAndHashCode
public class RepresentativeEmail implements ValueObject {
    private static final long serialVersionUID = 1L;

    private EmailAddress email;

    protected RepresentativeEmail(final EmailAddress email) {
        this.email = email;
    }

    protected RepresentativeEmail() {
        // for ORM
    }

    public static RepresentativeEmail valueOf(final String emailAddress) {
        return new RepresentativeEmail(EmailAddress.valueOf(emailAddress));
    }

    public static RepresentativeEmail valueOf(final EmailAddress emailAddress) {
        return new RepresentativeEmail(emailAddress);
    }

    public EmailAddress emailAddress() {
        return this.email;
    }

    @Override
    public String toString() {
        return this.email.toString();
    }
}