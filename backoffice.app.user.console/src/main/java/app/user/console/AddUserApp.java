package app.user.console;


import backoffice.app.components.base.console.BackofficeBaseApp;
import eapli.framework.infrastructure.pubsub.EventDispatcher;
import org.apache.commons.lang3.NotImplementedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"backoffice.spring"})
@SuppressWarnings("squid:S106")
public class AddUserApp extends BackofficeBaseApp {

    @Autowired
    FrontMenu frontMenu;

    public static void main(String[] args) {
        SpringApplication.run(AddUserApp.class, args);
    }

    @Override
    public String appTitle() {
        return "Add User";
    }

    @Override
    public String appGoodbye() {
        return "Goodbye!";
    }

    @Override
    protected void doMain(final String[] args) {
        boolean wantsToExit;
        do {
            wantsToExit = frontMenu.show();
        } while (!wantsToExit);
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void doSetupEventHandlers(final EventDispatcher dispatcher) {
        // TODO: Implement event handlers
        throw new NotImplementedException("Not implemented yet");
    }
}
