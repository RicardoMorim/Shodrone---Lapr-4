package eapli.shodrone.app.common.console.presentation.customer;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.Application;
import eapli.shodrone.customer.application.RegisterCustomerController;
import eapli.shodrone.customer.application.RegisterCustomerControllerFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * The type Register customer ui.
 */
public class RegisterCustomerUI extends AbstractUI {
    private static final Logger LOGGER = LogManager.getLogger(RegisterCustomerUI.class);
    // Get controller instance via the factory
    private final RegisterCustomerController theController = RegisterCustomerControllerFactory.build();

    @Override
    protected boolean doShow() {
        System.out.println("== Customer Details ==");
        final String name = Console.readLine("Name:");
        final String vat = Console.readLine("VAT Number:");
        final String street = Console.readLine("Street:");
        final String city = Console.readLine("City:");
        final String zipCode = Console.readLine("Zip Code:");
        final String country = Console.readLine("Country:");

        boolean automated = Console.readBoolean("Do you want to generate the customer representative user account automatically? (Y/N):");

        if (automated) {
            System.out.println("The customer representative user account will be generated automatically.");
            // Call the controller method (works for both implementations)
            try {
                this.theController.registerCustomerAndRepresentative(name, vat, street, city, zipCode, country);
                System.out.println("\nCustomer registration initiated successfully!");
                if (!Application.settings().useEventfulControllers()) {
                    System.out.println("Representative user account created.");
                } else {
                    System.out.println("Representative user account creation triggered via event.");
                }
                return false; // Indicate UI should not repeat immediately
            } catch (final IllegalArgumentException e) {
                System.out.println("\nError: Invalid data provided. " + e.getMessage());
                LOGGER.warn("Validation error during customer registration.", e);
                return false;
            }
        }

        // If not automated, ask for representative details
        System.out.println("\n== Customer Representative Details ==");
        final String repFirstName = Console.readLine("First Name:");
        final String repLastName = Console.readLine("Last Name:");
        final String repEmail = Console.readLine("E-Mail:");
        final String repPosition = Console.readLine("Position:");

        System.out.println("\n== Representative System Account ==");
        final String repUsername = Console.readLine("Username:");
        // IMPORTANT: Consider secure password input (e.g., Console.readPassword)
        final String repPassword = Console.readLine("Password:");

        try {
            // Call the controller method (works for both implementations)
            this.theController.registerCustomerAndRepresentative(
                    name, vat, street, city, zipCode, country,
                    repFirstName, repLastName, repEmail, repPosition,
                    repUsername, repPassword);

            // Success message might need slight adjustment depending on event timing
            System.out.println("\nCustomer registration initiated successfully!");
            if (!Application.settings().useEventfulControllers()) {
                System.out.println("Representative user account created.");
            } else {
                System.out.println("Representative user account creation triggered via event.");
            }

        } catch (final IllegalArgumentException e) {
            System.out.println("\nError: Invalid data provided. " + e.getMessage());
            LOGGER.warn("Validation error during customer registration.", e);
        } catch (final IntegrityViolationException e) {
            // This error is more likely in Transactional mode
            System.out.println("\nError: A customer with VAT '" + vat + "' or a user with username '" + repUsername + "' might already exist.");
            LOGGER.warn("Data integrity violation during customer registration.", e);
        } catch (final ConcurrencyException e) {
            System.out.println("\nError: The data was modified by another user. Please try again.");
            LOGGER.warn("Concurrency issue during customer registration.", e);
        } catch (final IllegalStateException e) {
            System.out.println("\nError: " + e.getMessage());
            LOGGER.error("State error during customer registration.", e);
        } catch (final Exception e) {
            System.out.println("\nAn unexpected error occurred during registration.");
            LOGGER.error("Generic error during customer registration.", e);
        }

        return false; // Indicate UI should not repeat immediately
    }

    @Override
    public String headline() {
        return "Register New Customer";
    }
}