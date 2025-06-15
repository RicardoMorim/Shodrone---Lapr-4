package eapli.shodrone.customer.application;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.shodrone.customer.domain.Customer;

/**
 * Interface for the controller responsible for registering customers and their representatives.
 */
public interface RegisterCustomerController {

    /**
     * Registers a new customer along with their initial representative, potentially creating a system user for the representative.
     * Manual data for the representative is required
     * The exact mechanism (transactional vs. eventful) depends on the implementation.
     *
     * @param name            the name
     * @param customerVat     The VAT number of the customer.
     * @param customerStreet  The street address of the customer.
     * @param customerCity    The city of the customer.
     * @param customerZipCode The zip code of the customer.
     * @param customerCountry The country of the customer.
     * @param repFirstName    The first name of the representative.
     * @param repLastName     The last name of the representative.
     * @param repEmail        The email address of the representative.
     * @param repPosition     The position/title of the representative.
     * @param repUsername     The desired username for the representative's system account.
     * @param repPassword     The desired password for the representative's system account.
     * @return The newly created Customer aggregate root.
     * @throws IllegalArgumentException    if any input data is invalid.
     * @throws IllegalStateException       if an unexpected error occurs during persistence or event handling.
     * @throws IntegrityViolationException if a customer with the same VAT or a user with the same username already exists (in transactional mode).
     * @throws ConcurrencyException        if data was modified concurrently.
     */
    Customer registerCustomerAndRepresentative(
            String name, String customerVat, String customerStreet, String customerCity,
            String customerZipCode, String customerCountry,
            String repFirstName, String repLastName, String repEmail, String repPosition,
            String repUsername, String repPassword)
            throws IllegalArgumentException, IllegalStateException, IntegrityViolationException, ConcurrencyException;

    /**
     * Register customer and representative customer.
     *
     * @param name            the name
     * @param customerVat     the customer vat
     * @param customerStreet  the customer street
     * @param customerCity    the customer city
     * @param customerZipCode the customer zip code
     * @param customerCountry the customer country
     * @return the customer
     * @throws IllegalArgumentException    the illegal argument exception
     * @throws IllegalStateException       the illegal state exception
     * @throws IntegrityViolationException the integrity violation exception
     * @throws ConcurrencyException        the concurrency exception
     */
    Customer registerCustomerAndRepresentative(
            String name, String customerVat, String customerStreet, String customerCity,
            String customerZipCode, String customerCountry)
            throws IllegalArgumentException, IllegalStateException, IntegrityViolationException, ConcurrencyException;
}