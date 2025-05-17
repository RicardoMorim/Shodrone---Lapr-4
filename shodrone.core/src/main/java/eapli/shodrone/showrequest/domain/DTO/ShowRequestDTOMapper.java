package eapli.shodrone.showrequest.domain.DTO;

import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.showrequest.domain.ShowRequest;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class ShowRequestDTOMapper {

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

    public List<ShowRequestDTO> toDTOList(Iterable<ShowRequest> showRequests) {
        if (showRequests == null) {
            return new ArrayList<>();
        }
        return StreamSupport.stream(showRequests.spliterator(), false)
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}