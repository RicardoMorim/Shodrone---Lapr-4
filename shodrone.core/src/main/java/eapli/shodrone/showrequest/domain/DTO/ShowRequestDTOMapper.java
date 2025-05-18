package eapli.shodrone.showrequest.domain.DTO;

import eapli.shodrone.showrequest.domain.ShowRequest;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * The type Show request dto mapper.
 */
public class ShowRequestDTOMapper {

    /**
     * To dto show request dto.
     *
     * @param showRequest the show request
     * @return the show request dto
     */
    public ShowRequestDTO toDTO(ShowRequest showRequest) {
        if (showRequest == null) {
            return null;
        }
        return new ShowRequestDTO(
                showRequest.identity(),
                showRequest.getCustomer().identity().toString(),
                showRequest.getPlace().clone(),
                showRequest.getTime().dateTime(),
                showRequest.getRequestedDroneCount().value(),
                showRequest.getDuration().minutes(),
                showRequest.getDescription().value(),
                showRequest.getExclusivityRequirements().value(),
                showRequest.getStatus().toString(),
                new HashSet<>(showRequest.getSelectedCatalogueFigures())
        );
    }

    /**
     * To dto list list.
     *
     * @param showRequests the show requests
     * @return the list
     */
    public List<ShowRequestDTO> toDTOList(Iterable<ShowRequest> showRequests) {
        if (showRequests == null) {
            return new ArrayList<>();
        }
        return StreamSupport.stream(showRequests.spliterator(), false)
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}