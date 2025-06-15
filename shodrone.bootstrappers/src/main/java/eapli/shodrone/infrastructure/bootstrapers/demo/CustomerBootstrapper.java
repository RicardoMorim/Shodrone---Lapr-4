package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.shodrone.customer.application.RegisterCustomerController;
import eapli.shodrone.customer.application.RegisterCustomerControllerFactory;
import eapli.shodrone.customer.application.RegisterCustomerControllerTxImpl;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * The type Customer bootstrapper.
 */
public class CustomerBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(CustomerBootstrapper.class);

    private final RegisterCustomerController controller = new RegisterCustomerControllerTxImpl();

    @Override
    public boolean execute() {
        // Add sample customer registrations
        registerCustomer("ricardo", "PT500111222", "Rua das Flores 123", "Porto", "4000-123", "Portugal",
                "Ana", "Silva", "ana.silva@customer1.com", "Main Contact",
                "anarep", "AnaPass1");

        registerCustomer("xavier", "ES999888777", "Calle Sol 45", "Madrid", "28001", "Spain",
                "Carlos", "Gomez", "carlos.gomez@customer2.es", "Purchasing Manager",
                "carlosrep", "CarlosPass2");

        // Add more demo customers as needed
        return true;
    }

    private void registerCustomer(String name, String vat, String street, String city, String zipCode, String country,
                                  String repFName, String repLName, String repEmail, String repPos,
                                  String repUser, String repPwd) {
        try {
            // Call the controller method created earlier
            controller.registerCustomerAndRepresentative(name, vat, street, city, zipCode, country,
                    repFName, repLName, repEmail, repPos, repUser, repPwd);
            LOGGER.debug("»»» Registered Customer with VAT: {}", vat);
        } catch (final IntegrityViolationException | ConcurrencyException | IllegalStateException e) {
            // Assuming it's okay to ignore if already exists during bootstrap
            LOGGER.warn("Assuming Customer with VAT {} or Representative User {} already exists (activate trace log for details)", vat, repUser);
            LOGGER.trace("Assuming existing record", e);
        } catch (final IllegalArgumentException e) {
            // Log validation errors during bootstrap if they occur
            LOGGER.error("Error bootstrapping customer {}: {}", vat, e.getMessage());
        }
    }
}