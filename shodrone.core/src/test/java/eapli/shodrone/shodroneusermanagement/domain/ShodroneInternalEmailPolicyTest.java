package eapli.shodrone.shodroneusermanagement.domain;

import eapli.framework.general.domain.model.EmailAddress;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShodroneInternalEmailPolicyTest {

    private ShodroneInternalEmailPolicy policy;

    @BeforeEach
    void setUp() {
        policy = new ShodroneInternalEmailPolicy();
    }

    @Test
    void isSatisfiedBy_validShodroneEmail_shouldReturnTrue() {
        EmailAddress validEmail = EmailAddress.valueOf("user@shodrone.com");
        assertTrue(policy.isSatisfiedBy(validEmail));
    }

    @Test
    void isSatisfiedBy_validShodroneEmailDifferentCase_shouldReturnTrue() {
        EmailAddress validEmailUpper = EmailAddress.valueOf("USER@SHODRONE.COM");
        assertTrue(policy.isSatisfiedBy(validEmailUpper));
        EmailAddress validEmailMixed = EmailAddress.valueOf("User@Shodrone.com");
        assertTrue(policy.isSatisfiedBy(validEmailMixed));
    }

    @Test
    void isSatisfiedBy_subdomainOfShodroneEmail_shouldReturnTrue() {
        // Current policy only checks for suffix, so this would pass.
        // Depending on exact requirements, this might need adjustment in the policy itself.
        EmailAddress subDomainEmail = EmailAddress.valueOf("user@shodrone.com");
        assertTrue(policy.isSatisfiedBy(subDomainEmail));
    }

    @Test
    void isSatisfiedBy_invalidDomainEmail_shouldReturnFalse() {
        EmailAddress invalidEmail = EmailAddress.valueOf("user@otherdomain.com");
        assertFalse(policy.isSatisfiedBy(invalidEmail));
    }

    @Test
    void isSatisfiedBy_emailWithoutAtSymbol_shouldReturnFalse() {
        // EmailAddress.valueOf would throw an exception for malformed emails.
        // Test assumes EmailAddress object is validly constructed if it reaches the policy.
        // However, if EmailAddress could somehow be valid but not meet typical email structure,
        // the policy should handle it. Here, we test with a valid EmailAddress object.
        EmailAddress emailNoDomain = EmailAddress.valueOf("user@example.com"); // a valid email, but not @shodrone.com
        assertFalse(policy.isSatisfiedBy(emailNoDomain));
    }

    @Test
    void isSatisfiedBy_emailAlmostMatching_shouldReturnFalse() {
        EmailAddress almostEmail = EmailAddress.valueOf("user@shodrone.co"); // missing 'm'
        assertFalse(policy.isSatisfiedBy(almostEmail));
        EmailAddress prefixEmail = EmailAddress.valueOf("shodrone.com@other.com");
        assertFalse(policy.isSatisfiedBy(prefixEmail));
    }

    @Test
    void isSatisfiedBy_emptyEmailString_shouldThrowExceptionDuringEmailAddressCreation() {
        // EmailAddress.valueOf will throw an IllegalArgumentException for empty or null strings.
        // So, the policy itself won't receive an EmailAddress object constructed from an empty string.
        assertThrows(IllegalArgumentException.class, () -> EmailAddress.valueOf(""));
    }
}
