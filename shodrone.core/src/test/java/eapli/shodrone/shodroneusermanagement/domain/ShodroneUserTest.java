package eapli.shodrone.shodroneusermanagement.domain;

import eapli.framework.infrastructure.authz.domain.model.*;
import eapli.shodrone.usermanagement.domain.PhoneNumber;
import eapli.shodrone.usermanagement.domain.ShodronePasswordPolicy;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Shodrone user test.
 */
class ShodroneUserTest {

    private SystemUser systemUser;
    private Username username;
    private PhoneNumber phoneNumber1;
    private PhoneNumber phoneNumber2;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        username = Username.valueOf("testuser");
        // Create a valid SystemUser instance
        Role adminRole = Role.valueOf("ADMIN"); // Example role
        Set<Role> roles = new HashSet<>();
        roles.add(adminRole);
        systemUser = new SystemUserBuilder(new ShodronePasswordPolicy(), new PlainTextEncoder())
                .withUsername(username)
                .withPassword("Password123")
                .withName("Test", "User")
                .withEmail("testuser@example.com")
                .withRoles(roles)
                .build();

        phoneNumber1 = PhoneNumber.valueOf("+351912345678");
        phoneNumber2 = PhoneNumber.valueOf("+351987654321");
    }

    /**
     * Constructor valid parameters should create instance.
     */
    @Test
    void constructor_validParameters_shouldCreateInstance() {
        ShodroneUser shodroneUser = new ShodroneUser(systemUser, phoneNumber1);
        assertNotNull(shodroneUser);
        assertEquals(systemUser, shodroneUser.user());
        assertEquals(username, shodroneUser.identity());
        assertEquals(phoneNumber1, shodroneUser.phoneNumber()); // Added getter to ShodroneUser for this
    }

    /**
     * Constructor null system user should throw illegal argument exception.
     */
    @Test
    void constructor_nullSystemUser_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShodroneUser(null, phoneNumber1));
    }

    /**
     * Constructor null phone number should throw illegal argument exception.
     */
    @Test
    void constructor_nullPhoneNumber_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new ShodroneUser(systemUser, null));
    }

    /**
     * User should return correct system user.
     */
    @Test
    void user_shouldReturnCorrectSystemUser() {
        ShodroneUser shodroneUser = new ShodroneUser(systemUser, phoneNumber1);
        assertEquals(systemUser, shodroneUser.user());
    }

    /**
     * Identity should return correct username.
     */
    @Test
    void identity_shouldReturnCorrectUsername() {
        ShodroneUser shodroneUser = new ShodroneUser(systemUser, phoneNumber1);
        assertEquals(username, shodroneUser.identity());
    }

    /**
     * Phone number should return correct phone number.
     */
    @Test
    void phoneNumber_shouldReturnCorrectPhoneNumber() {
        ShodroneUser shodroneUser = new ShodroneUser(systemUser, phoneNumber1);
        assertEquals(phoneNumber1, shodroneUser.phoneNumber());
    }

    /**
     * Equals same instance should return true.
     */
    @Test
    void equals_sameInstance_shouldReturnTrue() {
        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        assertEquals(user1, user1);
    }

    /**
     * Equals different instances same identity should return true.
     */
    @Test
    void equals_differentInstancesSameIdentity_shouldReturnTrue() {
        // SystemUser equals is based on username, so we need a different SystemUser object
        // but with the same username for this test if ShodroneUser.equals relies on SystemUser.equals directly.
        // However, ShodroneUser.equals is based on DomainEntities.areEqual, which checks identity (username).
        SystemUser systemUserSameUsername = new SystemUserBuilder(new ShodronePasswordPolicy(), new PlainTextEncoder())
                .withUsername(username) // Same username
                .withPassword("OtherPass123")
                .withName("Other", "Name")
                .withEmail("other@example.com")
                .withRoles(ShodroneRoles.ADMIN)
                .build();

        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        // For DomainEntities.areEqual, if identities are the same, objects are equal.
        ShodroneUser user2 = new ShodroneUser(systemUserSameUsername, phoneNumber1);
        assertEquals(user1, user2);
    }

    /**
     * Equals different username should return false.
     */
    @Test
    void equals_differentUsername_shouldReturnFalse() {
        Username otherUsername = Username.valueOf("otheruser");
        SystemUser otherSystemUser = new SystemUserBuilder(new ShodronePasswordPolicy(), new PlainTextEncoder())
                .withUsername(otherUsername)
                .withPassword("Password123")
                .withName("Other", "User")
                .withEmail("other@example.com")
                .withRoles(ShodroneRoles.ADMIN)
                .build();
        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        ShodroneUser user2 = new ShodroneUser(otherSystemUser, phoneNumber1);
        assertNotEquals(user1, user2);
    }

    /**
     * Equals null object should return false.
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        assertNotEquals(null, user1);
    }

    /**
     * Equals different class should return false.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        assertNotEquals("A String", user1);
    }

    /**
     * Hash code same identity should be equal.
     */
    @Test
    void hashCode_sameIdentity_shouldBeEqual() {
        SystemUser systemUserSameUsername = new SystemUserBuilder(new ShodronePasswordPolicy(), new PlainTextEncoder())
                .withUsername(username) // Same username
                .withPassword("OtherPass123")
                .withName("Other", "Name")
                .withEmail("other@example.com")
                .withRoles(ShodroneRoles.ADMIN)
                .build();

        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        ShodroneUser user2 = new ShodroneUser(systemUserSameUsername, phoneNumber1);
        assertEquals(user1.hashCode(), user2.hashCode());
    }

    /**
     * Hash code different identity should likely be different.
     */
    @Test
    void hashCode_differentIdentity_shouldLikelyBeDifferent() {
        Username otherUsername = Username.valueOf("otheruser");
        SystemUser otherSystemUser = new SystemUserBuilder(new ShodronePasswordPolicy(), new PlainTextEncoder())
                .withUsername(otherUsername)
                .withPassword("Password123")
                .withName("Other", "User")
                .withEmail("other@example.com")
                .withRoles(ShodroneRoles.ADMIN)
                .build();
        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        ShodroneUser user2 = new ShodroneUser(otherSystemUser, phoneNumber1);
        assertNotEquals(user1.hashCode(), user2.hashCode());
    }

    /**
     * Same as same instance should return true.
     */
    @Test
    void sameAs_sameInstance_shouldReturnTrue() {
        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        assertTrue(user1.sameAs(user1));
    }

    /**
     * Same as identical values should return true.
     */
    @Test
    void sameAs_identicalValues_shouldReturnTrue() {
        // Need to ensure the SystemUser objects are also considered "same" by ShodroneUser's sameAs logic.
        // ShodroneUser.sameAs checks username and phoneNumber.
        SystemUser systemUserSameUsername = new SystemUserBuilder(new ShodronePasswordPolicy(), new PlainTextEncoder())
                .withUsername(username) // Same username
                .withPassword("OtherPass123") // Different password, should not affect sameAs if only username is used from systemUser
                .withName("Other", "Name")
                .withEmail("other@example.com")
                .withRoles(ShodroneRoles.ADMIN)
                .build();

        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        ShodroneUser user2 = new ShodroneUser(systemUserSameUsername, phoneNumber1);
        assertTrue(user1.sameAs(user2));
    }

    /**
     * Same as different username should return false.
     */
    @Test
    void sameAs_differentUsername_shouldReturnFalse() {
        Username otherUsername = Username.valueOf("otheruser");
        SystemUser otherSystemUser = new SystemUserBuilder(new ShodronePasswordPolicy(), new PlainTextEncoder())
                .withUsername(otherUsername)
                .withPassword("Password123")
                .withName("Other", "User")
                .withEmail("other@example.com")
                .withRoles(ShodroneRoles.ADMIN)
                .build();
        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        ShodroneUser user2 = new ShodroneUser(otherSystemUser, phoneNumber1);
        assertFalse(user1.sameAs(user2));
    }

    /**
     * Same as different phone number should return false.
     */
    @Test
    void sameAs_differentPhoneNumber_shouldReturnFalse() {
        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        ShodroneUser user2 = new ShodroneUser(systemUser, phoneNumber2);
        assertFalse(user1.sameAs(user2));
    }

    /**
     * Same as null object should return false.
     */
    @Test
    void sameAs_nullObject_shouldReturnFalse() {
        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        assertFalse(user1.sameAs(null));
    }

    /**
     * Same as different class should return false.
     */
    @Test
    void sameAs_differentClass_shouldReturnFalse() {
        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        assertFalse(user1.sameAs("A String"));
    }

    /**
     * Compare to should delegate to super.
     */
    @Test
    void compareTo_shouldDelegateToSuper() {
        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        Username otherUsername = Username.valueOf("anotheruser");
        // Test is primarily for coverage, actual comparison logic is in AggregateRoot
        assertTrue(user1.compareTo(otherUsername) != 0); // Exact result depends on string comparison
    }

    /**
     * Has identity correct id should return true.
     */
    @Test
    void hasIdentity_correctId_shouldReturnTrue() {
        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        assertTrue(user1.hasIdentity(username));
    }

    /**
     * Has identity incorrect id should return false.
     */
    @Test
    void hasIdentity_incorrectId_shouldReturnFalse() {
        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        assertFalse(user1.hasIdentity(Username.valueOf("wronguser")));
    }

    /**
     * Has identity null id should return false.
     */
    @Test
    void hasIdentity_nullId_shouldReturnFalse() {
        ShodroneUser user1 = new ShodroneUser(systemUser, phoneNumber1);
        assertFalse(user1.hasIdentity(null));
    }
}
