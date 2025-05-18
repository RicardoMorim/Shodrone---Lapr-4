package eapli.shodrone.customer.domain;

import eapli.framework.general.domain.model.EmailAddress;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StandardEmailPolicyTest {

    private StandardEmailPolicy policy;

    @BeforeEach
    void setUp() {
        policy = new StandardEmailPolicy();
    }

    @Test
    void isSatisfiedByEmailAddressWithValidEmail() {
        EmailAddress validEmail = EmailAddress.valueOf("test@example.com");
        assertTrue(policy.isSatisfiedBy(validEmail));
    }

    @Test
    void isSatisfiedByEmailAddressWithNullEmail() {
        // The policy returns email != null
        assertFalse(policy.isSatisfiedBy((EmailAddress) null));
    }

    @Test
    void isSatisfiedByStringWithValidEmail() {
        assertTrue(policy.isSatisfiedBy("test@example.com"));
    }

    @Test
    void isSatisfiedByStringWithInvalidEmailThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> policy.isSatisfiedBy("invalid-email"));
    }

    @Test
    void isSatisfiedByStringWithEmptyEmailThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> policy.isSatisfiedBy(""));
    }

    @Test
    void isSatisfiedByStringWithNullEmailThrowsException() {
        // EmailAddress.valueOf() will throw for null
        assertThrows(IllegalArgumentException.class, () -> policy.isSatisfiedBy((String)null));
    }
}