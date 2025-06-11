package eapli.shodrone.app.common.console;


import eapli.framework.infrastructure.pubsub.EventDispatcher;
import eapli.framework.infrastructure.pubsub.PubSubRegistry;
import eapli.framework.infrastructure.pubsub.impl.inprocess.service.InProcessPubSub;
import eapli.shodrone.Application;
import eapli.shodrone.infrastructure.bootstrapers.ShodroneBootstrapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


/**
 * The type Shodrone base application.
 */
@SuppressWarnings("squid:S106")
public abstract class ShodroneBaseApplication {

    /**
     * The constant SEPARATOR_HR.
     */
    protected static final String SEPARATOR_HR = "============================================";
    private static final Logger LOGGER = LogManager.getLogger(ShodroneBaseApplication.class);

    /**
     * Run.
     *
     * @param args the command line arguments
     */
    public void run(final String[] args) {
        configure();

        printHeader();

        try {
            setupEventHandlers();

//            ShodroneBootstrapper bootstrapper = new ShodroneBootstrapper();
//
//            bootstrapData(bootstrapper);

            doMain(args);

            printFooter();
        } catch (final Exception e) {
            System.out.println(
                    "Something unexpected has happened and the application will terminate. Please check the logs.\n");
            LOGGER.error(e);
        } finally {
            clearEventHandlers();
        }

        // exiting the application, closing all threads
        System.exit(0);
    }

    /**
     * Print footer.
     */
    protected void printFooter() {
        System.out.println("\n");
        System.out.println(SEPARATOR_HR);
        System.out.println(appGoodbye());
        System.out.println(SEPARATOR_HR);
    }

    /**
     * Print header.
     */
    protected void printHeader() {
        System.out.println(SEPARATOR_HR);
        System.out.println(appTitle() + " " + Application.VERSION);
        System.out.println(Application.COPYRIGHT);
        System.out.println(SEPARATOR_HR);
    }

    private final void clearEventHandlers() {
        try {
            doClearEventHandlers(PubSubRegistry.dispatcher());

            PubSubRegistry.dispatcher().shutdown();
        } catch (final Exception e) {
            LOGGER.error("Unable to cleanup event handlers", e);
        }
    }

    private final void bootstrapData(ShodroneBootstrapper bootstrapper){
        if (bootstrapper.execute()) {
            LOGGER.info("Bootstrapper data injected successfully");
        } else {
            LOGGER.error("Bootstrapper failed");
        }
    }

    private final void setupEventHandlers() {
        doSetupEventHandlers(PubSubRegistry.dispatcher());
    }

    /**
     * Configure.
     */
    protected void configure() {
        configureAuthz();

        configurePubSub();
    }

    /**
     * Configure pub sub.
     */
    protected void configurePubSub() {
        PubSubRegistry.configure(InProcessPubSub.dispatcher(), InProcessPubSub.publisher());
    }

    /**
     * Configure authz.
     */
    protected abstract void configureAuthz();

    /**
     * Do main.
     *
     * @param args the args
     */
    protected abstract void doMain(final String[] args);

    /**
     * App title string.
     *
     * @return the string
     */
    protected abstract String appTitle();

    /**
     * App goodbye string.
     *
     * @return the string
     */
    protected abstract String appGoodbye();

    /**
     * Do clear event handlers.
     *
     * @param dispatcher the dispatcher
     */
    protected void doClearEventHandlers(final EventDispatcher dispatcher) {
        // nothing to do
    }

    /**
     * Do setup event handlers.
     *
     * @param dispatcher the dispatcher
     */
    protected abstract void doSetupEventHandlers(EventDispatcher dispatcher);
}
