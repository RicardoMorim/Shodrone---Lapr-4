package eapli.shodrone.showrequest.application;


import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTO;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestUpdateDTO;
import eapli.shodrone.showrequest.domain.ShowRequest;

import java.util.Set;

/**
 * The interface Edit show request controller.
 */
public interface EditShowRequestController {
    /**
     * Lists all show requests for a given client that are eligible for editing.
     * A show request is eligible if it has no associated show proposals.
     *
     * @param customerVat the VAT number of the customer.
     * @return an iterable of editable show requests.
     */
    Iterable<ShowRequestDTO> listEditableShowRequestsByClient(String customerVat);

    /**
     * Retrieves a specific show request by its ID for editing.
     *
     * @param showRequestId the ID of the show request.
     * @return an Optional containing the ShowRequestDTO if found and editable, otherwise empty.
     */
    ShowRequestDTO getShowRequestDetails(Long showRequestId);

    /**
     * Updates an existing show request.
     *
     * @param showRequestId The ID of the show request to update.
     * @param updateDTO     Data Transfer Object containing the fields to update.                  Fields not present or null in the DTO will not be updated.
     * @return The updated ShowRequest.
     * @throws IllegalArgumentException                                        if input data is invalid.
     * @throws IllegalStateException                                           if the show request is no longer editable (e.g., a proposal was created concurrently).
     * @throws eapli.framework.domain.repositories.ConcurrencyException        if a concurrency issue occurs during save.
     * @throws eapli.framework.domain.repositories.IntegrityViolationException if an integrity violation occurs.
     */
    ShowRequest updateShowRequest(Long showRequestId, ShowRequestUpdateDTO updateDTO);

    /**
     * Gets figures by codes.
     *
     * @param figureCodes the figure codes
     * @return the figures by codes
     */
    Iterable<FigureDTO> getFiguresByCodes(Set<FigureCode> figureCodes);

    /**
     * Retrieves the set of selected figure codes for a given show request.
     *
     * @param showRequestId the ID of the show request.
     * @return A set of FigureCode objects.
     */
    Set<FigureCode> getSelectedFiguresForShowRequest(Long showRequestId);
}