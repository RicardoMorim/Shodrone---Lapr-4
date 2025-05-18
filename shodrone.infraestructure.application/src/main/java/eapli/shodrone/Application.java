package eapli.shodrone;

import eapli.framework.util.Utility;

/**
 * The type Application.
 */
@Utility
public class Application {

    /**
     * The constant VERSION.
     */
    public static final String VERSION = "v1";
    /**
     * The constant COPYRIGHT.
     */
    public static final String COPYRIGHT = "(C) 2025 Group 2 LAPR4 ISEP";

    private static final AppSettings SETTINGS = new AppSettings();

    /**
     * Sets .
     *
     * @return the
     */
    public static AppSettings settings() {
        return SETTINGS;
    }

    private Application() {
        // private visibility to ensure singleton & utility
    }
}
