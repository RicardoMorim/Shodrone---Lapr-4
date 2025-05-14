package eapli.shodrone.usermanagement.domain;

import eapli.framework.general.domain.model.EmailAddress;

/**
 * Defines a policy for validating email addresses.
 */
@FunctionalInterface
public interface EmailPolicy {

    /**
     * Checks if the given email address satisfies the policy.
     *
     * @param email The email address to validate.
     * @return true if the email address is valid according to the policy, false otherwise.
     * @throws IllegalArgumentException if the email format itself is invalid before checking policy specifics.
     */
    boolean isSatisfiedBy(EmailAddress email);

    /**
     * Checks if the given email address string satisfies the policy.
     * This default method first validates the basic email format.
     *
     * @param emailString The email address string to validate.
     * @return true if the email address is valid according to the policy, false otherwise.
     * @throws IllegalArgumentException if the email format itself is invalid.
     */
    default boolean isSatisfiedBy(String emailString) {
        EmailAddress email = EmailAddress.valueOf(emailString); // Basic format validation
        return isSatisfiedBy(email);
    }
}