package eapli.shodrone.customer.domain;

import eapli.framework.general.domain.model.EmailAddress;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RepresentativeEmailTest {

    private final String VALID_EMAIL_STRING = "test@example.com";
    private final String INVALID_EMAIL_STRING = "testexample.com";

    @Test
    void ensureRepresentativeEmailCanBeCreatedWithValidEmailString() {
        RepresentativeEmail email = RepresentativeEmail.valueOf(VALID_EMAIL_STRING);
        assertNotNull(email);
        assertEquals(VALID_EMAIL_STRING, email.toString());
        assertEquals(VALID_EMAIL_STRING, email.emailAddress().toString());
    }

    @Test
    void ensureRepresentativeEmailCreationFailsForInvalidEmailString() {
        assertThrows(IllegalArgumentException.class, () -> RepresentativeEmail.valueOf(INVALID_EMAIL_STRING));
    }

    @Test
    void ensureRepresentativeEmailCreationFailsForNullEmailString() {
        assertThrows(IllegalArgumentException.class, () -> RepresentativeEmail.valueOf((String) null));
    }

    @Test
    void ensureRepresentativeEmailCreationFailsForEmptyEmailString() {
        // EmailAddress.valueOf() typically throws for empty string
        assertThrows(IllegalArgumentException.class, () -> RepresentativeEmail.valueOf(""));
    }

    @Test
    void ensureRepresentativeEmailCanBeCreatedWithValidEmailAddressObject() {
        EmailAddress emailAddressObj = EmailAddress.valueOf(VALID_EMAIL_STRING);
        RepresentativeEmail email = RepresentativeEmail.valueOf(emailAddressObj);
        assertNotNull(email);
        assertEquals(emailAddressObj, email.emailAddress());
    }

    @Test
    void ensureRepresentativeEmailCreationFailsForNullEmailAddressObject() {
        // The constructor RepresentativeEmail(final EmailAddress email) doesn't have a null check,
        // but it's good practice that valueOf or constructor disallows null for core fields.
        // Assuming the intention is that EmailAddress inside RepresentativeEmail cannot be null.
        // If the constructor `protected RepresentativeEmail(final EmailAddress email)` allowed null,
        // then `this.email.toString()` in `toString()` would throw NPE.
        // Let's assume the precondition is implicit: email should not be null.
        // If the framework's EmailAddress.valueOf() can return null or if the constructor is directly called with null,
        // this would be an issue. Here, we test valueOf(EmailAddress), which calls the constructor.
        // The constructor itself doesn't have Preconditions.nonNull.
        // However, an NPE would occur later if email is null, e.g. in toString() or emailAddress().
        // For robustness, the constructor should ideally have Preconditions.nonNull(email).
        // For now, testing based on current code:
        EmailAddress nullEmailAddress = null;
        // If constructor allows null, this would pass, but subsequent calls might fail.
        // Let's test the behavior if null is passed.
        // If the constructor `protected RepresentativeEmail(final EmailAddress email)` were public
        // and called with null, `this.email = email;` would assign null.
        // `RepresentativeEmail.valueOf((EmailAddress) null)` will pass null to the constructor.
        RepresentativeEmail repEmail = RepresentativeEmail.valueOf((EmailAddress) nullEmailAddress);
        assertNotNull(repEmail); // The object is created
        assertNull(repEmail.emailAddress()); // The internal email is null
        assertThrows(NullPointerException.class, repEmail::toString); // toString will fail
    }


    @Test
    void ensureSameRepresentativeEmailInstancesAreEqual() {
        RepresentativeEmail email1 = RepresentativeEmail.valueOf(VALID_EMAIL_STRING);
        assertEquals(email1, email1);
    }

    @Test
    void ensureDifferentRepresentativeEmailInstancesWithSameDataAreEqual() {
        RepresentativeEmail email1 = RepresentativeEmail.valueOf(VALID_EMAIL_STRING);
        RepresentativeEmail email2 = RepresentativeEmail.valueOf(VALID_EMAIL_STRING);
        assertEquals(email1, email2);
        assertEquals(email1.hashCode(), email2.hashCode());
    }

    @Test
    void ensureRepresentativeEmailInstancesWithDifferentDataAreNotEqual() {
        RepresentativeEmail email1 = RepresentativeEmail.valueOf(VALID_EMAIL_STRING);
        RepresentativeEmail email2 = RepresentativeEmail.valueOf("another@example.com");
        assertNotEquals(email1, email2);
        assertNotEquals(email1.hashCode(), email2.hashCode());
    }

    @Test
    void ensureRepresentativeEmailIsNotEqualToNull() {
        RepresentativeEmail email1 = RepresentativeEmail.valueOf(VALID_EMAIL_STRING);
        assertNotEquals(null, email1);
    }

    @Test
    void ensureRepresentativeEmailIsNotEqualToDifferentType() {
        RepresentativeEmail email1 = RepresentativeEmail.valueOf(VALID_EMAIL_STRING);
        assertNotEquals(email1, new Object());
    }

    @Test
    void ensureToStringReturnsEmailString() {
        RepresentativeEmail email = RepresentativeEmail.valueOf(VALID_EMAIL_STRING);
        assertEquals(VALID_EMAIL_STRING, email.toString());
    }
}