package eapli.shodrone.customer.domain;

import eapli.framework.general.domain.model.EmailAddress;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Standard email policy test.
 */
class StandardEmailPolicyTest {

    private StandardEmailPolicy policy;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        policy = new StandardEmailPolicy();
    }

    /**
     * Is satisfied by email address with valid email.
     */
    @Test
    void isSatisfiedByEmailAddressWithValidEmail() {
        EmailAddress validEmail = EmailAddress.valueOf("test@example.com");
        assertTrue(policy.isSatisfiedBy(validEmail));
    }

    /**
     * Is satisfied by email address with null email.
     */
    @Test
    void isSatisfiedByEmailAddressWithNullEmail() {
        // The policy returns email != null
        assertFalse(policy.isSatisfiedBy((EmailAddress) null));
    }

    /**
     * Is satisfied by string with valid email.
     */
    @Test
    void isSatisfiedByStringWithValidEmail() {
        assertTrue(policy.isSatisfiedBy("test@example.com"));
    }

    /**
     * Is satisfied by string with invalid email throws exception.
     */
    @Test
    void isSatisfiedByStringWithInvalidEmailThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> policy.isSatisfiedBy("invalid-email"));
    }

    /**
     * Is satisfied by string with empty email throws exception.
     */
    @Test
    void isSatisfiedByStringWithEmptyEmailThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> policy.isSatisfiedBy(""));
    }

    /**
     * Is satisfied by string with null email throws exception.
     */
    @Test
    void isSatisfiedByStringWithNullEmailThrowsException() {
        // EmailAddress.valueOf() will throw for null
        assertThrows(IllegalArgumentException.class, () -> policy.isSatisfiedBy((String)null));
    }
}