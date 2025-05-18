package eapli.shodrone.shodroneusermanagement.domain;

import eapli.framework.infrastructure.authz.domain.model.NilPasswordPolicy;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.time.util.CurrentTimeCalendars;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The type Signup request test.
 */
class SignupRequestTest {

    private SignupRequest subject;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        subject = new SignupRequestBuilder(new NilPasswordPolicy(), new PlainTextEncoder())
                .withData("user", "pass", "a@b.com", "1234567").withName("Mary", "Smith")
                .createdOn(CurrentTimeCalendars.now()).build();
    }

    /**
     * Ensure newly created signup request is pending.
     */
    @Test
    void ensureNewlyCreatedSignupRequestIsPending() {
        assertTrue(subject.isPending());
    }

    /**
     * Ensure acepted signup request is in proper state.
     */
    @Test
    void ensureAceptedSignupRequestIsInProperState() {
        subject.accept();

        assertTrue(subject.isAccepted());
        assertFalse(subject.isPending());
        assertFalse(subject.isRefused());
    }

    /**
     * Ensure r efused signup request is in proper state.
     */
    @Test
    void ensureREfusedSignupRequestIsInProperState() {
        subject.refuse();

        assertTrue(subject.isRefused());
        assertFalse(subject.isAccepted());
        assertFalse(subject.isPending());
    }
}
