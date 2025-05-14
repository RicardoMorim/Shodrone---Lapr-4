package eapli.shodrone.shodroneusermanagement.domain;

import eapli.framework.general.domain.model.EmailAddress;
import eapli.shodrone.usermanagement.domain.EmailPolicy;

/**
 * Email policy for internal Shodrone users.
 * Ensures the email address belongs to the "@shodrone.com" domain.
 */
public class ShodroneInternalEmailPolicy implements EmailPolicy {

    private static final String REQUIRED_DOMAIN = "@shodrone.com";

    @Override
    public boolean isSatisfiedBy(EmailAddress email) {
        if (email == null) {
            return false;
        }
        return email.toString().toLowerCase().endsWith(REQUIRED_DOMAIN);
    }
}