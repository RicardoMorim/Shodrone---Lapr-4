package eapli.shodrone.server.protocol.requests;

import eapli.shodrone.show.application.GetShowInformationController;
import eapli.shodrone.show.domain.dto.ShowDTO;

import java.util.Map;

/**
 * The type Get show info request.
 */
public class GetShowInfoRequest extends ShodroneProtocolRequest {
    private final Map<String, String> params;

    /**
     * Instantiates a new Get show info request.
     *
     * @param params the params
     */
    public GetShowInfoRequest(Map<String, String> params) {
        super("GET_SHOW_INFO");
        this.params = params;
    }

    @Override
    public String execute() {
        String showIdOrName = params.get("id");
        if (showIdOrName == null || showIdOrName.isBlank()) {
            return buildBadRequest("Missing show identifier (id)");
        }
        try {
            GetShowInformationController controller = new GetShowInformationController();
            ShowDTO show = controller.getShowInformation(showIdOrName);
            if (show == null) {
                return "SHOW_INFO;NONE";
            }
            // Format: SHOW_INFO;id=...;date=...;time=...;location=...;duration=...;droneModels=...;figures=...
            StringBuilder sb = new StringBuilder("SHOW_INFO;");
            sb.append("id=").append(show.getId())
                    .append(";date=").append(show.getDate())
                    .append(";time=").append(show.getTime())
                    .append(";location=").append(show.getLocation())
                    .append(";duration=").append(show.getDuration());

            if (show.getDroneModels() != null) {
                sb.append(";droneModels=").append(String.join(",", show.getDroneModels()));
            }
            if (show.getFigures() != null) {
                sb.append(";figures=").append(String.join(",", show.getFigures()));
            }
            return sb.toString();
        } catch (Exception e) {
            return buildServerError("Error fetching show info: " + e.getMessage());
        }
    }
}