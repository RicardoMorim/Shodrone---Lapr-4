package eapli.shodrone.showproposal.application;

import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;

import java.util.List;
import java.util.Map;

/**
 * The interface Add figure to proposal controller.
 */
public interface AddFigureToProposalController {

    /**
     * Lists all proposals that can be edited (e.g., status PENDING).
     *
     * @return the iterable
     */
    Iterable<ShowProposalDTO> listAvailableProposalsForFigureAddition();

    /**
     * Lists all active figures available to add to a proposal.
     *
     * @return the iterable
     */
    Iterable<Figure> listActiveFigures();

    /**
     * Adds a figure to a proposal, enforcing business rules.
     *
     * @param proposalId              the proposal ID
     * @param figureCode              the figure code
     * @param droneTypeToModelMapping the drone type to model mapping
     * @return the show proposal dto
     */
    ShowProposalDTO addFigureToProposal(Long proposalId, FigureCode figureCode, Map<String, String> droneTypeToModelMapping);
}