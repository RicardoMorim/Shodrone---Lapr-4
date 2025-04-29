package eapli.shodrone;

import eapli.framework.util.Utility;

@Utility
public class Application {

    public static final String VERSION = "v1";
    public static final String COPYRIGHT = "(C) 2025 Group 2 LAPR4 ISEP";

    private static final AppSettings SETTINGS = new AppSettings();

    public static AppSettings settings() {
        return SETTINGS;
    }

    private Application() {
        // private visibility to ensure singleton & utility
    }
}
