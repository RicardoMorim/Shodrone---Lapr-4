package backoffice;

import backoffice.spring.SpringContext;
import eapli.framework.util.Utility;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Utility
public final class Application {
    private static final Logger LOGGER = LogManager.getLogger(Application.class);

    /**
     * Application version.
     */
    public static final String VERSION = "V7 (Using Spring as IoC container)";

    /**
     * Application copyright message.
     */
    public static final String COPYRIGHT = "(C) 2013-2024, ISEP's Professors of EAPLI";

    private Application() {
        // private visibility to ensure singleton & utility
    }

    /**
     * Gets a specific component according to the dependency injection
     * configuration. This method is to be used whenever you don't want/can't use
     * the {@code @Autowired} annotation.
     *
     * @param <T>
     * @param class1
     * @return the component
     */
    public static <T> T getBean(final Class<T> class1) {
        LOGGER.debug("Explicitly loading bean {}", class1.getSimpleName());
        return SpringContext.getBean(class1);
    }
}
