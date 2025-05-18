package eapli.shodrone.figure.application;

import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.FigureCode;

import java.util.NoSuchElementException;

/**
 * Controller for the use case: Decommission a Figure from the Catalogue.
 */
public interface DecommissionFigureController {

    /**
     * Retrieves a list of all currently active figures.
     * Active figures are candidates for decommissioning.
     *
     * @return An iterable collection of {@link FigureDTO} representing active figures.
     */
    Iterable<FigureDTO> listActiveFigures();

    /**
     * Decommissions the figure identified by the given figure code.
     * This action typically sets the figure's status to INACTIVE.
     *
     * @param figureCode The unique code of the figure to be decommissioned.
     * @return The {@link FigureDTO} of the figure after being decommissioned.
     * @throws IllegalArgumentException                                                          if the figureCode is null.
     * @throws NoSuchElementException                                                            if no figure exists with the provided figureCode.
     * @throws IllegalStateException                                                             if the figure cannot be decommissioned (e.g., it's already inactive).
     * @throws eapli.framework.domain.repositories.ConcurrencyException                          if the figure was updated by another transaction concurrently.
     * @throws eapli.framework.infrastructure.authz.application.exceptions.UnauthorizedException if the user is not authorized.
     */
    FigureDTO decommissionFigure(FigureCode figureCode);
}