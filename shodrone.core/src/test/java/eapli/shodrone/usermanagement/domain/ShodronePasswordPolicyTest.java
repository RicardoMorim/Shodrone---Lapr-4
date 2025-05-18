package eapli.shodrone.usermanagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Shodrone password policy test.
 */
class ShodronePasswordPolicyTest {

    private final ShodronePasswordPolicy policy = new ShodronePasswordPolicy();

    /**
     * Is satisfied by null password returns false.
     */
    @Test
    void isSatisfiedBy_nullPassword_returnsFalse() {
        assertFalse(policy.isSatisfiedBy(null));
    }

    /**
     * Is satisfied by empty password returns false.
     */
    @Test
    void isSatisfiedBy_emptyPassword_returnsFalse() {
        assertFalse(policy.isSatisfiedBy(""));
    }

    /**
     * Is satisfied by short password returns false.
     */
    @Test
    void isSatisfiedBy_shortPassword_returnsFalse() {
        assertFalse(policy.isSatisfiedBy("Shor1"));
        assertFalse(policy.isSatisfiedBy("Sh1"));
    }

    /**
     * Is satisfied by no digit password returns false.
     */
    @Test
    void isSatisfiedBy_noDigitPassword_returnsFalse() {
        assertFalse(policy.isSatisfiedBy("NoDigitCapital"));
    }

    /**
     * Is satisfied by no capital letter password returns false.
     */
    @Test
    void isSatisfiedBy_noCapitalLetterPassword_returnsFalse() {
        assertFalse(policy.isSatisfiedBy("nocapital123"));
    }

    /**
     * Is satisfied by valid password returns true.
     */
    @Test
    void isSatisfiedBy_validPassword_returnsTrue() {
        assertTrue(policy.isSatisfiedBy("ValidPass1"));
        assertTrue(policy.isSatisfiedBy("AnotherValidP2"));
        assertTrue(policy.isSatisfiedBy("Passw0rdTest")); // Length 12
    }

    /**
     * Is satisfied by valid password length 6 returns true.
     */
    @Test
    void isSatisfiedBy_validPasswordLength6_returnsTrue() {
        assertTrue(policy.isSatisfiedBy("Val1dP")); // Length 6
    }


    /**
     * Strength weak password.
     */
    @Test
    void strength_weakPassword() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.WEAK, policy.strength("weak1")); // Length 5, but policy logic for strength is different
        assertEquals(ShodronePasswordPolicy.PasswordStrength.WEAK, policy.strength("Weak1")); // Length 5
        assertEquals(ShodronePasswordPolicy.PasswordStrength.WEAK, policy.strength("Wk1")); // Length 3
    }

    /**
     * Strength weak password length 6.
     */
    @Test
    void strength_weakPasswordLength6() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.WEAK, policy.strength("WeakP1")); // Length 6
    }

    /**
     * Strength good password.
     */
    @Test
    void strength_goodPassword() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.GOOD, policy.strength("GoodPass1")); // Length 9
        assertEquals(ShodronePasswordPolicy.PasswordStrength.GOOD, policy.strength("AnotherG00d")); // Length 11
    }

    /**
     * Strength excellent password by length.
     */
    @Test
    void strength_excellentPassword_byLength() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.EXCELENT, policy.strength("ExcellentPass123")); // Length 16
    }

    /**
     * Strength excellent password by special char.
     */
    @Test
    void strength_excellentPassword_bySpecialChar() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.EXCELENT, policy.strength("Exc$llent1")); // Length 10 with special char
        assertEquals(ShodronePasswordPolicy.PasswordStrength.EXCELENT, policy.strength("Exc#llent12")); // Length 11 with special char
        assertEquals(ShodronePasswordPolicy.PasswordStrength.EXCELENT, policy.strength("Exc%lent123")); // Length 12 with special char
        assertEquals(ShodronePasswordPolicy.PasswordStrength.EXCELENT, policy.strength("Exc&lent1234")); // Length 13 with special char
        assertEquals(ShodronePasswordPolicy.PasswordStrength.EXCELENT, policy.strength("Exc?lent12345")); // Length 14 with special char
    }

    /**
     * Password strength enum values.
     */
    @Test
    void passwordStrengthEnumValues() {
        assertNotNull(ShodronePasswordPolicy.PasswordStrength.valueOf("WEAK"));
        assertNotNull(ShodronePasswordPolicy.PasswordStrength.valueOf("GOOD"));
        assertNotNull(ShodronePasswordPolicy.PasswordStrength.valueOf("EXCELENT"));
    }
}
