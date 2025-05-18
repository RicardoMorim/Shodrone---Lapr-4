package eapli.shodrone.usermanagement.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShodronePasswordPolicyTest {

    private final ShodronePasswordPolicy policy = new ShodronePasswordPolicy();

    @Test
    void isSatisfiedBy_nullPassword_returnsFalse() {
        assertFalse(policy.isSatisfiedBy(null));
    }

    @Test
    void isSatisfiedBy_emptyPassword_returnsFalse() {
        assertFalse(policy.isSatisfiedBy(""));
    }

    @Test
    void isSatisfiedBy_shortPassword_returnsFalse() {
        assertFalse(policy.isSatisfiedBy("Shor1"));
        assertFalse(policy.isSatisfiedBy("Sh1"));
    }

    @Test
    void isSatisfiedBy_noDigitPassword_returnsFalse() {
        assertFalse(policy.isSatisfiedBy("NoDigitCapital"));
    }

    @Test
    void isSatisfiedBy_noCapitalLetterPassword_returnsFalse() {
        assertFalse(policy.isSatisfiedBy("nocapital123"));
    }

    @Test
    void isSatisfiedBy_validPassword_returnsTrue() {
        assertTrue(policy.isSatisfiedBy("ValidPass1"));
        assertTrue(policy.isSatisfiedBy("AnotherValidP2"));
        assertTrue(policy.isSatisfiedBy("Passw0rdTest")); // Length 12
    }
    
    @Test
    void isSatisfiedBy_validPasswordLength6_returnsTrue() {
        assertTrue(policy.isSatisfiedBy("Val1dP")); // Length 6
    }


    @Test
    void strength_weakPassword() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.WEAK, policy.strength("weak1")); // Length 5, but policy logic for strength is different
        assertEquals(ShodronePasswordPolicy.PasswordStrength.WEAK, policy.strength("Weak1")); // Length 5
        assertEquals(ShodronePasswordPolicy.PasswordStrength.WEAK, policy.strength("Wk1")); // Length 3
    }
    
    @Test
    void strength_weakPasswordLength6() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.WEAK, policy.strength("WeakP1")); // Length 6
    }

    @Test
    void strength_goodPassword() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.GOOD, policy.strength("GoodPass1")); // Length 9
        assertEquals(ShodronePasswordPolicy.PasswordStrength.GOOD, policy.strength("AnotherG00d")); // Length 11
    }

    @Test
    void strength_excellentPassword_byLength() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.EXCELENT, policy.strength("ExcellentPass123")); // Length 16
    }

    @Test
    void strength_excellentPassword_bySpecialChar() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.EXCELENT, policy.strength("Exc$llent1")); // Length 10 with special char
        assertEquals(ShodronePasswordPolicy.PasswordStrength.EXCELENT, policy.strength("Exc#llent12")); // Length 11 with special char
        assertEquals(ShodronePasswordPolicy.PasswordStrength.EXCELENT, policy.strength("Exc%lent123")); // Length 12 with special char
        assertEquals(ShodronePasswordPolicy.PasswordStrength.EXCELENT, policy.strength("Exc&lent1234")); // Length 13 with special char
        assertEquals(ShodronePasswordPolicy.PasswordStrength.EXCELENT, policy.strength("Exc?lent12345")); // Length 14 with special char
    }

    @Test
    void passwordStrengthEnumValues() {
        assertNotNull(ShodronePasswordPolicy.PasswordStrength.valueOf("WEAK"));
        assertNotNull(ShodronePasswordPolicy.PasswordStrength.valueOf("GOOD"));
        assertNotNull(ShodronePasswordPolicy.PasswordStrength.valueOf("EXCELENT"));
    }
}
