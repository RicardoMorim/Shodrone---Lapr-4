package eapli.shodrone.shodroneusermanagement.domain;

import eapli.framework.infrastructure.authz.domain.model.*;
import eapli.shodrone.usermanagement.domain.PhoneNumber;
import eapli.shodrone.usermanagement.domain.ShodronePasswordPolicy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ShodroneUserBuilderTest {

    private ShodroneUserBuilder builder;
    private SystemUser systemUser;
    private PhoneNumber phoneNumber;
    private String phoneNumberString = "+351912345678";

    @BeforeEach
    void setUp() {
        builder = new ShodroneUserBuilder();

        Username username = Username.valueOf("builderUser");
        Role basicRole = Role.valueOf("USER");
        Set<Role> roles = new HashSet<>();
        roles.add(basicRole);

        systemUser = new SystemUserBuilder(new ShodronePasswordPolicy(), new PlainTextEncoder())
                .withUsername(username)
                .withPassword("ValidPass123")
                .withName("Builder", "Test")
                .withEmail("builder@shodrone.com")
                .withRoles(roles)
                .build();

        phoneNumber = PhoneNumber.valueOf(phoneNumberString);
    }

    @Test
    void build_withAllParametersSet_shouldCreateShodroneUser() {
        builder.withSystemUser(systemUser)
                .withPhoneNumber(phoneNumber);

        ShodroneUser shodroneUser = builder.build();

        assertNotNull(shodroneUser);
        assertEquals(systemUser, shodroneUser.user());
        assertEquals(systemUser.username(), shodroneUser.identity());
        assertEquals(phoneNumber, shodroneUser.phoneNumber());
    }

    @Test
    void build_withPhoneNumberAsString_shouldCreateShodroneUser() {
        builder.withSystemUser(systemUser)
                .withPhoneNumber(phoneNumberString);

        ShodroneUser shodroneUser = builder.build();

        assertNotNull(shodroneUser);
        assertEquals(systemUser, shodroneUser.user());
        assertEquals(phoneNumber, shodroneUser.phoneNumber());
    }

    @Test
    void build_withoutSystemUser_shouldThrowExceptionInConstructor() {
        // The builder itself doesn't validate, but the ShodroneUser constructor does.
        builder.withPhoneNumber(phoneNumber);
        assertThrows(IllegalArgumentException.class, () -> builder.build());
    }

    @Test
    void build_withoutPhoneNumber_shouldThrowExceptionInConstructor() {
        // The builder itself doesn't validate, but the ShodroneUser constructor does.
        builder.withSystemUser(systemUser);
        assertThrows(IllegalArgumentException.class, () -> builder.build());
    }

    @Test
    void build_withNullSystemUserObject_shouldThrowExceptionInConstructor() {
        builder.withSystemUser(null)
                .withPhoneNumber(phoneNumber);
        assertThrows(IllegalArgumentException.class, () -> builder.build());
    }

    @Test
    void build_withNullPhoneNumberObject_shouldThrowExceptionInConstructor() {
        builder.withSystemUser(systemUser)
                .withPhoneNumber((PhoneNumber) null);
        assertThrows(IllegalArgumentException.class, () -> builder.build());
    }

    @Test
    void build_withNullPhoneNumberString_shouldResultInNullPhoneNumberAndThrowInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> builder.withSystemUser(systemUser).withPhoneNumber((String) null));
    }

    @Test
    void build_withEmptyPhoneNumberString_shouldThrowInPhoneNumberValueOf() {
        builder.withSystemUser(systemUser);
        // PhoneNumber.valueOf("") throws IllegalArgumentException from Preconditions.nonEmpty
        assertThrows(IllegalArgumentException.class, () -> builder.withPhoneNumber(""));
    }

    @Test
    void build_withInvalidPhoneNumberString_shouldThrowInPhoneNumberValueOf() {
        builder.withSystemUser(systemUser);
        // PhoneNumber.valueOf("invalid") throws IllegalArgumentException from Preconditions.matches
        assertThrows(IllegalArgumentException.class, () -> builder.withPhoneNumber("invalid"));
    }

    @Test
    void build_multipleTimesWithDifferentConfigs_shouldProduceDifferentInstances() {
        ShodroneUser user1 = builder.withSystemUser(systemUser).withPhoneNumber(phoneNumberString).build();

        Username username2 = Username.valueOf("builderUser2");
        SystemUser systemUser2 = new SystemUserBuilder(new ShodronePasswordPolicy(), new PlainTextEncoder())
                .withUsername(username2).withPassword("Pass456").withName("Another", "User").withEmail("another@shodrone.com").build();
        String phoneNumberString2 = "+351966554433";

        // It's better to use a new builder instance for conceptually different objects,
        // but testing reuse if it happens:
        ShodroneUser user2 = builder.withSystemUser(systemUser2).withPhoneNumber(phoneNumberString2).build();

        assertNotNull(user1);
        assertNotNull(user2);
        assertNotEquals(user1.identity(), user2.identity());
        assertNotEquals(user1.phoneNumber(), user2.phoneNumber());
        assertEquals(systemUser, user1.user()); // user1 should retain its original systemUser
        assertEquals(systemUser2, user2.user());
    }
}
