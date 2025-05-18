package eapli.shodrone.figure.application;

import eapli.shodrone.figure.domain.DTO.FigureDTO;

import java.util.Optional;

/**
 * The interface List active public figures controller.
 */
public interface ListActivePublicFiguresController {

    /**
     * Retrieves a list of all active public figures.
     *
     * @return An iterable collection of {@link FigureDTO} representing active public figures.
     */
    Iterable<FigureDTO> listActivePublicFigures();

    /**
     * Retrieves a list of active figures relevant for a show proposal context.
     * This includes all active public figures and, if a customer VAT is provided,
     * active figures exclusive to that customer.
     *
     * @param customerVatStrOpt Optional string containing the customer's VAT number.
     * @return An iterable collection of {@link FigureDTO}.
     * @throws IllegalArgumentException if the provided VAT string is invalid.
     */
    Iterable<FigureDTO> listFiguresForProposal(Optional<String> customerVatStrOpt);
}
