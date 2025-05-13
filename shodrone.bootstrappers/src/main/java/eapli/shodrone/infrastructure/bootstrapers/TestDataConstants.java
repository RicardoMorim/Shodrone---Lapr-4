package eapli.shodrone.infrastructure.bootstrapers;

import eapli.framework.time.util.Calendars;

import java.util.Calendar;

public final class TestDataConstants {

    // Usernames
    public static final String USER_TEST1 = "user1";
    public static final String USER_TEST2 = "isep959";
    public static final String ADMIN_USERNAME = "admin";
    public static final String POWERUSER_USERNAME = "poweruser";

    // Passwords
    @SuppressWarnings("squid:S2068")
    public static final String PASSWORD1 = "Password1";
    @SuppressWarnings("squid:S2068")
    public static final String ADMIN_PWD = "AdminPassword1"; 
    @SuppressWarnings("squid:S2068")
    public static final String POWERUSER_PWD = "PowerPassword1"; 


    // this needs to be a date in the future
    @SuppressWarnings("squid:S2885")
    public static final Calendar DATE_TO_BOOK = Calendars.of(2080, 3, 31);

    private TestDataConstants() {
        // ensure utility
    }
}