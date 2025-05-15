package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.util;

/**
 * A simple Data Transfer Object printer.
 *
 * @param <T> the type of the DTO
 */
@FunctionalInterface
public interface DTOPrinter<T> {
    /**
     * Returns a short textual representation of the DTO.
     *
     * @param visitee the object to format
     * @return a string representation of the object
     */
    void print(T visitee);
}