package eapli.shodrone.customer.domain;

import eapli.framework.general.domain.model.EmailAddress;
import eapli.shodrone.usermanagement.domain.EmailPolicy;

/**
 * Standard email policy that relies on the basic format validation
 * of {@link EmailAddress}.
 * This policy is suitable for emails that can belong to any valid domain.
 */
public class StandardEmailPolicy implements EmailPolicy {

    @Override
    public boolean isSatisfiedBy(EmailAddress email) {
        // EmailAddress.valueOf() in the default isSatisfiedBy(String) method
        // already performs the necessary format validation.
        // If an EmailAddress object is passed, it's assumed to be validly constructed.
        return email != null;
    }

    @Override
    public boolean isSatisfiedBy(String emailString) {
        // This will throw IllegalArgumentException if the format is invalid,
        // which is the desired behavior.
        EmailAddress.valueOf(emailString);
        return true; // If valueOf succeeds, the format is valid.
    }
}