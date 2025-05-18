package eapli.shodrone.infrastructure.bootstrapers;

import eapli.framework.time.util.Calendars;

import java.util.Calendar;

/**
 * The type Test data constants.
 */
public final class TestDataConstants {

    /**
     * The constant USER_TEST1.
     */
// Usernames
    public static final String USER_TEST1 = "user1";
    /**
     * The constant USER_TEST2.
     */
    public static final String USER_TEST2 = "isep959";
    /**
     * The constant POWERUSER_USERNAME.
     */
    public static final String POWERUSER_USERNAME = "poweruser";
    /**
     * The constant ADMIN_USERNAME.
     */
    public static final String ADMIN_USERNAME = "admin";


    /**
     * The constant ADMIN_EMAIL.
     */
    public static final String ADMIN_EMAIL = "jane.admin@shodrone.com";
    /**
     * The constant POWERUSER_EMAIL.
     */
    public static final String POWERUSER_EMAIL = "joe.power@shodrone.com";


    /**
     * The constant PASSWORD1.
     */
// Passwords
    @SuppressWarnings("squid:S2068")
    public static final String PASSWORD1 = "Password1";

    /**
     * The constant POWERUSER_PWD.
     */
    @SuppressWarnings("squid:S2068")
    public static final String POWERUSER_PWD = "PowerPassword1";

    /**
     * The constant ADMIN_PHONE.
     */
// Phone Numbers
    public static final String ADMIN_PHONE = "+351912345678";
    /**
     * The constant POWERUSER_PHONE.
     */
    public static final String POWERUSER_PHONE = "912345678";
    /**
     * The constant DEFAULT_PHONE.
     */
    public static final String DEFAULT_PHONE = "+351912345321"; // A generic default


    /**
     * The constant DATE_TO_BOOK.
     */
// this needs to be a date in the future
    @SuppressWarnings("squid:S2885")
    public static final Calendar DATE_TO_BOOK = Calendars.of(2080, 3, 31);

    private TestDataConstants() {
        // ensure utility
    }
}