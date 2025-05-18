package eapli.shodrone.showrequest.application;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.showrequest.domain.ShowRequest;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * Controller interface for the use case "Register Show Request".
 * Defines the contract for registering new show requests.
 */
public interface RegisterShowRequestController {

    /**
     * Registers a new show request for a given customer.
     * This method orchestrates the creation process, including validation,
     * customer lookup, aggregate creation, and persistence.
     * +==============================================================================+
     *
     * @param customerVat              the customer vat
     * @param placeStreet              the place street
     * @param placeCity                the place city
     * @param placeZipCode             the place zip code
     * @param placeCountry             Country for the show location.
     * @param showDateTime             The requested date and time for the show.
     * @param requestedDroneCount      The number of drones requested.
     * @param durationMinutes          The requested duration of the show in minutes.
     * @param showDescription          A textual figureDescription of the desired show.
     * @param exclusivityRequirements  Any specific exclusivity requirements.
     * @param selectedCatalogueFigures the selected catalogue figures
     * @return The newly created and persisted ShowRequest aggregate.
     * @throws IllegalArgumentException    if any input data is invalid (e.g., customer not found,                                     invalid date format, negative drone count, VO validation fails).
     * @throws IntegrityViolationException if a database constraint is violated during persistence                                     (e.g., unique key conflict, though unlikely for basic creation).
     * @throws ConcurrencyException        if the data was modified concurrently by another operation                                     (relevant if using optimistic locking).
     * @throws IllegalStateException       if the current user is not authorized to perform this action,                                     or if an unexpected application state error occurs.
     */
    ShowRequest registerShowRequest(
            String customerVat,
            String placeStreet,
            String placeCity,
            String placeZipCode,
            String placeCountry,
            LocalDateTime showDateTime, // Use specific type if Time VO uses it
            int requestedDroneCount,   // Use specific type
            int durationMinutes,       // Use specific type
            String showDescription,
            String exclusivityRequirements, Set<FigureCode> selectedCatalogueFigures
    ) throws IllegalArgumentException, IntegrityViolationException, ConcurrencyException, IllegalStateException;

    // Potentially add methods later if needed for supporting UI actions, e.g.:
    // Iterable<Customer> listCustomers(); // To allow selection instead of typing VAT
}